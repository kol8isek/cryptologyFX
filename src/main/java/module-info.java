module cz.cernysps.cryptologyfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.cernysps.cryptologyfx to javafx.fxml;
    exports cz.cernysps.cryptologyfx;
}