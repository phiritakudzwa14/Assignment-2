package com.unisa.s69558671.splitbill;

/*
 * Student Number : 69558671
 * Application    : S69558671 - Split the Bill
 * Purpose        : Base class representing a generic bill. Holds the total
 *                   amount and number of people, and works out an equal
 *                   share per person. RestaurantBill extends this class to
 *                   demonstrate inheritance.
 */
public class Bill {

    protected double amount;
    protected int numberOfPeople;

    public Bill(double amount, int numberOfPeople) {
        this.amount = amount;
        this.numberOfPeople = numberOfPeople;
    }

    public double getAmount() {
        return amount;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public double getAmountPerPerson() {
        if (numberOfPeople <= 0) {
            return 0;
        }
        return amount / numberOfPeople;
    }
}
