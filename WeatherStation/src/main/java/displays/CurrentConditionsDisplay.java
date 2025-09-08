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

public class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temp, humidity;
    public CurrentConditionsDisplay(subject.Subject weatherData){ weatherData.registerObserver(this); }
    @Override public void update(float t, float h, float p){ this.temp=t; this.humidity=h; display(); }
    @Override public void display(){ System.out.println("Current: " + temp + " C, " + humidity + " percent "); }
}
