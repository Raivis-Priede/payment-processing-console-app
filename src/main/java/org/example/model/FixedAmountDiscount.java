package org.example.model;

public class FixedAmountDiscount extends Discount {
    public FixedAmountDiscount() {
        super("FIXED");
    }
    private final double amount = 10;
    @Override
    public double apply(double originalAmount)
    {
        return Math.max(0,originalAmount - this.amount);
    }
}
