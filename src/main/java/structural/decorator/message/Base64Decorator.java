package structural.decorator.message;

import java.util.Base64;

public class Base64Decorator implements IMessage {
    protected IMessage message;

    Base64Decorator(IMessage message)
    {
        this.message=message;
    }
    @Override
    public String getMessage() {
        String msg=message.getMessage();
        byte[] encode = Base64.getEncoder().encode(msg.getBytes());

        return msg + " \nBase 64: "+encode.toString();
    }
}
