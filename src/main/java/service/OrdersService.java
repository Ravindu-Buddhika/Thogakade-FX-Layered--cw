package service;

import javafx.collections.ObservableList;
import modle.Customer;
import modle.Order;
import modle.OrderItem;

public interface OrdersService {
    ObservableList<Order> loadAllOrderdata();
    ObservableList <OrderItem> getOrder(String orderID);
    public ObservableList<Customer> getCustomer(String orderID);
}
