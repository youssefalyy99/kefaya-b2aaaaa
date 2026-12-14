package finalproject;

public class BaseChargeCalculator implements ChargeCalculator {
    private double consultationFee;
    private double medicationCost;

    public BaseChargeCalculator(double consultationFee, double medicationCost) {
        this.consultationFee = consultationFee;
        this.medicationCost = medicationCost;
    }

    @Override
    public double calculate() {
        return consultationFee + medicationCost;
    }

    @Override
    public String describe() {
        return "Base charge";
    }
}
