package org.example.payment;

public class CashOnDelivery implements PaymentMethod{
    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 25;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > 5000){
            System.out.println("payment declined");
            return false;
        }
        System.out.println("accepted payment");
        return true;
    }
}
