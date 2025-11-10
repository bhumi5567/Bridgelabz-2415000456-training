class InvalidTemperatureException extends Exception { InvalidTemperatureException(String m){super(m);} }

public class TemperatureConversionTool {
    static void convertTemperature(double temp, char unit) throws InvalidTemperatureException {
        if ((unit == 'C' && temp < -273.15) || (unit == 'F' && temp < -459.67))
            throw new InvalidTemperatureException("Error: Temperature below absolute zero is not possible!");
        double converted = (unit == 'C') ? (temp * 9 / 5) + 32 : (temp - 32) * 5 / 9;
        System.out.println("Converted temperature: " + converted);
    }

    public static void main(String[] args) {
        try {
            convertTemperature(-300, 'C');
        } catch (InvalidTemperatureException e) {
            System.out.println(e.getMessage());
        }
    }
}

