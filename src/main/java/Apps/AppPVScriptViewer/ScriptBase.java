package Apps.AppPVScriptViewer;

import Apps.CustomUINodes.CustomUI.Design.TimeSliders.TimeSliderScript;
import LogicAndObjects.CustomExceptions.NoDifficulties;
import LogicAndObjects.CustomExceptions.ScriptNotParsed;
import Apps.CustomUINodes.CustomUI.Design.TimeSliders.TimeSlider;
import Apps.CustomUINodes.CustomUI.Top.TopMenu;
import Apps.AppPVScriptViewer.VisualTargets.DivaTarget;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommand;
import GlobalResourses.App.Language;
import LogicAndObjects.Objects.Songs.Songs;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVScript;
import LogicAndObjects.Objects.PVScript.Targets.*;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

import static Apps.AppPVScriptViewer.PV_Viewer_Main.sizeX;
import static Apps.AppPVScriptViewer.PV_Viewer_Main.sizeY;

public class ScriptBase extends AnchorPane {
    private final TopMenu settings = new TopMenu("Settings");
    private final ComboBox<Difficulty_3_Level> diffChoose = new ComboBox<>();
    private final Grid grid;
    private ScriptThreads scriptThreads;

    private final Songs song;
    private Lyric lyrics;

    private final AnchorPane field;
    private final Canvas baseTargets;
    protected final GraphicsContext gcBase;
    protected final TimeSlider timeSlider;
    protected final Label lyricsShow;

    private boolean forward = false;
    private boolean backward = false;

    private final ChangeListener<? super Difficulty_3_Level> listener = (obs, oldValue, newValue) -> {
        setPVScript();
    };

    public ScriptBase(Songs song) {
        this.song = song;
        // FIELD
        field = new AnchorPane();
        AnchorPane.setTopAnchor(field, 40.0);
        // GRID
        this.grid = new Grid(sizeX * 7 / 8, sizeY * 7 / 8);
        grid.setOpacity(0.6);
        AnchorPane.setLeftAnchor(grid, sizeX / 16);
        grid.setScaleX(1);
        grid.setScaleY(0.8);
        // TIME SLIDER
        timeSlider = new TimeSliderScript();
        timeSlider.setSize(400, 40);
//        timeSlider.onChange((obs, old, newValue) -> {
//            scriptThreads.setCurrent(newValue.longValue());
//        });
        AnchorPane.setRightAnchor(timeSlider, 40.0);
        AnchorPane.setTopAnchor(timeSlider, -7.5);
        // Targets
        baseTargets = new Canvas();
        baseTargets.setWidth(sizeX);
        baseTargets.setHeight(sizeY - 40);
        gcBase = baseTargets.getGraphicsContext2D();

        // DiffChoice
        AnchorPane.setLeftAnchor(diffChoose, 100.0);
//        this.setBackground(MyBackgrounds.backGray);
//        field.setBackground(MyBackgrounds.backWhite);


        // Lyrics
        lyricsShow = new Label("Lyrics: ");
        AnchorPane.setBottomAnchor(lyricsShow, 2.0);
        AnchorPane.setLeftAnchor(lyricsShow, 10.0);
        // Script Threads
        scriptThreads = new ScriptThreads(this);
        setDiffChoose();

        // Set nodes
        this.getChildren().setAll(settings, field, diffChoose, timeSlider, lyricsShow);
        for (Node node : getChildren()) {
            //
            node.addEventHandler(KeyEvent.KEY_PRESSED, ke -> {
                if (ke.getCode() == KeyCode.SPACE) {
                    if (!(forward && backward))
                        ScriptThreads.isPaused = !ScriptThreads.isPaused;
                    ke.consume();
                }
                boolean forward = ke.getCode() == KeyCode.D || ke.getCode() == KeyCode.RIGHT;
                boolean backward = ke.getCode() == KeyCode.A || ke.getCode() == KeyCode.LEFT;
                if (backward) {
                    scriptThreads.backward.setPause(false);
                    this.backward = true;
                }
                if (forward) {
                    scriptThreads.forward.setPause(false);
                    this.forward = true;
                }
            });

            // Interrupt forward/backward
            node.addEventHandler(KeyEvent.KEY_RELEASED, ke -> {
                if (ke.getCode() == KeyCode.A || ke.getCode() == KeyCode.LEFT) {
                    scriptThreads.backward.setPause(true);
                    this.backward = false;
                }
                if (ke.getCode() == KeyCode.D || ke.getCode() == KeyCode.RIGHT) {
                    scriptThreads.forward.setPause(true);
                    this.forward = false;
                }
            });
        }
        setPVScript();

        diffChoose.getSelectionModel().selectedItemProperty().addListener(listener);
    }

    /**
     * Getting current song and set difficulties and
     */
    public void setPVScript() {
        try {
            PVScript script = song.getScripts().get(diffChoose.getValue());
            script.parse();
            scriptThreads.setTargetList(script.toTargets());
            try {
                lyrics = song.getLyrics();
            } catch (Exception e) { e.printStackTrace(); }
            scriptThreads.setEnd(script.getLastTime());
            scriptThreads.setScriptTimings(script.getPVTimingsList());
            timeSlider.setEnd(script.getLastTime());
            scriptThreads.start();
        } catch (IOException | NullPointerException e) {
//            e.printStackTrace();
//            throw new RuntimeException(e);
        } catch (ScriptNotParsed e) {
            e.printStackTrace();
        }
    }

    /**
     * Set list of Difficulties (@class Difficulty_3_Level) for song
     */
    public void setDiffChoose() {
        Difficulty_3_Level curSelect;
        try {
            if (song.getDifficulties().get(diffChoose.getValue()) != null) {
                curSelect = diffChoose.getValue();
            } else {
                curSelect = song.getDifficulties().keySet().stream().findFirst().get();
            }
        } catch (Exception e) {
            curSelect = Difficulty_3_Level.EXTREME;
        }
        Platform.runLater(() -> {
            if (song != null) {
                try {
                    diffChoose.setItems(FXCollections.observableList(new ArrayList<>(song.getDifficulties().keySet())));
                } catch (NoDifficulties e) {
                    e.printStackTrace();
                }
            }
            else
                diffChoose.setItems(Difficulty_3_Level.asObsList());
        });
        diffChoose.setValue(curSelect);
    }

    /**
     * @return scriptThreads
     */
    public ScriptThreads getScriptThreads() {
        return scriptThreads;
    }

    /**
     * Clear field from notes and arrows
     */
    public void clear() {
        Platform.runLater(() -> {
            gcBase.clearRect(0, 0, sizeX, sizeY);
            field.getChildren().clear();
            field.getChildren().setAll(baseTargets, grid);
        });
    }

    /**
     * @param list - safety draw notes disappear position for list
     */
    public void setNotes(Collection<TargetInfo> list) {
        Platform.runLater(() -> {
            list.forEach(targets -> {
                for (DivaTarget target : targets.getTargetList()) {
                    target.drawNote(gcBase);
                }
            });
        });
    }

    /**
     * @param list safety add notes targets for list
     */
    public void setArrows(Collection<TargetInfo> list) {
        Platform.runLater(() -> {
            list.forEach(targets -> {
                for (DivaTarget target : targets.getTargetList()) {
                    if (target.drawArrow() != null) {
                        field.getChildren().remove(target.drawArrow());
                        field.getChildren().add(target.drawArrow());
                    }
                }
            });
        });
    }

    /**
     * <p>Safety draw fly notes with @kT</p>
     *
     * @param kT time ratio from 0 to 1
     *           show how long from start to end note at current time
     *           Draw only 1 note
     */
    public void setFlyNote(TargetInfo targetInfo, double kT) {
        Platform.runLater(() -> targetInfo.getTargetList().
                forEach(target ->
                        target.drawFly(gcBase, kT)));
    }

    /**
     * Safety set timeSlider current time
     */
    public void setTimeSlider(long time) {
        Platform.runLater(() -> {
            timeSlider.setTime(time);
        });
    }

    public void setLyrics(PVCommand command) {
        Platform.runLater(() -> {
            try {
                PvDbUnit unit = lyrics.getUnitPosLang((int)command.param[0], Language.English);
                lyricsShow.setText("Lyrics: "+unit.getText());
            } catch (NullPointerException e) {
                lyricsShow.setText("Lyrics: ");
            }
        });
    }
}
