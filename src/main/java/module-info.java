module com.ru.vsu.cs.cg26.hudyakov_v_a.bezierfxapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ru.vsu.cs.cg26.hudyakov_v_a.bezierfxapp to javafx.fxml;
    exports com.ru.vsu.cs.cg26.hudyakov_v_a.bezierfxapp;
}
