package observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        ConsoleDisplay display = new ConsoleDisplay();
        FanController fanController = new FanController();

        weatherStation.subscribe(display);
        weatherStation.subscribe(fanController);

        weatherStation.setTemperature(26);
        weatherStation.setTemperature(30);

        weatherStation.unsubscribe(display);

        weatherStation.setTemperature(27);
    }
}