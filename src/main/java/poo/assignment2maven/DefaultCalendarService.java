/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.assignment2maven;
import java.time.DayOfWeek;
import java.time.LocalDate;
/**
 *
 * @author igdel
 */
public class DefaultCalendarService implements CalendarService {
    @Override 
    public boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek(); 
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY; 
    }
}
