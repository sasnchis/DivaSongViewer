package TryMMM;

public class BinaryFormatUtilities {
    public static boolean isClassic(BinaryFormat format) {
        return format.get() <= BinaryFormat.FT.get();
    }
    public static boolean isModern(BinaryFormat format) {
        return format.get() >= BinaryFormat.F2nd.get();
    }
    public static AddressSpace getAddressSpace(BinaryFormat format) {
        return format == BinaryFormat.X ? AddressSpace.Int64 : AddressSpace.Int32;
    }

    public static BinaryFormat getFormat(AddressSpace addressSpace) {
        return addressSpace == AddressSpace.Int64 ? BinaryFormat.X : BinaryFormat.F2nd;
    }
}
