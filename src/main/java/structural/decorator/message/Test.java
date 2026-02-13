package structural.decorator.message;

public class Test {
    public static void main(String[] args) {
        System.out.println(new Html64Decorator(new Base64Decorator(new Message("hello decorator"))).getMessage());
    }
}
