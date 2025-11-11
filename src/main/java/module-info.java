module cz.foltyssps.jednoduchaaplikace {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.foltyssps.jednoduchaaplikace to javafx.fxml;
    exports cz.foltyssps.jednoduchaaplikace;
}