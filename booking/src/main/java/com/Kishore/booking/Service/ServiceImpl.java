package com.Kishore.booking.Service;

import com.Kishore.booking.Entity.Calender_2025;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceImpl  {

    List<Calender_2025> getAllDetails();

    List<Calender_2025> getMonthDetails(String month);

    public void updateOneDay(int date, String month, String name);

    public void deleteEvent (int date, String month);

    public void bookEvent(int date, String month, String name, double rent, double deposit, double otherAllowances,String advancePerson);

    public double getBalance(int date,  String month);

    public void paid(int date, String month, double amount);

    public void upadteElectricUnits(int date, String month, double amount);

    public double getTotalBalance(int date, String month);

    public void setElectricBill(int date, String month);
}

