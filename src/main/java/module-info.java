module org.ciulbg.colorchooser {
	requires javafx.controls;
	requires javafx.fxml;


	opens org.ciulbg.colorchooser to javafx.fxml;
	exports org.ciulbg.colorchooser;
}