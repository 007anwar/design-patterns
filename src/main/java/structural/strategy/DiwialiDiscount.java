package structural.strategy;

public class DiwialiDiscount implements DiscountStretegy{
    @Override
    public int applyDiscount(int amount) {
        return (int) (amount-(amount*0.10));
    }
}
