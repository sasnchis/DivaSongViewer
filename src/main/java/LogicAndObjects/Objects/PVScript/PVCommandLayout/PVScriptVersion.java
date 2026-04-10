package LogicAndObjects.Objects.PVScript.PVCommandLayout;

public enum PVScriptVersion {
    Current(0x14050921);

    final long version;

    PVScriptVersion(long version) {
        this.version = version;
    }

    public long get() {
        return version;
    }
}
