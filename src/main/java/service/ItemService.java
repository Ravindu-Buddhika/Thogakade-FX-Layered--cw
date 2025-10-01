package service;

import javafx.collections.ObservableList;
import modle.Item;

import java.sql.ResultSet;

public interface ItemService {
    void addItems(Item item);
    void upadateItems(Item item);
    void deleteItems(String id);
    ObservableList<Item> getAllItemDetails();
}
