package Utility.Hashes;

import CustomExceptions.LogsTypes;
import Utility.Logs;


public class MurMurHashes2 {
    /**
     * Return uni ID for any string in xml files, requires for avoid conflicts with MMModel and differences ID in icons
    */
    public static long calculate(byte[] data) {
        final long startTime = System.currentTimeMillis();
        Logs.out(LogsTypes.MurMur, "Start hash");
        final long m = 2144752301;
        final int r = 16;
        long hash = 0xDEAD_BEEF & 0xffffffffL; // requires because java hasn't uint
        int length = data.length;
        int index = 0;
        long k;
        while (length >= 4) {
            k = data[index];
            k &= 0xffffffffL; // requires because java hasn't uint
            k |= data[index + 1] << 8;
            k &= 0xffffffffL;
            k |= data[index +2] << 16;
            k &= 0xffffffffL;
            k |= data[index + 3] << 24;
            k &= 0xffffffffL;
            hash += k;
            hash &= 0xffffffffL;
            hash *= m;
            hash &= 0xffffffffL;
            hash ^= hash >> r;
            hash &= 0xffffffffL;
            index +=4;
            length -=4;
        }
        switch (length) {
            case 3:
                hash += data[index+2] << 16;
                hash &= 0xffffffffL; // down
            case 2:
                hash += data[index+1] << 8;
                hash &= 0xffffffffL; // down
            case 1:
                hash += data[index];
                hash &= 0xffffffffL;
                hash *= m;
                hash &= 0xffffffffL;
                hash ^= hash >> r;
                hash &= 0xffffffffL;
                break;
        }
        hash *= m;
        hash &= 0xffffffffL;
        hash ^= hash >> 10;
        hash &= 0xffffffffL;
        hash *= m;
        hash &= 0xffffffffL;
        hash ^= hash >> 17;
        hash &= 0xffffffffL;
        final long endTime = System.currentTimeMillis();
        Logs.out(LogsTypes.MurMur, "End hash, elapsed time " + (endTime-startTime) + " ms");
        return hash;
    }

    public static long calculate(String str) {
        return calculate(str.toUpperCase().getBytes());
    }
}
