package view;

import controller.CustomerController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CustomerDashboardView {

    public static void show(Stage stage) {
        CustomerController controller = new CustomerController();

        BorderPane root = new BorderPane();

        VBox sidebar = new VBox(10);
        sidebar.setStyle(Styles.SIDEBAR);

        Label title = new Label("Menu");
        title.setStyle(Styles.SIDEBAR_TITLE);

        Button vehicles = new Button("Vehicles");
        Button bookings = new Button("Bookings");
        Button history = new Button("History");
        Button logout = new Button("Logout");

        vehicles.setStyle(Styles.SIDEBAR_BTN);
        bookings.setStyle(Styles.SIDEBAR_BTN);
        history.setStyle(Styles.SIDEBAR_BTN);
        logout.setStyle(Styles.SIDEBAR_BTN);

        sidebar.getChildren().addAll(title, vehicles, bookings, history, logout);

        VBox center = new VBox(20);
        center.setAlignment(Pos.CENTER);

        Label welcome = new Label(controller.getWelcome());
        welcome.setStyle(Styles.TITLE);

        center.getChildren().add(welcome);

        logout.setOnAction(e -> {
            controller.logout();
            LoginView.show(stage);
        });

        root.setLeft(sidebar);
        root.setCenter(center);

        stage.setScene(new Scene(root, 1000, 600));
    }
}
