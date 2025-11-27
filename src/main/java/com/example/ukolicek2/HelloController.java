package com.example.ukolicek2;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class HelloController {
    @FXML
    private TextField textField;
    @FXML
    private ListView<String> listView;

    @FXML
    protected void onHelloButtonClick() {
        Alert ahoj = new Alert(Alert.AlertType.INFORMATION);
        ahoj.setTitle("Čus");
        ahoj.setHeaderText("Ahojda");
        ahoj.setContentText("Co tam píšeš");
        ahoj.showAndWait();
    }

    @FXML
    protected void addItemToListView() {
      String t1 = textField.getText();
      listView.getItems().add(t1);
    }

    @FXML
    protected void input() {
        TextInputDialog dialog = new TextInputDialog("Vychozi text");
        dialog.setTitle("Zadani textu");
        dialog.setHeaderText("Zadejte text");
        dialog.setContentText("Text:");
        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            String text = result.get();
            System.out.println("Zadano: " + text);
        }
    }

}
