package finalproject;

public class AdditionalServiceDecorator extends ChargeDecorator {
    private double serviceFee;

    public AdditionalServiceDecorator(ChargeCalculator wrapped, double serviceFee) {
        super(wrapped);
        this.serviceFee = serviceFee;
    }

    @Override
    public double calculate() {
        return wrapped.calculate() + serviceFee;
    }

    @Override
    public String describe() {
        return wrapped.describe() + " -> Additional service (" + serviceFee + ")";
    }
}
