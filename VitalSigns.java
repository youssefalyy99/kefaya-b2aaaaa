package finalproject;

public final class VitalSigns {

    private final double temperature; 
    private final String bloodPressure;
    private final int heartRate; 
    private final int spo2; 

    public VitalSigns(double temperature, String bloodPressure, int heartRate, int spo2) {
        String error = validate(temperature, bloodPressure, heartRate, spo2);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }
        this.temperature = temperature;
        this.bloodPressure = bloodPressure.trim();
        this.heartRate = heartRate;
        this.spo2 = spo2;
    }

    public static String validate(double temperature, String bloodPressure, int heartRate, int spo2) {
        if (temperature < 30.0 || temperature > 45.0) {
            return "Temperature must be between 30 and 45 °C";
        }
        if (bloodPressure == null || !bloodPressure.trim().matches("\\d{2,3}/\\d{2,3}")) {//**  \\d :one digit , {2,3}  the previous thing repeated 2 or 3 times ,/  a literal slash
            return "Blood pressure must look like 120/80";
        }
        String[] parts = bloodPressure.trim().split("/");/* split at /   */
        int systolic = Integer.parseInt(parts[0]);
        int diastolic = Integer.parseInt(parts[1]);
        if (systolic <= diastolic || systolic > 300 || diastolic < 20) {
            return "Blood pressure values are not realistic";
        }
        if (heartRate < 20 || heartRate > 250) {
            return "Heart rate must be between 20 and 250 bpm";
        }
        if (spo2 < 50 || spo2 > 100) {
            return "Oxygen saturation must be between 50 and 100 %";
        }
        return null;
    }

    public double getTemperature() { return temperature; }
    public String getBloodPressure() { return bloodPressure; }
    public int getHeartRate() { return heartRate; }
    public int getSpo2() { return spo2; }

    @Override
    public String toString() {
        return "BP " + bloodPressure + " mmHg | HR " + heartRate + " bpm | Temp "+ temperature + " °C | SpO2 " + spo2 + "%";
    }
}
