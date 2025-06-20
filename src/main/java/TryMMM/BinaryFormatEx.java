package TryMMM;

public class BinaryFormatEx {
    public static boolean isClassic(BinaryFormat format) {
        return BinaryFormatUtilities.isClassic(format);
    }
    public static boolean isModern(BinaryFormat format) {
        return BinaryFormatUtilities.isModern(format);
    }
    public static AddressSpace getAddressSpace(BinaryFormat format) {
        return BinaryFormatUtilities.getAddressSpace(format);
    }
}
