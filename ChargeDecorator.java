package finalproject;

public abstract class ChargeDecorator implements ChargeCalculator {
    protected ChargeCalculator wrapped;

    public ChargeDecorator(ChargeCalculator wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public double calculate() {
        return wrapped.calculate();
    }
}
