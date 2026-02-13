package structural.decorator.message;



public class Html64Decorator implements IMessage {
    protected IMessage message;

    Html64Decorator(IMessage message)
    {
        this.message=message;
    }
    @Override
    public String getMessage() {
        String msg=message.getMessage();


        return msg+" \n<html><html>";
    }
}
