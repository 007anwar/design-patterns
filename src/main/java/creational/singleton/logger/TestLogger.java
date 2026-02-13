package creational.singleton.logger;

public class TestLogger {
    public static void main(String[] args) {
        SingleTonLogger.INSTANCE.printMessage("test");
        System.out.println(SingleTonLogger.INSTANCE==SingleTonLogger.INSTANCE);
    }
}
