package com.Kishore.booking.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "calender")
public class Calender_2025 {
    private String month_name;
    private int day_of_month;
    @Id
    private  String calendar_date;
    private String booked;
    private double rent;
    private double deposit;
    private double otherAllowances;
    private double Balance;
    private double total;
    private String personAdvance;
    private String personTotal;
    private double electricUnits;
    public double elecrtricBill;

    public String getMonth_name() {
        return month_name;
    }
    public void setMonth_name(String month_name) {
        this.month_name = month_name;
    }
    public int getDay_of_month() {
        return day_of_month;
    }
    public void setDay_of_month(int day_of_month) {
        this.day_of_month = day_of_month;
    }
    public String getCalendar_date() {
        return calendar_date;
    }
    public void setCalendar_date(String calendar_date) {
        this.calendar_date = calendar_date;
    }
    public String getBooked() {
        return booked;
    }
    public void setBooked(String booked) {
        this.booked = booked;
    }
    public double getRent() {
        return rent;
    }
    public void setRent(double rent) {
        this.rent = rent;
    }
    public double getDeposit() {
        return deposit;
    }
    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }
    public double getOtherAllowances() {
        return otherAllowances;
    }
    public void setOtherAllowances(double otherAllowances) {
        this.otherAllowances = otherAllowances;
    }
    public double getBalance() {
        return Balance;
    }
    public void setBalance(double balance) {
        Balance = balance;
    }
    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }
    public String getPersonAdvance() {
        return personAdvance;
    }
    public void setPersonAdvance(String personAdvance) {
        this.personAdvance = personAdvance;
    }
    public String getPersonTotal() {
        return personTotal;
    }
    public void setPersonTotal(String personTotal) {
        this.personTotal = personTotal;
    }
    public double getElectricUnits() {
        return electricUnits;
    }
    public void setElectricUnits(double electricUnits) {
        this.electricUnits = electricUnits;
    }

    public double getElecrtricBill() {
        return elecrtricBill;
    }
    public void setElecrtricBill(double elecrtricBill) {
        this.elecrtricBill = elecrtricBill;
    }
}


