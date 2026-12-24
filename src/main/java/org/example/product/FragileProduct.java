package org.example.product;

public class FragileProduct extends Product{
    private final double packagingFee;
    public FragileProduct(String id, String name, double basePrice,double packagingFee) {
        super(id, name, basePrice);

        if (packagingFee < 0){
            throw  new IllegalArgumentException("packagingFee Must be 0 or more.");
        }
        this.packagingFee= packagingFee;
    }

    public double getPackagingFee() {
        return packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validDateQuantity(quantity);

        return (getBasePrice() + getPackagingFee()) * quantity;
    }

    @Override
    public String getPricingNote() {
        return "+" + getPackagingFee() + " packaging fee per unit.";
    }
}
