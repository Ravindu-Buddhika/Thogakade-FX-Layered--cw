package repository;

import javafx.collections.ObservableList;
import modle.Customer;
import modle.Order;
import modle.OrderItem;

import java.sql.ResultSet;

public interface OrdersRepository {
    ResultSet loadAllOrderdata();
    ResultSet getOrder(String orderID);
    ResultSet getCustomer(String orderID);
}
