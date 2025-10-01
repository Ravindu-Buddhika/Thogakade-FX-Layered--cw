package repository;

import javafx.collections.ObservableList;
import modle.Item;

import java.sql.ResultSet;

public interface ItemRepository {
    public void addItems(Item item);
    public void upadateItems(Item item);
    public void deleteItems(String id);
    public ResultSet getAllItemDetails();
}
