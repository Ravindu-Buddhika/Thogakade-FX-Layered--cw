package repository;

import modle.Customer;

import java.sql.ResultSet;

public interface CustomerRepository {
    public void addCustomer(Customer customer);
    public void updateCustomer(Customer customer);
    public void deleteCustomer(String id);
    public ResultSet getAllCustomerDetails();
}
