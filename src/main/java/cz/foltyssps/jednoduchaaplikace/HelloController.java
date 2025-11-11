package cz.foltyssps.jednoduchaaplikace;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class HelloController {

    @FXML
    private Button buttonVyhodnot;

    @FXML
    private Button buttonVytvor;

    @FXML
    private Label lblVyhodnoceni;

    @FXML
    private Label lblVytvorenecislo;

    @FXML
    private TextField txtbinarni;

    @FXML
    private TextField txtsesnactkova;

    @FXML
    void OnButtonVyhodnot(ActionEvent event) {
int pocetspravnych = 0;
int zadani;
        int cislo1;
        int cislo2;
        Integer.toBinaryString(int cislo);
        String cisloBin="0101";
        int hodnotaDecimalni = Integer.parseInt(cisloBin,2);

        String cisloHex = "1f";
         hodnotaDecimalni = Integer.parseInt(cisloHex, 16);
    }

    @FXML
    void OnButtonVytvor(ActionEvent event) {
        Random rnd = new Random();
        int nahodne = rnd.nextInt(250);
        lblVytvorenecislo.setText(String.valueOf(nahodne));
    }
    }