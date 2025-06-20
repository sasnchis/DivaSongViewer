package Interfaces;

public interface Settings {
    String getName();
    String get();
    void write(String toWrite);

    boolean exists();
}
