public class Main {
    public static void main(String[] args) {
        TermometroIoT sensor = new TermometroIoT(24.5);

        System.out.println("Temperatura en Celsius: " + sensor.getTemperaturaCelsius() + " °C");
        System.out.println("Temperatura en Fahrenheit: " + sensor.obtenerFahrenheit() + " °F");
    }
}