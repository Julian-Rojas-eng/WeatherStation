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

public class HeatIndexDisplay implements Observer, DisplayElement {

    // Coefficients for HI in °C 
    private static final double c1 = -8.78469475556;
    private static final double c2 =  1.61139411;
    private static final double c3 =  2.33854883889;
    private static final double c4 = -0.14611605;
    private static final double c5 = -0.012308094;
    private static final double c6 = -0.0164248277778;
    private static final double c7 =  0.002211732;
    private static final double c8 =  0.00072546;
    private static final double c9 = -0.000003582;

    private double heatIndex; //°C

    public HeatIndexDisplay(subject.Subject weatherData) {
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float tempC, float humidity, float pressure) {
        double T = tempC;        // °C
        double R = humidity;     

        heatIndex = c1
                + c2*T + c3*R + c4*T*R
                + c5*T*T + c6*R*R
                + c7*T*T*R + c8*T*R*R
                + c9*T*T*R*R;

        display();
    }

    @Override
    public void display() {
        System.out.printf("Heat Index: %.1f C%n", heatIndex);
    }
}

