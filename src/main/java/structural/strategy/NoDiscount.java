package structural.strategy;

public class NoDiscount implements DiscountStretegy{
    @Override
    public int applyDiscount(int amount) {
        return amount;
    }
}
