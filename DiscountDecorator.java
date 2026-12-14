package finalproject;

public class DiscountDecorator extends ChargeDecorator {
    private double percent;

    public DiscountDecorator(ChargeCalculator wrapped, double percent) {
        super(wrapped);
        this.percent = percent;
    }

    @Override
    public double calculate() {
        return wrapped.calculate() * (1 - percent / 100.0);
    }

    @Override
    public String describe() {
        return wrapped.describe() + " -> Discount (" + percent + "%)";
    }
}
