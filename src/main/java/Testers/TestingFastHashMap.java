package Testers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class TestingFastHashMap {
    private static HashMap<Integer, String> testMap;

    public static void main(String[] args) {
        testMap = new HashMap<>();
        fillMap();
        long time = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            findSpecific();
        }
        long out = System.currentTimeMillis()-time;

        System.out.println("Elapsed for find: " + out + " ms time.");
    }

    private static void fillMap() {
        long time = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            testMap.put(genRandomNumber(1, Integer.MAX_VALUE), getRandomString(1000, "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"));
        }
        long out = System.currentTimeMillis()-time;

        System.out.println("Elapsed for filling: " + out + " ms time.");
    }

    private static void findSpecific() {
        String randomFindValue = new ArrayList<>(testMap.keySet()).get(genRandomNumber(0, testMap.size())).toString();
        Integer find = Integer.parseInt(randomFindValue);

        String found = testMap.get(find);

//        System.out.println("Found: " + found);
    }

    private static int genRandomNumber(int min, int max) {
        return min + (int) (Math.random() * ((max - min) + 1));
    }

    private static String getRandomString(int size, String characters) {
        Random rng = new Random();
        char[] array = new char[size];
        for (int i = 0; i < size; i++) {
            array[i] = characters.charAt(rng.nextInt(characters.length()));
        }
        return new String(array);
    }

}
