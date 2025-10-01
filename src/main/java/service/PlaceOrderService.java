package service;

import javafx.collections.ObservableList;
import modle.Customer;
import modle.Item;
import modle.Order;
import modle.OrderItem;

import java.sql.ResultSet;

public interface PlaceOrderService {
    Customer searchCustomer(String name);
    void additems(OrderItem item);
    void deleteOders(OrderItem item);
    ObservableList<Item> searchItems(String itemName);
    ObservableList<Item> LoadAllItems();
    void UpdateOrder(Order order);
    void addcustomer(Customer customer);
    String getLastOrder();
    void getItemsFromStock(String orderID,int Qty);
    public void putItemsIntoStock(String orderId, String itemId);
}
