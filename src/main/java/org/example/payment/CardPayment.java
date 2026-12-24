package org.example.payment;

public class CardPayment implements PaymentMethod{


    private String cardHolderName;
    private String  cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName,String cardNumber,double availableLimit){
        if (cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("Holder Name cannot be nul");
        }
        if (cardNumber == null || cardNumber.length() != 16 || !cardNumber.matches("[0-9]+")){
            throw new IllegalArgumentException("card Number must be 16 digits.");
        }

        if (availableLimit <= 0){
            throw new IllegalArgumentException("available Limit Must be greater than 0.");
        }
        this.cardHolderName=cardHolderName ;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit ;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }


    public double getAvailableLimit() {
        return availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending: " + cardNumber.substring(12);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal * 0.02;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <=0 ||amount > getAvailableLimit()){

            System.out.println("payment declined\n" + "Available Limit is less than" + amount);
            return false;
        }
        availableLimit -= amount;
        System.out.println("accepted payment");
        return true;
    }
}
