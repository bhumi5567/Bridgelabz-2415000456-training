
public class SensorLogger {
    public static void logTemperature(double temp) {
        Double boxed = temp;
        System.out.println("Logged (primitive to object): " + boxed);
    }
    public static void logTemperature(Double temp) {
        double unboxed = temp;
        System.out.println("Logged (object to primitive): " + unboxed);
    }
    public static void main(String[] args) {
        logTemperature(36.5);
        logTemperature(Double.valueOf(37.2));
    }
}
