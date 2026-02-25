package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;

public class MenubarController {

    @FXML
    private Label lblSales;

    @FXML
    private Label lblTotalOrders;

    @FXML
    private Label lblTotalProducts;

    @FXML
    private TableView<?> tableProducts;

    @FXML
    private AnchorPane mainRoot;
    @FXML
    private Button btnCategories;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnOrders;

    @FXML
    private Button btnProducts;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSettings;


    @FXML
    public void btnCategoriesOnAction(javafx.event.ActionEvent actionEvent) {

        try {
            URL resource = this.getClass().getResource("/view/Categories.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    public void btnDashboardOnAction(javafx.event.ActionEvent actionEvent) {
        try {
            URL resource = this.getClass().getResource("/view/Dashboard.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnOrdersOnAction(javafx.event.ActionEvent event) {
        try {
            URL resource = this.getClass().getResource("/view/Orders.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void btnProductsOnAction(javafx.event.ActionEvent event) {
        try {
            URL resource = this.getClass().getResource("/view/Products.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void btnEmployeesOnAction(ActionEvent actionEvent) {
        try {
            URL resource = this.getClass().getResource("/view/Employees.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {
        try {
            URL resource = this.getClass().getResource("/view/Report.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnSettingsOnAction(ActionEvent event) {
        try {
            URL resource = this.getClass().getResource("/view/Settings.fxml");
            assert resource != null;

            Parent parent = FXMLLoader.load(resource);
            mainRoot.getChildren().clear();
            mainRoot.getChildren().add(parent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
