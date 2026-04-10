package Testers;

import LogicAndObjects.ProcessWorker.DivaMemory;
import LogicAndObjects.ProcessWorker.DivaSongMenuMemory;

public class ThreadCheckerCurrentPVID implements Runnable {
    @Override
    public void run() {
        while (true) {
            try {
                DivaMemory divaMemory = new DivaMemory();
                System.out.print(divaMemory.readInt(DivaSongMenuMemory.NEW_CLASSIC_CHANGER.get()));
                System.out.print(", address: ");
                System.out.print(Long.toHexString(DivaSongMenuMemory.NEW_CLASSIC_CHANGER.get()));
                System.out.print(" , diva address: " + divaMemory.getBaseAddress());
                System.out.println(", final address: " + divaMemory.getBaseAddress().share(DivaSongMenuMemory.NEW_CLASSIC_CHANGER.get()));
                divaMemory.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                Thread.sleep(5000);
            } catch (Exception ignored) { }
        }
    }

    public static void main(String[] args) {
        new ThreadCheckerCurrentPVID().run();
    }
}
