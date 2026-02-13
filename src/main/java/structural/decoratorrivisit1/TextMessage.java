package structural.decoratorrivisit1;

public class TextMessage implements Messsage {
    private String msg;

    public TextMessage(String msg) {
        this.msg = msg;
    }

    @Override
    public String getContent() {
        return msg;
    }
}
