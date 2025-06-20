package TryMMM.IO.Sections.Sections;


import TryMMM.AddressSpace;
import TryMMM.BinaryFormat;
import TryMMM.Endianness;
import TryMMM.IO.Common.EndianBinaryReader;
import TryMMM.IO.Common.EndianBinaryWriter;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

public interface ISection extends Closeable {
    AddressSpace getAddressSpace();
    AddressSpace setAddressSpace();
    EndianBinaryReader getReader();
    <T> Stream<T> getBaseStream();
    EndianBinaryWriter getWriter();
    Object getData();
    long getDataOffset();
    long getDataSize();
    Object getDataType();
    Endianness getEndianness();
    Endianness setEndianness();
    SectionFlags getFlags();
    BinaryFormat getFormat();
    StandardCharsets getEncoding();
    SectionMode getSectionMode();
    long getSectionSize();
    String getSignature();

    void processData();
    void read(InputStream sourse);
    void read(InputStream sourse, boolean skipSignature);
    void write(InputStream destination);
    void Write(InputStream destination, int depth);
}

enum SectionMode {
    READ,
    WRITE;
}

enum SectionFlags {
    None(0),
    HasNoRelocationTable(1);

    private final int status;
    SectionFlags(int status) {
        this.status = status;
    }
    public int getStatus() {
        return status;
    }
}

