public class SensorImpor implements SensorSuhu {
    private final TermometerFahrenheit termometer;

    public SensorImpor() {
        this.termometer = new TermometerFahrenheit();
    }

    @Override
    public double getCelsius() {
        double fahrenheit = termometer.getFahrenheit();
        return (fahrenheit - 32) * 5 / 9;
    }
}
