package udemy.behavioral.chainofresponsibility;

public abstract class Handler {


    public abstract void handle(String input, HandlerType type);

    public enum HandlerType { LOW, MID,HIGH }

    Handler next;
    public Handler setNext(Handler handler)
    {
        this.next=handler;
        return this.next;
    }

}
