import Songs.PVScript.ScriptTime;

public class Tester {
    public static void main(String[] args) {
        TESTING();
    }

    public static void TESTING() {
        try {
            ScriptTime time = new ScriptTime(22122500);
            System.out.println(time.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
