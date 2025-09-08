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

public class ThirdPartyDisplay implements Observer, DisplayElement {
    float t,h,p;
    public ThirdPartyDisplay(subject.Subject weatherData){ weatherData.registerObserver(this); }
    @Override public void update(float t, float h, float p){ this.t=t; this.h=h; this.p=p; display(); }
    @Override public void display(){ System.out.println("3rd: t="+t+" C, h="+h+" percent , p="+p+" hPa"); }
}

