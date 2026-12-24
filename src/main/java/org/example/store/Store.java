package org.example.store;

import org.example.order.Order;
import org.example.product.BulkProduct;
import org.example.product.FragileProduct;
import org.example.product.Product;
import org.example.product.RegularProduct;

import java.util.ArrayList;
import java.util.List;

public class Store {

  private List<Product> catalog = new ArrayList<>();
  private List<Order> orders = new ArrayList<>();
  private int nextOrderNumber = 1001;

  public Store(){
      catalog.add(new RegularProduct("P1","Wireless Mouse",350));
      catalog.add(new BulkProduct("P2", "USB-C Cable",120,5,10));
      catalog.add(new FragileProduct("P3", "Glass Vase", 480 ,30));
      catalog.add(new BulkProduct("P4", "Notebook A5", 45,10,15));
      catalog.add(new RegularProduct("P5" ,"Desk Lamp" , 900));
      catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260 ,20));
  }

    public List<Product> getCatalog(){
      return List.copyOf(catalog);
    }


    public Product findProduct(String productId){
      for (Product product : catalog){
          if (productId.trim().equalsIgnoreCase(product.getId())){
              return product;
          }
      }
        throw new IllegalArgumentException( "Product not found: " + productId);
    }


    public Order createOrder(String customerName){
      Order order= new Order("ORD-"+nextOrderNumber,customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;
    }

    public Order findOrder(String orderId){
      for (Order order:orders){
          if (orderId.trim().equalsIgnoreCase(order.getOrderId())){
              return order;
          }
      }
        throw new IllegalArgumentException( "Order not found:" + orderId);
    }

    public List<Order> getAllOrders(){
      return List.copyOf(orders);
    }
}
