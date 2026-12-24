package org.example.order;

import org.example.OrderStatus;
import org.example.payment.PaymentMethod;
import org.example.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private String orderId;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDING;
    private String paymentMethodName = "";
    private double paymentFee = 0;
    private  double amountPaid = 0;

    public  Order(String orderId, String customerName){
        if (customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("invalid customer Name! ");
        }

        this.orderId = orderId;
        this.customerName = customerName.trim();

    }

    private void changeStatus(OrderStatus next) {
        if (!status.canMoveTo(next)) {
            throw new IllegalStateException(
                    "Cannot move order " + orderId +
                            " from " + status + " to " + next + "."
            );
        }
        status = next;

    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public OrderItem addItem(Product product, int quantity){
        if (getStatus() != OrderStatus.PENDING){
           throw new IllegalStateException ("Items can only be added while the order is PENDING.\n" +
                   "Current status: "+ getStatus());
        }

        if (product == null){
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity < 1 || quantity >50){
            throw new IllegalArgumentException("Quantity must be between 1 and 50");
        }

        for (OrderItem item: getItems()){
            if (item.getProduct().getId().equals(product.getId())){
                item.increaseQuantity(quantity);
                return  item;
            }
        }
        OrderItem newItem = new OrderItem(product,quantity);
        items.add(newItem);
        return  newItem;
    }

    public void removeItem(String productId){
        if (getStatus() != OrderStatus.PENDING){
            throw new IllegalStateException ("Items can only be removed while the order is PENDING.\n" +
                    "Current status: "+ getStatus());
        }

        for (int i =0 ; i <items.size();i++){
            if (items.get(i).getProduct().getId().equalsIgnoreCase(productId)){
                items.remove(i);
                return;

            }

        }
        throw  new IllegalArgumentException("product " + productId+ " is not in order "+ getOrderId());
    }


    public double calculateTotal(){
        double total = 0;
        for (OrderItem item : getItems()){
           total += item.getTotal();
        }
       return total;
    }

    public boolean pay(PaymentMethod method){
        if (method == null){
            throw  new IllegalArgumentException("Must select payment method ");
        }
        if (getStatus() != OrderStatus.PENDING){
            throw new IllegalStateException (" order is already Paid");

        }
        if (items.isEmpty()){
            throw  new IllegalStateException( "Cannot pay for an empty order");
        }
        double total =calculateTotal();
       double fee = method.calculateFee(total);
       boolean pay = method.pay(total + fee);
       if (pay){
           paymentMethodName = method.getName();
           paymentFee = fee;
           amountPaid = total+ fee;
           changeStatus(OrderStatus.PAID);
           return true;

       }
        System.out.println("payment declined");
       return false;

    }

    public void ship(){

        changeStatus(OrderStatus.SHIPPED);

    }

    public void deliver(){

        changeStatus(OrderStatus.DELIVERED);
    }

    public double cancel(){
        if (getStatus() != OrderStatus.PENDING && getStatus() !=OrderStatus.PAID){
            throw  new IllegalStateException("Cannot move order " + orderId +
                    " from " + status + " to CANCELLED.");
        }

        if (getStatus() == OrderStatus.PENDING){
            changeStatus(OrderStatus.CANCELLED);
            return 0;
        }
        double refundedAmount = getAmountPaid() - getPaymentFee();
        changeStatus(OrderStatus.CANCELLED);
        return refundedAmount;
    }
}

