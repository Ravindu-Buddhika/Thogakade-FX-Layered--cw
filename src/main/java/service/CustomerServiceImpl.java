package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;
import repository.CustomerRepository;
import repository.CustomerRepositoryImpl;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerServiceImpl implements CustomerService{
    ObservableList<Customer> customers= FXCollections.observableArrayList();
    CustomerRepository customerRepository=new CustomerRepositoryImpl();

    @Override
    public void addCustomer(Customer customer) {
        customerRepository.addCustomer(customer);
    }

    @Override
    public void updateCustomer(Customer customer) {
        customerRepository.updateCustomer(customer);
    }

    @Override
    public void deleteCustomer(String id) {
        customerRepository.deleteCustomer(id);

    }

    @Override
    public ObservableList<Customer> getAllCustomerDetails() {
        ResultSet resultSet= customerRepository.getAllCustomerDetails();
        try {
            while(resultSet.next()) {
                customers.add(new Customer(
                        resultSet.getString("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("address"),
                        resultSet.getString("email"),
                        resultSet.getString("phone")
                ));
            }
            return customers;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

