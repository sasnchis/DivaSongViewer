package Testers;

import LogicAndObjects.ProcessWorker.DivaMemory;

public class DivaMemoryTesting {
    public static void main(String[] args) {
        try {
            DivaMemory divaMemory = new DivaMemory();
            divaMemory.changeNewClassic(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
