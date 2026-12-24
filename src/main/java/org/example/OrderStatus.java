package org.example;

public enum OrderStatus {
    PENDING("Waiting for payment"),
    PAID("Paid, eaiting to be shipped"),
    SHIPPED("On the way to the customer"),
    DELIVERED("Delivered to the customer"),
    CANCELLED("Cancelled");
    private final String label;

    OrderStatus(String label){
        this.label = label;
    }
    public  String getLabel(){
        return label;
    }
    public boolean canMoveTo(OrderStatus next){
       return switch (this){
            case PENDING -> next == OrderStatus.PAID || next== OrderStatus.CANCELLED;
            case PAID ->next == OrderStatus.SHIPPED || next == OrderStatus.CANCELLED;
           case SHIPPED -> next ==OrderStatus.DELIVERED;
           case DELIVERED , CANCELLED -> false;
        };
    }


}

