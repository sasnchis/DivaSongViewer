package Utility.ReadersAndWriters;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class EndiannessReader {
    private final ByteArrayInputStream stream;

    public EndiannessReader(ByteArrayInputStream stream) {
        this.stream = stream;
    }

    //    public static byte[] read() {
//        int value = 123456789;
//        byte[] bytes = ByteBuffer.allocate(4).putInt(value).array();
////        for (byte b : bytes) {
////            System.out.format("0x%x ", b);
////        }
//        return bytes;
//    }

    boolean readModern() throws IOException {
        byte[] bytes = new byte[4];
        System.out.println(readSignature(bytes, 0, bytes.length));
        if (readSignature(bytes, 0, bytes.length).equals("DIVA"))
            System.out.println("PASSED");

        return false;
    }

    private String readSignature(byte[] bytes, int offset, int length) throws IOException {
        byte[] toOut = stream.readNBytes(4);
        return String.valueOf(toOut);
    }
}

class Test {
    public static void main(String[] args) {
        String test = "F:\\SteamLibrary\\steamapps\\common\\Hatsune Miku Project DIVA Mega Mix Plus\\mods\\YoruStar Song Pack\\rom\\2d\\spr_sel_pv6669.farc";
        try {
            long currentPosition = 0;
            FileInputStream fileInputStream = new FileInputStream(test);
            byte[] bytes = fileInputStream.readNBytes(4);
            String testing = new String(bytes, StandardCharsets.UTF_8);
            System.out.println(testing);
            currentPosition+=4;
            do {
                bytes = fileInputStream.readNBytes(1);
                testing = new String(bytes, StandardCharsets.UTF_8);
                System.out.print(testing);
                currentPosition+=1;
            } while (!testing.isEmpty() && currentPosition <= 10000);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}