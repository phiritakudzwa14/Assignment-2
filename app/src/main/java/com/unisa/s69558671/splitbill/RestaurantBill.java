package com.unisa.s69558671.splitbill;

/*
 * Student Number : 69558671
 * Application    : S69558671 - Split the Bill
 * Purpose        : RestaurantBill extends Bill (inheritance). It adds the
 *                   18% tip calculation and keeps track of the selected
 *                   service quality from the Spinner on the input screen.
 */
public class RestaurantBill extends Bill {

    private static final double TIP_PERCENTAGE = 0.18;
    private String serviceQuality;

    public RestaurantBill(double amount, int numberOfPeople, String serviceQuality) {
        super(amount, numberOfPeople);
        this.serviceQuality = serviceQuality;
    }

    public double getTipAmount() {
        return amount * TIP_PERCENTAGE;
    }

    public double getTotalWithTip() {
        return amount + getTipAmount();
    }

    @Override
    public double getAmountPerPerson() {
        if (numberOfPeople <= 0) {
            return 0;
        }
        return getTotalWithTip() / numberOfPeople;
    }

    public String getServiceQuality() {
        return serviceQuality;
    }
}
