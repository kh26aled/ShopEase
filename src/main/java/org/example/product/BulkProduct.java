package org.example.product;

public class BulkProduct extends Product {
    private final int bulkThreshold;
    private final double discountPercent;
    public BulkProduct(String id, String name, double basePrice,int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if (bulkThreshold < 2){
            throw new IllegalArgumentException("bulkThreshold Must be at least 2.");
        }
        if (discountPercent  <= 0 || discountPercent >50){
            throw  new IllegalArgumentException("Discount percent must be greater than 0 and at most 50");
        }

        this.bulkThreshold =bulkThreshold;
        this.discountPercent = discountPercent;




    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    @Override
    public double calculateItemTotal(int quantity)
    {
        validDateQuantity(quantity);
        double total =  quantity *  getBasePrice();

        if (quantity < getBulkThreshold()){
          return  total;
        }
        return total -  total *(getDiscountPercent() / 100);
    }

    @Override
    public String getPricingNote() {
        return getDiscountPercent() + "% OFF when buying " + getBulkThreshold() +" or more ";
    }
}
