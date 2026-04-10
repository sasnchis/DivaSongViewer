package Apps.HotkeysForApps;

import javafx.scene.input.KeyCode;

public enum HotKeyListUIBase {
    MOD_LIST_SELECTOR("Select ModList"),
    SONG_LIST_SELECTOR("Select SongList"),
    SEARCH("Search/Find"),
    TABLE_SELECTOR("Select song/mod table"),
    SELECT_IN_DIVA("Select song in MM+")
    
    ;

    // Init
    static {
        initClassic();
    }

    public static void initClassic() {
        try {
            MOD_LIST_SELECTOR.hotKey = new HotKey(KeyCode.DIGIT1);
            MOD_LIST_SELECTOR.hotKey.CTRL = true;

            SONG_LIST_SELECTOR.hotKey = new HotKey(KeyCode.DIGIT2);
            SONG_LIST_SELECTOR.hotKey.CTRL = true;

            SEARCH.hotKey = new HotKey(KeyCode.F);
            SEARCH.hotKey.CTRL = true;

            TABLE_SELECTOR.hotKey = new HotKey(KeyCode.T);
            TABLE_SELECTOR.hotKey.CTRL = true;

            SELECT_IN_DIVA.hotKey = new HotKey(KeyCode.S);
            SELECT_IN_DIVA.hotKey.CTRL = true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private final String name;
    private HotKey hotKey;

    HotKeyListUIBase(String name) {
        this.name = name;
    }

    public void setHotKey(HotKey hotKey) {
        this.hotKey = hotKey;
    }

    public void setControl(boolean enabled) {
        hotKey.CTRL = enabled;
    }
    public void setShift(boolean enabled) {
        hotKey.SHIFT = enabled;
    }
    public void setAlternative(boolean enabled) {
        hotKey.ALT = enabled;
    }
    public void setCode(KeyCode code) {
        hotKey.key = code;
    }

    public HotKey getHotKey() {
        return hotKey;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return hotKey.toString();
    }
}
