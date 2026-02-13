package structural.decoratorrivisit1;

public class Test {
    public static void main(String[] args) {
          Messsage m=  new TextMessage("sample text message");
   //     System.out.println(m.getContent());

        Messsage m2=new HtmlEncodedDecorator(m);
        System.out.println(m2.getContent());
    }
}
