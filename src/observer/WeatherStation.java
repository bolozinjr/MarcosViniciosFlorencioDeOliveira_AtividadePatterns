package observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private double temperature;
    private final List<TemperatureObserver> observers = new ArrayList<>();

    public void subscribe(TemperatureObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(TemperatureObserver observer) {
        observers.remove(observer);
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

    private void notifyObservers() {
        for (TemperatureObserver observer : observers) {
            observer.onTemperatureChanged(temperature);
        }
    }
}