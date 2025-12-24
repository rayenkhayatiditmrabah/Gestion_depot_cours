package Controllers.Acceuil.Enseignant;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MessagerieController {

    @FXML
    private ListView<String> messagesList;

    @FXML
    private TextField messageField;

    private ObservableList<String> messages;

    @FXML
    public void initialize() {
        messages = FXCollections.observableArrayList(
                "Bienvenue dans la messagerie"
        );
        messagesList.setItems(messages);
    }

    @FXML
    private void sendMessage() {
        String msg = messageField.getText();
        if (msg != null && !msg.isEmpty()) {
            messages.add("👨‍🏫 : " + msg);
            messageField.clear();
        }
    }
}
