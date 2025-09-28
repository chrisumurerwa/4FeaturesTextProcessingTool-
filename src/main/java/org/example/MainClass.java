package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.*;
import java.util.regex.*;

public class MainClass extends Application {

    private final List<String> textList = new ArrayList<String>();
    private final Set<String> uniqueTexts = new HashSet<String>();

    @Override
    public void start(Stage stage) {
        TabPane tabPane = new TabPane();

        // Regex Tab
        Tab regexTab = new Tab("Regex Module", createRegexPane());

        // Data Management Tab
        Tab dataTab = new Tab("Data Management", createDataPane());

        tabPane.getTabs().addAll(regexTab, dataTab);

        Scene scene = new Scene(tabPane, 800, 600);
        stage.setTitle("Text Processing Tool");
        stage.setScene(scene);
        stage.show();
    }

    private Pane createRegexPane() {
        TextField textInput = new TextField();
        textInput.setPromptText("Enter text here");

        TextField regexInput = new TextField();
        regexInput.setPromptText("Enter regex pattern");

        TextField replacementInput = new TextField();
        replacementInput.setPromptText("Replacement text");

        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);

        Button searchBtn = getButton(regexInput, textInput, outputArea);

        Button replaceBtn = new Button("Replace");
        replaceBtn.setOnAction(e -> {
            try {
                String result = textInput.getText().replaceAll(regexInput.getText(), replacementInput.getText());
                outputArea.setText(result);
            } catch (Exception ex) {
                outputArea.setText("Error replacing text!");
            }
        });

        VBox layout = new VBox(10, new Label("Regex Operations"),
                textInput, regexInput, replacementInput,
                new HBox(10, searchBtn, replaceBtn), outputArea);
        layout.setPadding(new Insets(10));
        return layout;
    }

    private static Button getButton(TextField regexInput, TextField textInput, TextArea outputArea) {
        Button searchBtn = new Button("Search");
        searchBtn.setOnAction(e -> {
            try {
                Pattern pattern = Pattern.compile(regexInput.getText());
                Matcher matcher = pattern.matcher(textInput.getText());
                StringBuilder matches = new StringBuilder();
                while (matcher.find()) {
                    matches.append("Match: ").append(matcher.group()).append("\n");
                }
                outputArea.setText(matches.toString());
            } catch (Exception ex) {
                outputArea.setText("Invalid regex pattern!");
            }
        });
        return searchBtn;
    }

    private Pane createDataPane() {
        TextField entryInput = new TextField();
        entryInput.setPromptText("Enter text to add");

        ListView<String> listView = new ListView<>();

        Button addBtn = new Button("Add");
        addBtn.setOnAction(e -> {
            String entry = entryInput.getText();
            if (!entry.isEmpty()) {
                textList.add(entry);
                uniqueTexts.add(entry);
                listView.getItems().add(entry);
                entryInput.clear();
            }
        });

        VBox layout = getVBox(listView, entryInput, addBtn);
        return layout;
    }

    private VBox getVBox(ListView<String> listView, TextField entryInput, Button addBtn) {
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> {
            String selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                textList.remove(selected);
                uniqueTexts.remove(selected);
                listView.getItems().remove(selected);
            }
        });

        VBox layout = new VBox(10, new Label("Data Management"),
                entryInput, new HBox(10, addBtn, deleteBtn), listView);
        layout.setPadding(new Insets(10));
        return layout;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
