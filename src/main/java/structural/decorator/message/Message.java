package structural.decorator.message;

public class Message implements IMessage{

   private String message;

    public Message(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
