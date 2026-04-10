package TryMMM;

import LogicAndObjects.CustomExceptions.ArgumentOutOfRangeException;

public class AddressSpaceEx {
    public static int getByteSize(AddressSpace addressSpace) throws ArgumentOutOfRangeException {
        switch (addressSpace) {
            case Int32:
                return 4;
            case Int64:
                return 8;
            default:
                throw new ArgumentOutOfRangeException(addressSpace.name());
        }
    }

    public static BinaryFormat getCorrespondingModernFormat(AddressSpace addressSpace) throws ArgumentOutOfRangeException {
        switch (addressSpace) {
            case Int32:
                return BinaryFormat.F2nd;
            case Int64:
                return BinaryFormat.X;
            default:
                throw new ArgumentOutOfRangeException(addressSpace.name() + addressSpace);
        }
    }
}
