/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author Carlos Julian Rojas Romero
 */

import subject.WeatherDisplay;
import displays.CurrentConditionsDisplay;
import displays.StatisticsDisplay;
import displays.ForecastDisplay;
import displays.ThirdPartyDisplay;
import displays.HeatIndexDisplay;

public class WeatherStation {
    public static void main(String[] args) {
        WeatherDisplay wd = new WeatherDisplay();
        new CurrentConditionsDisplay(wd);
        new StatisticsDisplay(wd);
        new ForecastDisplay(wd);
        new ThirdPartyDisplay(wd);
        new HeatIndexDisplay(wd);

        wd.setMeasurements(26.3f, 65f, 1013.1f);
        wd.setMeasurements(27.8f, 70f, 1012.4f);
        wd.setMeasurements(25.4f, 90f, 1009.9f);
    }
}

