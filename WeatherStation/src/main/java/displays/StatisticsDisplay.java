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

public class StatisticsDisplay implements Observer, DisplayElement {
    private float min=Float.POSITIVE_INFINITY, max=Float.NEGATIVE_INFINITY, sum=0; private int count=0;
    public StatisticsDisplay(subject.Subject weatherData){ weatherData.registerObserver(this); }
    @Override public void update(float t, float h, float p){ min=Math.min(min,t); max=Math.max(max,t); sum+=t; count++; display(); }
    @Override public void display(){ System.out.println("Stats: avg " + (sum/count) + " C, min " + min + " C, max " + max + " C"); }
}

