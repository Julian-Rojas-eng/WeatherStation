/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subject;

/**
 *
 * @author Carlos Julian Rojas Romero
 */

import observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class WeatherDisplay implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private float temperature, humidity, pressure;

    @Override public void registerObserver(Observer o){ if(o!=null && !observers.contains(o)) observers.add(o); }
    @Override public void removeObserver(Observer o){ observers.remove(o); }
    @Override public void notifyObservers(){ for (Observer o: observers) o.update(temperature, humidity, pressure); }

    public void setMeasurements(float t, float h, float p){
        this.temperature=t; this.humidity=h; this.pressure=p;
        notifyObservers();
    }
    public float getTemperature(){ return temperature; }
    public float getHumidity(){ return humidity; }
    public float getPressure(){ return pressure; }
}
