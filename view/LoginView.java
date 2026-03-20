package view;

import controller.LoginController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    public static void show(Stage stage) {
        LoginController controller = new LoginController();

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle(Styles.CONTAINER);

        Label title = new Label("Login");
        title.setStyle(Styles.TITLE);

        TextField username = new TextField();
        username.setPromptText("Username");
        username.setStyle(Styles.INPUT);
        username.setMaxWidth(Double.MAX_VALUE);

        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        password.setStyle(Styles.INPUT);
        password.setMaxWidth(Double.MAX_VALUE);

        Label status = new Label();

        Button loginBtn = new Button("Login");
        loginBtn.setStyle(Styles.BUTTON);
        loginBtn.setMaxWidth(Double.MAX_VALUE);

        loginBtn.setOnAction(e -> {
            String result = controller.login(username.getText(), password.getText());

            if (result.startsWith("SUCCESS")) {
                status.setText("Login successful");
                String role = result.split(":")[1];
                if (role.equals("admin")) {
                    AdminDashboardView.show(stage);
                } else {
                    CustomerDashboardView.show(stage);
                }
            } else {
                status.setText(result);
            }
        });

        root.getChildren().addAll(title, username, password, loginBtn, status);

        Scene scene = new Scene(root, 900, 600);
        stage.setScene(scene);
        stage.setTitle("Online Vehicle Rent");
        stage.show();
    }
}
