package org.example.payment;

public class WalletPayment implements PaymentMethod{
    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance){

        if (phoneNumber == null || !phoneNumber.matches("[0-9]+") ||
        phoneNumber.length() != 11){
            throw  new IllegalArgumentException("phoneNumber must be 11 digits");
        }else if (!phoneNumber.startsWith("01")){
            throw  new IllegalArgumentException("phoneNumber must start with (01)");
        }


        if ( balance < 0){
            throw  new IllegalArgumentException("balance Must be 0 or more.");
        }

        this.phoneNumber =phoneNumber;
        this.balance =balance;
    }

    @Override
    public String getName() {
        return "Wallet " + phoneNumber ;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0;
    }

    @Override
    public boolean pay(double amount) {
        if  (amount > 0 && balance >= amount){
            balance -= amount;
            System.out.println("accepted payment");
            return true;
        }
        System.out.println("payment declined\n" + "your balance is less than" + amount);
        return false;
    }
}
