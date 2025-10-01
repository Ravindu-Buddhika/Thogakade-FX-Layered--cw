package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import modle.Item;
import repository.ItemRepository;
import repository.ItemRepositoryImpl;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemServiceImpl implements ItemService{
    ObservableList<Item> items= FXCollections.observableArrayList();
    ItemRepository itemRepository=new ItemRepositoryImpl();

    @Override
    public void addItems(Item item) {
        itemRepository.addItems(item);
    }

    @Override
    public void upadateItems(Item item) {
        itemRepository.upadateItems(item);
    }

    @Override
    public void deleteItems(String id) {
        itemRepository.deleteItems(id);
    }

    @Override
    public ObservableList<Item> getAllItemDetails() {
        ResultSet resultSet =itemRepository.getAllItemDetails();
        try {
            while (resultSet.next()) {
                items.add(new Item(
                        resultSet.getString("item_id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"),
                        resultSet.getDouble("unit_price"),
                        resultSet.getInt("stock")
                ));
            }
            return items;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
