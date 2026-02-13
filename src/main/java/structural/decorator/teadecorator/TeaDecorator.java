package structural.decorator.teadecorator;



public abstract class TeaDecorator implements Tea{
    protected Tea tea;
    TeaDecorator(Tea t)
    {
       this.tea=t;
    }
}
