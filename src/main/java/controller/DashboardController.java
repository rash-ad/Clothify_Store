package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class DashboardController {

    @FXML
    private Label lblDashboard;

    @FXML
    private Label lblOrderQty;

    @FXML
    private Label lblProductQty;

    @FXML
    private Label lblStockQty;

    @FXML
    private TableView<?> tbleOrders;

    public void btnProductsOnAction(ActionEvent actionEvent) {
    }

    public void btnCategoriesOnAction(ActionEvent actionEvent) {
    }
}
