package com.Kishore.booking.Service;
import com.Kishore.booking.Entity.Calender_2025;
import com.Kishore.booking.Repository.RepositoryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ServiceCalender implements ServiceImpl {

    @Autowired
    RepositoryInterface repository;

    @Override
    public List<Calender_2025> getAllDetails() {
        return repository.findAll();
    }

    @Override
    public List<Calender_2025> getMonthDetails(String month) {
        List<Calender_2025> list = new ArrayList<>();
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month)) {
                list.add(calender);
            }
        }
        return list;
    }

    @Override
    public void updateOneDay(int date, String month, String name) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {

                calender.setBooked("Booked by " + name);
                repository.save(calender);
            }
        }
    }

    @Override
    public void deleteEvent(int date, String month) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                calender.setBooked(null);
                calender.setTotal(0);
                calender.setBalance(0);
                calender.setRent(0);
                calender.setDeposit(0);
                calender.setOtherAllowances(0);
                calender.setPersonAdvance(null);
                calender.setPersonTotal(null);
                calender.setElectricUnits(0.0);
                repository.save(calender);
            }
        }
    }

    @Override
    public void bookEvent(int date, String month, String name, double rent, double deposit, double otherAllowances, String advancePerson) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                calender.setBooked("Booked by " + name);
                calender.setRent(rent);
                calender.setDeposit(deposit);
                calender.setOtherAllowances(otherAllowances);
                calender.setBalance(calender.getRent() - calender.getDeposit() + calender.getOtherAllowances());
                calender.setTotal(calender.getRent() + calender.getOtherAllowances());
                calender.setPersonAdvance(advancePerson);
                repository.save(calender);
            }
        }
    }

    @Override
    public double getBalance(int date, String month) {
        double balance = 0;
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                balance += calender.getBalance();
                //balance = balance + calender.getBalance()+(calender.getElectricUnits()*5);
            }
        }
        return balance;
    }

    @Override
    public void paid(int date, String month, double amount) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                if ((calender.getBalance()+calender.getElecrtricBill())== amount) {
                    calender.setBalance(0);
                    calender.setTotal(calender.getTotal() + calender.getElecrtricBill());
                }
                repository.save(calender);
            }
        }
    }

    @Override
    public void upadteElectricUnits(int date, String month, double units) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                calender.setElectricUnits(units);
                repository.save(calender);
            }
        }
    }

    @Override
    public double getTotalBalance(int date, String month) {
        double balance = 0;
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                balance += calender.getBalance() + (calender.getElecrtricBill());
            }
        }
        return balance;
    }

    @Override
    public void setElectricBill(int date, String month) {
        for (Calender_2025 calender : repository.findAll()) {
            if (calender.getMonth_name().equals(month) && calender.getDay_of_month() == date) {
                calender.setElecrtricBill(calender.getElectricUnits()*13);
                repository.save(calender);
            }
        }
    }

}