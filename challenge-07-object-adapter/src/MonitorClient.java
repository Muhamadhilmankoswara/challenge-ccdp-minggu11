public class MonitorClient {
    public static void main(String[] args) {
        SensorSuhu sensorLokal = new SensorLokal();
        SensorSuhu sensorImpor = new SensorImpor();

        System.out.println("Sensor lokal: " + sensorLokal.getCelsius() + " C");
        System.out.println("Sensor impor: " + sensorImpor.getCelsius() + " C");
    }
}
