package repository;

import database.DBConnection;
import modle.Item;

import javax.swing.text.html.HTMLDocument;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemRepositoryImpl implements ItemRepository{
    Connection connection;

    {
        try {
            connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addItems(Item item) {
        try {
            PreparedStatement preparedStatement= connection.prepareStatement( "INSERT INTO item (item_id, name, description, unit_price, stock) VALUES (?, ?, ?, ?, ?)"
            );
            preparedStatement.setString(1, item.getId());
            preparedStatement.setString(2, item.getName());
            preparedStatement.setString(3, item.getDiscription());
            preparedStatement.setDouble(4, item.getPrice());
            preparedStatement.setInt(5, item.getStock());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void upadateItems(Item item) {
        try {
            PreparedStatement preparedStatement= connection.prepareStatement("UPDATE item SET unit_price = ?, stock = ? WHERE item_id = ?");
            preparedStatement.setDouble(1,item.getPrice());
            preparedStatement.setInt(2,item.getStock());
            preparedStatement.setString(3,item.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteItems(String id) {
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("DELETE FROM item WHERE item_id = ?");
            preparedStatement.setString(1, id);
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getAllItemDetails() {
        PreparedStatement preparedStatement= null;
        try {
            preparedStatement = connection.prepareStatement("SELECT * FROM item");
            ResultSet resultSet=preparedStatement.executeQuery();

            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
