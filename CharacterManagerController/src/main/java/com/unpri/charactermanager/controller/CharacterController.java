package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label avgLevelLabel;

    private CharacterManager characterManager;

    // Menyiapkan komponen saat tampilan dibuka
    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(
                1, 99, 1
            )
        );

        messageLabel.setText("Pesan akan muncul di sini");
    }

    // Menghubungkan Controller dengan Model
    public void setManager(CharacterManager manager) {
        this.characterManager = manager;
        refreshList();
    }

    // Memvalidasi nama karakter
    public boolean validateName() {
        String name = nameField.getText();

        if (name == null || name.trim().isEmpty()) {
            showMessage("Nama karakter wajib diisi!");
            return false;
        }

        if (characterManager.isNameTaken(name.trim())) {
            showMessage("Nama karakter sudah digunakan!");
            return false;
        }

        return true;
    }

    // Menyimpan karakter baru
    @FXML
    public void handleSave() {
        if (characterManager == null) {
            showMessage("Model belum terhubung!");
            return;
        }

        if (!validateName()) {
            return;
        }

        CharacterType type = typeCombo.getValue();

        if (type == null) {
            showMessage("Silakan pilih role karakter!");
            return;
        }

        try {
            int level = levelSpinner.getValue();

            Character character = new Character(
                nameField.getText().trim(),
                type,
                level
            );

            boolean added = characterManager.addCharacter(character);

            if (added) {
                refreshList();
                handleReset();
                showMessage("Karakter berhasil ditambahkan!");
            } else {
                showMessage("Karakter gagal ditambahkan!");
            }

        } catch (IllegalArgumentException e) {
            showMessage(e.getMessage());
        }
    }

    // Mengosongkan form
    @FXML
    public void handleReset() {
        nameField.clear();
        typeCombo.setValue(null);

        if (levelSpinner.getValueFactory() != null) {
            levelSpinner.getValueFactory().setValue(1);
        }

        messageLabel.setText("Form berhasil direset.");
    }

    // Menampilkan pesan
    private void showMessage(String message) {
        messageLabel.setText(message);
        statusLabel.setText(message);
    }

    // Memperbarui daftar karakter
    @FXML
    public void refreshList() {
        if (characterManager == null) {
            return;
        }

        cardsBox.getChildren().clear();
        cardsBox.setSpacing(12);

        for (Character character : characterManager.getAllCharacters()) {

            Label card = new Label(
                "Nama: " + character.getName()
                + "\nTipe: " + character.getType()
                + "\nLevel: " + character.getLevel()
                + "\nHP: " + character.getHitPoints()
                + "\nAttack: " + character.getAttackPower()
            );

            card.setMaxWidth(Double.MAX_VALUE);
            card.setWrapText(true);

            card.setStyle(
                "-fx-background-color: #FFFFFF;"
                + "-fx-text-fill: #172554;"
                + "-fx-padding: 18;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #CBD5E1;"
                + "-fx-border-radius: 12;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
            );

            cardsBox.getChildren().add(card);
        }

        // Pesan jika belum ada karakter
        if (characterManager.getAllCharacters().isEmpty()) {

            Label emptyLabel = new Label(
                "Belum ada karakter. Silakan tambahkan karakter baru."
            );

            emptyLabel.setStyle(
                "-fx-text-fill: #64748B;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 15;"
            );

            cardsBox.getChildren().add(emptyLabel);
        }

        // Memperbarui jumlah karakter
        countLabel.setText(
            "Total Karakter: "
            + characterManager.getTotalCharacters()
        );

        // Memperbarui rata-rata level
        avgLevelLabel.setText(
            String.format(
                "Rata-rata Level: %.2f",
                characterManager.getAverageLevel()
            )
        );
    }
}
