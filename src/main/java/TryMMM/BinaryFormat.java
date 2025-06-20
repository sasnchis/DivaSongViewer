package TryMMM;

public enum BinaryFormat {
    ///
    ///     Dreamy Theater
    ///
    DT(0),

    ///
    ///     F
    ///
    F(1),

    ///
    ///     Future Tone
    ///
    FT(2),

    ///
    ///     F 2nd
    ///
    F2nd(3),

    ///
    ///     X
    ///
    X(4);

    private final int value;

    BinaryFormat(int value) {
        this.value = value;
    }
    int get(){
        return value;
    }
}
