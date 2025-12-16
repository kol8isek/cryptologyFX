package cz.cernysps.cryptologyfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HelloController {

    @FXML
    private TextField DataInput1;

    @FXML
    private TextField DataInput2;

    @FXML
    private TextField DataInput3;

    @FXML
    private Label HashLabel1;

    @FXML
    private Label HashLabel2;

    @FXML
    private Label HashLabel3;

    @FXML
    private TextField SaltInput1;

    @FXML
    private TextField SaltInput2;

    @FXML
    private TextField SaltInput3;

    // Metoda pro generování SHA-256 hash
    private String generateSHA256(String data, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String input = data + salt;
            byte[] hashBytes = digest.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Metody pro generování a zobrazení hash pro každou kombinaci data a salt
    @FXML
    private void generateHash1() {
        String data = DataInput1.getText();
        String salt = SaltInput1.getText();
        String hash = generateSHA256(data, salt);
        HashLabel1.setText(hash != null ? hash : "Chyba při generování hashe");
    }

    @FXML
    private void generateHash2() {
        String data = DataInput2.getText();
        String salt = SaltInput2.getText();
        String hash = generateSHA256(data, salt);
        HashLabel2.setText(hash != null ? hash : "Chyba při generování hashe");
    }

    @FXML
    private void generateHash3() {
        String data = DataInput3.getText();
        String salt = SaltInput3.getText();
        String hash = generateSHA256(data, salt);
        HashLabel3.setText(hash != null ? hash : "Chyba při generování hashe");
    }
}
