/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package displays;

/**
 *
 * @author Carlos Julian Rojas Romero
 */

import observer.Observer;
import observer.DisplayElement;

public class ForecastDisplay implements Observer, DisplayElement {
    private Float last = null; private float current;
    public ForecastDisplay(subject.Subject weatherData){ weatherData.registerObserver(this); }
    @Override public void update(float t, float h, float p){ last = (last==null)? p : current; current=p; display(); }
    @Override public void display(){
        String trend = (last==null || current==last) ? "No changes" : (current>last?"Improving":"Getting Worse");
        System.out.println("Forecast: " + trend + " (pressure " + current + " hPa)");
    }
}
