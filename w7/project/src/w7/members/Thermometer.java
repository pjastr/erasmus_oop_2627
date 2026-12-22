package w7.members;

public final class Thermometer implements Sensor {
    private double celsius;                      // state lives in the class

    public Thermometer(double celsius) {
        setCelsius(celsius);
    }

    public void setCelsius(double celsius) {
        if (!Sensor.isPhysical(celsius)) {
            throw new IllegalArgumentException("below absolute zero");
        }
        this.celsius = celsius;
    }

    @Override
    public double read() {                       // must stay public
        return celsius;
    }
    // double read() { ... }                     // error: read() in Thermometer
                                                 // cannot implement read() in Sensor;
                                                 // attempting to assign weaker access
                                                 // privileges; was public
    @Override
    public String unit() {
        return "C";
    }
}
