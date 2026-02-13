package structural.decorator.teadecorator;

public class SugarDecorator extends TeaDecorator {
    SugarDecorator(Tea t) {
        super(t);
    }

    @Override
    public void make() {
        tea.make();
        System.out.println("Adding sugar");

    }
}
