package Apps.CustomUINodes.CustomUI.TableViewUtils;

import javafx.scene.control.TableCell;

public class TableFileSizeCell<T> extends TableCell<T, Long> {
    @Override
    protected void updateItem(Long size, boolean empty) {
        if (empty) {
            setText("");
        } else {
            String out;
            if (size == Long.MAX_VALUE) out = ">max";
            if (size > 1073741824) {
                Double gigabytes = (double) size/1073741824;
                out = String.format("%.1f GB", gigabytes);
            } else if (size > 1048576) {
                Double megabytes = (double) size/1048576;
                out = String.format("%.1f MB", megabytes);
            } else if (size > 1024) {
                Double kilobytes = (double) size/1024;
                out = String.format("%.1f kB", kilobytes);
            } else out = size+"";
            setText(out);
        }
    }
}
