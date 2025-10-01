package repository;

import database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;
import modle.Order;
import modle.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdersRepositoryImpl implements OrdersRepository {
    Connection connection;
    {
        try {
            connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet loadAllOrderdata() {
        ObservableList <Order> orders= FXCollections.observableArrayList();
        System.out.println("controller run");
        try {
            PreparedStatement preparedStatement= connection.prepareStatement("SELECT * FROM orders");
            ResultSet resultSet= preparedStatement.executeQuery();

            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getOrder(String orderID) {
        try {
            PreparedStatement preparedStatement= connection.prepareStatement("SELECT * FROM order_item WHERE order_id =(?)");
            preparedStatement.setString(1,orderID);
            ResultSet resultSet= preparedStatement.executeQuery();

            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getCustomer(String orderID) {
        try {
            Connection connection=DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement= connection.prepareStatement("SELECT * FROM customer WHERE customer_id =(?)");
            preparedStatement.setString(1,orderID);
            ResultSet resultSet= preparedStatement.executeQuery();

            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
