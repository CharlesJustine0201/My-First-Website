package resto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

public class FXMLDocumentController {

    // PANES
    @FXML private AnchorPane leftPane;
    @FXML private AnchorPane si_leftForm;
    @FXML private AnchorPane si_loginForm;

    // BUTTONS
    @FXML private Button si_leftCreate;
    @FXML private Button si_sideAlready;

    // REGISTER FIELDS
    @FXML private TextField si_leftUser;
    @FXML private PasswordField si_leftPass;
    @FXML private ComboBox<String> si_leftQues;
    @FXML private TextField si_leftAns;

    // LOGIN FIELDS
    @FXML private TextField si_username;
    @FXML private PasswordField si_paswword;

    // Database placeholders
    private java.sql.Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;

    // Security questions
    private final String[] questionList = {
        "What is your favorite food?",
        "What is your favorite color?",
        "What is your favorite pet?"
    };

    // Track current visible form
    private boolean isLoginShowing = false;

    @FXML
    public void initialize() {
        // Both forms stay visible; panel slides over them
        si_leftForm.setVisible(true);
        si_loginForm.setVisible(true);

        // Initial button visibility
        si_leftCreate.setVisible(true);
        si_sideAlready.setVisible(false);

        // Fill ComboBox with questions
        reqLquestionList();

        // Button actions
        si_leftCreate.setOnAction(e -> slideToLogin());
        si_sideAlready.setOnAction(e -> slideToRegister());
    }

    // Populate ComboBox
    private void reqLquestionList() {
        ObservableList<String> listData = FXCollections.observableArrayList(questionList);
        si_leftQues.setItems(listData);
    }

    // Clear all input fields
    private void clearAllFields() {
        // LOGIN fields
        si_username.clear();
        si_paswword.clear();

        // REGISTER fields
        si_leftUser.clear();
        si_leftPass.clear();
        si_leftAns.clear();
        si_leftQues.getSelectionModel().clearSelection();
    }

    // Slide to login form
    private void slideToLogin() {
        if (isLoginShowing) return;

        // Clear all fields immediately
        clearAllFields();

        // Swap buttons instantly
        si_leftCreate.setVisible(false);
        si_sideAlready.setVisible(true);

        // Smooth slide animation
        TranslateTransition slide = new TranslateTransition(Duration.millis(500), leftPane);
        slide.setToX(300);
        slide.play();

        isLoginShowing = true;
    }

    // Slide to register form
    private void slideToRegister() {
        if (!isLoginShowing) return;

        // Clear all fields immediately
        clearAllFields();

        // Swap buttons instantly
        si_sideAlready.setVisible(false);
        si_leftCreate.setVisible(true);

        // Smooth slide animation
        TranslateTransition slide = new TranslateTransition(Duration.millis(500), leftPane);
        slide.setToX(0);
        slide.play();

        isLoginShowing = false;
    }
}
