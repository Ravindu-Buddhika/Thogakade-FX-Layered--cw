package service;

import javafx.collections.ObservableList;
import modle.Customer;

import java.sql.ResultSet;

public interface CustomerService {
    public void addCustomer(Customer customer);
    public void updateCustomer(Customer customer);
    public void deleteCustomer(String id);
    public ObservableList<Customer> getAllCustomerDetails();
}
