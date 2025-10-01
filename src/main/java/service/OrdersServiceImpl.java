package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;
import modle.Order;
import modle.OrderItem;
import repository.OrdersRepository;
import repository.OrdersRepositoryImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdersServiceImpl implements OrdersService{
    OrdersRepository ordersRepository=new OrdersRepositoryImpl();
    @Override
    public ObservableList<Order> loadAllOrderdata() {
        ObservableList <Order> orders= FXCollections.observableArrayList();
        ResultSet resultSet=ordersRepository.loadAllOrderdata();
        try {
            while (resultSet.next()){
                orders.add(new Order(
                        resultSet.getString("order_id"),
                        resultSet.getString("customer_id"),
                        resultSet.getDate("order_date").toLocalDate(),
                        resultSet.getDouble("total")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return orders;
    }

    @Override
    public ObservableList<OrderItem> getOrder(String orderID) {
        ObservableList <OrderItem> orderItems= FXCollections.observableArrayList();
        ResultSet resultSet= ordersRepository.getOrder(orderID);
        try {
            while (resultSet.next()){
                orderItems.add(new OrderItem(
                        resultSet.getString("order_id"),
                        resultSet.getString("item_id"),
                        resultSet.getInt("qty"),
                        resultSet.getDouble("discount"),
                        resultSet.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return orderItems;
    }

    @Override
    public ObservableList<Customer> getCustomer(String orderID) {
        ObservableList <Customer> customers=FXCollections.observableArrayList();
        ResultSet resultSet=ordersRepository.getCustomer(orderID);
        try {
            while (resultSet.next()){
                customers.add(new Customer(
                        resultSet.getString("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("address"),
                        resultSet.getString("email"),
                        resultSet.getString("phone")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return customers;
    }
}
