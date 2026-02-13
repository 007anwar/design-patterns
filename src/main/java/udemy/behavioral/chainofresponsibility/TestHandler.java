package udemy.behavioral.chainofresponsibility;

public class TestHandler {
    public static void main(String[] args) {
        getFirst().handle("test", Handler.HandlerType.HIGH);
    }

    private static Handler getFirst()
    {
        LowLevelHandler lowLevelHandler = new LowLevelHandler(Handler.HandlerType.LOW);
        MidLevelHandler midLevelHandler = new MidLevelHandler(Handler.HandlerType.MID);
        HighLevelHandler highLevelHandler = new HighLevelHandler(Handler.HandlerType.HIGH);
        lowLevelHandler.setNext(midLevelHandler);
        midLevelHandler.setNext(highLevelHandler);
        return lowLevelHandler;
    }
}
