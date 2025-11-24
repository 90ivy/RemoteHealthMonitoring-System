public class Main {
    public static void main(String[] args) {
        Patient p = new Patient("P01", "Ivy");
        VitalSign reading = new VitalSign(130, 140, 39);
        p.updateVitalSign(reading);
        MonitoringSystem system = new MonitoringSystem();
        Alert alert = system.analyzeData(p);
        if (alert != null) {
            Doctor d = new Doctor("D01", "Dr. Smith");
            d.reviewAlert(alert);
        }
    }
}

