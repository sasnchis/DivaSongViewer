package Apps.AppSpriteDatabase.SprDbApp;

import LogicAndObjects.ConflictsAndErrorsCheckers.BackUp;
import Apps.CustomUINodes.CustomUI.Design.MyFonts;
import LogicAndObjects.Interfaces.Stylized;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.SprDbBuilder;
import GlobalResourses.App.Globals;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;
import javafx.util.Duration;

import static Apps.AppSettings.ProgramSettings.DATABASE_CONVERTOR;


public class SprDbApp implements Stylized {
    private final AnchorPane root = new AnchorPane();

    private final Button backup = new Button("Backup spr_db.bin");
    private final Button rebuildIDs = new Button("Rebuild IDs");
    private static ProgressBar progress = new ProgressBar(0);

    public void start(Stage stage) {
        root.setId("root_spr");
        progress = new ProgressBar(0);
        backup.setMinSize(150, 25);
        AnchorPane.setTopAnchor(backup, 0.0);
        AnchorPane.setLeftAnchor(backup, 0.0);
        backup.setTextAlignment(TextAlignment.CENTER);
        backup.setOnAction(actionEvent -> {
            BackUp.backupSPRDB(Globals.MOD_LIST);
            setActive();
        });

        Tooltip backupTooltip = new Tooltip("Backup all mod_spr_db.bin into\n%DivaPath%\\SongViewerBackups\n(unlocks rebuild)");
        backupTooltip.setFont(MyFonts.verdanaBasic);
        backupTooltip.setShowDelay(new Duration(1));

        Tooltip tooltipRebuildIDs = new Tooltip("Rebuild all mod_spr_db.bin files with new IDs\n" +
                "in textures/sprites, uses MurmurHashes\n" +
                "(same with MikuMikuModel).\n" +
                "Only avoids ID conflicts, if any mod have different \n" +
                "icon in spr_sel_pvtmb icon can be rewrited");

        tooltipRebuildIDs.setShowDelay(new Duration(1));
        tooltipRebuildIDs.setFont(MyFonts.verdanaBasic);

        Tooltip tooltipNotInit = new Tooltip("Path for DatabaseConvertor not exists. Go to settings and select app.");
        tooltipNotInit.setShowDelay(new Duration(1));
        tooltipNotInit.setFont(MyFonts.verdanaBasic);

        rebuildIDs.setMinSize(150, 25);
        AnchorPane.setTopAnchor(rebuildIDs, 0.0);
        AnchorPane.setRightAnchor(rebuildIDs,0.0);
        rebuildIDs.setTextAlignment(TextAlignment.CENTER);
        rebuildIDs.setDisable(true);

        progress.setMinSize(300, 25);
        AnchorPane.setBottomAnchor(progress, 0.0);

        if (!DATABASE_CONVERTOR.exists()) {
            backup.setDisable(true);
            progress.setTooltip(tooltipNotInit);
        } else {
            rebuildIDs.setTooltip(tooltipRebuildIDs);
            backup.setTooltip(backupTooltip);
        }

        root.getChildren().setAll(backup, rebuildIDs, progress);
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setWidth(315);
        stage.setHeight(90);
        stage.setResizable(false);
        stage.setTitle("SprDb Tool");
        stage.initStyle(StageStyle.UTILITY);

        stage.show();
        setStyle();
    }

    @Override
    public void set(String pathToCss) {
        root.getStylesheets().clear();
        root.getStylesheets().setAll(pathToCss);
    }

    public void addExitEvent(EventHandler<WindowEvent> e) {
        root.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
    }

    public static void setProgress(double d) {
        progress.setProgress(d);
    }

    private void setActive() {
        final Thread rebuild = new Thread(new Runnable() {
            @Override
            public void run() {
                rebuildIDs.setDisable(true);
                backup.setDisable(true);
                SprDbBuilder.rebuild(Globals.MOD_LIST);
                backup.setDisable(false);
            }
        });
        rebuildIDs.setDisable(false);
        rebuildIDs.setOnAction(actionEvent -> {
            rebuild.start();
        });
    }
}
