package com.Kishore.booking.Controller;

import com.Kishore.booking.Entity.Calender_2025;
import com.Kishore.booking.Service.ServiceCalender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.List;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/Calender")
public class Controller {

    @Autowired
    ServiceCalender service;
    @GetMapping("/getDetails")
    public List<Calender_2025> getAllDetails(){
        return service.getAllDetails();
    }
    @GetMapping("/getMonthDetails/{month}")
    public List<Calender_2025> getMonthDetails(@PathVariable String month){
        return service.getMonthDetails(month);
    }
    @PutMapping("/updateOneDay/{date}/{month}/{name}")
    public void updateOneDay(@PathVariable int date, @PathVariable String month, @PathVariable String name) {
        service.updateOneDay(date,month,name);
    }
    @PutMapping("/deleteEvent/{date}/{month}")
    public void deleteEvent(@PathVariable int date, @PathVariable String month) {
        service.deleteEvent(date,month);
    }
    @PutMapping("/bookEvent/{date}/{month}/{name}/{rent}/{deposit}/{otherAllowances}/{advancePerson}")
    public void bookEvent(@PathVariable int date, @PathVariable String month, @PathVariable String name, @PathVariable double rent, @PathVariable double deposit, @PathVariable double otherAllowances, @PathVariable String advancePerson) {
        service.bookEvent(date, month, name, rent, deposit, otherAllowances, advancePerson);
    }
    @GetMapping("/showBalance/{date}/{month}")
    public double getBalance(@PathVariable int date, @PathVariable String month){
        return service.getBalance( date, month);
    }
    @PutMapping("/Paid/{date}/{month}/{amount}")
    public void paid(@PathVariable int date, @PathVariable String month, @PathVariable double amount){
        service.paid(date, month, amount);
    }

    @PutMapping("/upadteElectricUnits/{date}/{month}/{units}")
    public void upadteElectricUnits(@PathVariable int date, @PathVariable String month, @PathVariable double units){
        service.upadteElectricUnits(date, month, units);
    }
    @GetMapping("/getTotalBalance/{date}/{month}")
    public double getTotalBalance(@PathVariable int date, @PathVariable String month){
        return service.getTotalBalance(date, month);
    }
    @PutMapping("/setElectricBill/{date}/{month}")
    public void setElectricBill(@PathVariable int date, @PathVariable String month){
        service.setElectricBill(date, month);
    }
}
