package ProcessWork;

public class ThreadCheckerCurrentPVID implements Runnable {
    @Override
    public void run() {
        while (true) {
            try {
                DivaMemory divaMemory = new DivaMemory();
                System.out.println(divaMemory.readInt(DivaSongMenuMemory.LAST_SELECT_DIFF_TYPE_MEM.get()));
                System.out.println(DivaSongMenuMemory.LAST_SELECT_DIFF_LEVEL_MEM.get());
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
