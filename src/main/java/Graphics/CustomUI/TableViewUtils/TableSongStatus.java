package Graphics.CustomUI.TableViewUtils;


import Graphics.CustomUI.Canvas.CrossIcon;
import Graphics.CustomUI.Canvas.HideIcon;
import Graphics.CustomUI.Canvas.TickIcon;
import Objects.Songs.Songs;
import Objects.Songs.SongLogic.SongsInformation.SongStatus;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

public class TableSongStatus extends TableCell<Songs, SongStatus> {
    @Override
    protected void updateItem(SongStatus songStatus, boolean empty) {
        if (empty || songStatus == null) {
            setGraphic(null);
        } else {
            // TODO
            if (songStatus == SongStatus.HIDED) setGraphic(new HideIcon());
            else if (songStatus == SongStatus.ENABLED) setGraphic(new TickIcon());
            else setGraphic(new CrossIcon());
            this.setAlignment(Pos.CENTER);
        }
    }
}
