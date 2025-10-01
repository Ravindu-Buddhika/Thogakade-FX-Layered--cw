package repository;

import database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Customer;
import modle.Item;
import modle.Order;
import modle.OrderItem;

import java.sql.*;

public class PlaceOrderRepositoryImpl implements PlaceOrderRepository {
    Connection connection;

    {
        try {
            connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet searchCustomer(String number) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM customer WHERE phone = ?");
            preparedStatement.setString(1, number);
            ResultSet resultSet= preparedStatement.executeQuery();
            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void additems(OrderItem item) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO order_item (order_id, item_id, qty, discount, price) VALUES (?,?,?,?,?)");
            preparedStatement.setString(1,item.getOderID());
            preparedStatement.setString(2,item.getItemID());
            preparedStatement.setInt(3, (item.getQty()));
            preparedStatement.setDouble(4, item.getDis());
            preparedStatement.setDouble(5,item.getPrice());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void deleteOders(OrderItem item) {
        String id= item.getOderID();
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("DELETE FROM order_item WHERE order_id = ?");
            preparedStatement.setString(1, id);
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public ResultSet searchItems(String itemName) {
        ObservableList <Item> items= FXCollections.observableArrayList();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM item WHERE name LIKE ?");
            preparedStatement.setString(1, "%" + itemName + "%");
            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ObservableList<Item> LoadAllItems() {
        return null;
    }

    @Override
    public void UpdateOrder(Order order) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO orders (order_id, customer_id, order_date, total) VALUES (?, ?, ?, ?)");
            preparedStatement.setString(1,order.getOrderId());
            preparedStatement.setString(2,order.getCustomerId());
            preparedStatement.setDate(3, Date.valueOf(order.getOrderDate()));
            preparedStatement.setDouble(4,order.getTotal());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addcustomer(Customer customer) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO customer (customer_id, name, address, email, phone)VALUES (?, ?, ?, ?, ?)");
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
    public String getLastOrder() {
        PreparedStatement preparedStatement= null;
        try {
            preparedStatement = connection.prepareStatement("SELECT * FROM orders ORDER BY order_id DESC LIMIT 1");
            ResultSet resultSet= preparedStatement.executeQuery();
            if (resultSet.next()) {
                String id = resultSet.getString("order_id");
                return id;
            }else{
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void getItemsFromStock(String orderID, int Qty){
        try {
            PreparedStatement preparedStatement= connection.prepareStatement("UPDATE item SET stock = ? WHERE item_id = ?");
            preparedStatement.setInt(1,Qty);
            preparedStatement.setString(2,orderID);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void putItemsIntoStock(String orderId, String itemId) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("DELETE FROM order_item WHERE order_id = ? AND item_id = ?");
            preparedStatement.setString(1, orderId);
            preparedStatement.setString(2,itemId);
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
