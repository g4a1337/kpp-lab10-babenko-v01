package kpp.student;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import kpp.student.controller.MainController;
import kpp.student.dao.InMemoryStudentDAO;
import kpp.student.service.StudentService;

public final class Main extends Application {
    /** Genuine application scene; callers must initialize the JavaFX toolkit first. */
    public static Scene createScene() {
        return new Scene(new MainController(new StudentService(new InMemoryStudentDAO())).createView(), 1040, 680);
    }
    @Override public void start(Stage stage) {
        stage.setTitle("КПП — ЛР10, варіант 1: облік студентів");
        stage.setScene(createScene()); stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
