public class MonitoringSystem {

    public Alert analyzeData(Patient patient) {
        VitalSign v = patient.getLatestReading();

        if (v == null) return null;

        if (v.getTemperature() > 38 || v.getHeartRate() > 120) {
            return new Alert("Abnormal reading detected for patient!");
        }

        return null;
    }
}
