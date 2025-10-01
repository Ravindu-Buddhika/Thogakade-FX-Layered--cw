package repository;

import database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerRepositoryImpl implements CustomerRepository{

    ObservableList<Customer> customers= FXCollections.observableArrayList();
    Connection connection;

    {
        try {
            connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addCustomer(Customer customer) {
        try {
            PreparedStatement preparedStatement= connection.prepareStatement( "INSERT INTO customer (customer_id, name, address, email, phone) VALUES (?, ?, ?, ?, ?)"
            );
            preparedStatement.setString(1, customer.getId());
            preparedStatement.setString(2, customer.getName());
            preparedStatement.setString(3, customer.getAddress());
            preparedStatement.setString(4, customer.getEmail());
            preparedStatement.setString(5, customer.getPhone());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void updateCustomer(Customer customer) {
        try {
            PreparedStatement preparedStatement= connection.prepareStatement("UPDATE customer SET email = ?, phone = ? WHERE customer_id = ?");
            preparedStatement.setString(1,customer.getEmail());
            preparedStatement.setString(2,customer.getPhone());
            preparedStatement.setString(3,customer.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCustomer(String id) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("DELETE FROM customer WHERE customer_id = ?");
            preparedStatement.setString(1, id);
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getAllCustomerDetails() {
        try {
            Connection connection= DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement=connection.prepareStatement("SELECT * FROM customer");
            ResultSet resultSet=preparedStatement.executeQuery();
             return resultSet;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
