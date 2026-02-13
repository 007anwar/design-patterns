package structural.decoratorrivisit1;

public class HtmlEncodedDecorator implements Messsage{
    private Messsage msg;

    public HtmlEncodedDecorator(Messsage msg) {
        this.msg = msg;
    }

    @Override
    public String getContent() {
       return "Decorate start"+ msg.getContent()+" Decorate end";

    }
}
