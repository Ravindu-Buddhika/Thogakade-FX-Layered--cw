package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;
import modle.Item;
import modle.Order;
import modle.OrderItem;
import repository.PlaceOrderRepository;
import repository.PlaceOrderRepositoryImpl;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlaceOrderServiceImpl implements PlaceOrderService{
    PlaceOrderRepository placeOrderRepository=new PlaceOrderRepositoryImpl();
    ObservableList <Item> items= FXCollections.observableArrayList();

    @Override
    public Customer searchCustomer(String name) {
        Customer customer = null;
        ResultSet resultSet= placeOrderRepository.searchCustomer(name);
        try {
            if (resultSet.next()) {
                customer = new Customer(
                        resultSet.getString("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("address"),
                        resultSet.getString("email"),
                        resultSet.getString("phone")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return customer;
    }

    @Override
    public void additems(OrderItem item) {
        placeOrderRepository.additems(item);
    }

    @Override
    public void deleteOders(OrderItem item) {
        placeOrderRepository.deleteOders(item);
    }

    @Override
    public ObservableList<Item> searchItems(String itemName) {
        ResultSet resultSet=placeOrderRepository.searchItems(itemName);
        while (true) {
            try {
                if (!resultSet.next()) break;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            Item item = null;
            try {
                item = new Item(
                        resultSet.getString("item_id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"),
                        resultSet.getDouble("unit_price"),
                        resultSet.getInt("stock")
                );
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            items.add(item);
        }
        return items;
    }

    @Override
    public ObservableList<Item> LoadAllItems() {
        return null;
    }

    @Override
    public void UpdateOrder(Order order) {
        placeOrderRepository.UpdateOrder(order);
    }

    @Override
    public void addcustomer(Customer customer) {
        placeOrderRepository.addcustomer(customer);
    }

    @Override
    public String getLastOrder() {
        String lastOrderId = placeOrderRepository.getLastOrder();
        System.out.println(lastOrderId);
        if (lastOrderId != null && lastOrderId.length() > 1) {
            String numericPart = lastOrderId.substring(1);
            int number = Integer.parseInt(numericPart);
            number++;
            String newOrderId = "O" + String.format("%03d", number);
            return newOrderId;
        } else {
            // First order case or error fallback
            return "O001";
        }
    }
    @Override
    public void getItemsFromStock(String orderID, int Qty){
        placeOrderRepository.getItemsFromStock(orderID,Qty);
    }

    @Override
    public void putItemsIntoStock(String orderId, String itemId) {
        placeOrderRepository.putItemsIntoStock(orderId,itemId);
    }
}
