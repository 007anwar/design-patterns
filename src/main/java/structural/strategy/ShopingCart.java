package structural.strategy;

public class ShopingCart {
    DiscountStretegy discountStretegy;

    public ShopingCart(DiscountStretegy discountStretegy) {
        this.discountStretegy = discountStretegy;
    }

    public double checkOut(int amount)
    {
        return discountStretegy.applyDiscount(amount);
    }
}
