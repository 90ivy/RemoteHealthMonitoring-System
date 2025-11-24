public class VitalSign {
    private double heartRate;
    private double bloodPressure;
    private double temperature;

    public VitalSign(double heartRate, double bloodPressure, double temperature) {
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
    }

    public double getHeartRate() {
        return heartRate;
    }

    public double getBloodPressure() {
        return bloodPressure;
    }

    public double getTemperature() {
        return temperature;
    }
}

