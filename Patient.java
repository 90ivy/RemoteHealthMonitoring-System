public class Patient {
    private String id;
    private String name;
    private VitalSign latestReading;
    public Patient(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public void updateVitalSign(VitalSign reading) {
        this.latestReading = reading;
    }
    public VitalSign getLatestReading() {
        return this.latestReading;
    }
}

