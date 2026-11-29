package kpp.student.controller;

import java.util.Objects;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import kpp.student.model.Student;
import kpp.student.service.StudentService;

public final class MainController {
    private final StudentService service;
    private final ObservableList<Student> displayed = FXCollections.observableArrayList();
    private final TableView<Student> table = new TableView<>(displayed);
    private final TextField name = new TextField(), age = new TextField(), group = new TextField();
    private final Label status = new Label("Готово");

    public MainController(StudentService service) { this.service = Objects.requireNonNull(service); }
    public Parent createView() {
        table.setId("studentTable"); name.setId("nameField"); age.setId("ageField");
        group.setId("groupField"); status.setId("statusLabel");
        TableColumn<Student, Number> idCol = new TableColumn<>("ID"), ageCol = new TableColumn<>("Вік");
        TableColumn<Student, String> nameCol = new TableColumn<>("Ім'я"), groupCol = new TableColumn<>("Група");
        idCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()));
        ageCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getAge()));
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        groupCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGroup()));
        idCol.setPrefWidth(70); nameCol.setPrefWidth(350); ageCol.setPrefWidth(100); groupCol.setPrefWidth(200);
        table.getColumns().setAll(java.util.List.of(idCol, nameCol, ageCol, groupCol));
        table.setPlaceholder(new Label("Студентів поки немає"));
        table.getSelectionModel().selectedItemProperty().addListener((observable, old, selected) -> {
            if (selected != null) {
                name.setText(selected.getName()); age.setText(Integer.toString(selected.getAge()));
                group.setText(selected.getGroup());
            }
        });
        name.setPromptText("Ім'я студента"); age.setPromptText("Вік (> 0)"); group.setPromptText("Група");
        Button add = button("Додати", "addButton", this::addStudent);
        Button update = button("Редагувати", "updateButton", this::updateStudent);
        Button delete = button("Видалити", "deleteButton", this::deleteStudent);
        Button clear = button("Очистити форму", "clearButton", this::clear);
        Button refresh = button("Оновити", "refreshButton", this::refresh);
        VBox root = new VBox(12, new Label("Облік студентів — варіант 1, JavaFX / in-memory DAO"),
                table, new HBox(10, name, age, group), new HBox(10, add, update, delete, clear, refresh), status);
        root.setPadding(new Insets(16)); VBox.setVgrow(table, Priority.ALWAYS);
        root.setStyle("-fx-font-size: 15px;");
        refresh();
        return root;
    }
    private static Button button(String text, String id, Runnable action) {
        Button button = new Button(text); button.setId(id); button.setOnAction(event -> action.run()); return button;
    }
    private void addStudent() { attempt(() -> {
        service.addStudent(name.getText(), readAge(), group.getText()); refresh(); clear();
    }); }
    private void updateStudent() { attempt(() -> {
        Student selected = selected();
        service.updateStudent(selected.getId(), name.getText(), readAge(), group.getText()); refresh(); clear();
    }); }
    private void deleteStudent() { attempt(() -> { service.deleteStudent(selected().getId()); refresh(); clear(); }); }
    private Student selected() {
        Student student = table.getSelectionModel().getSelectedItem();
        if (student == null) throw new IllegalArgumentException("Оберіть студента в таблиці");
        return student;
    }
    private int readAge() {
        try { return Integer.parseInt(age.getText().strip()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Вік має бути цілим числом"); }
    }
    private void refresh() {
        displayed.setAll(service.getAllStudents()); status.setText("Показано студентів: " + displayed.size());
    }
    private void clear() { name.clear(); age.clear(); group.clear(); table.getSelectionModel().clearSelection(); }
    private void attempt(Runnable action) {
        try { action.run(); } catch (RuntimeException ex) { status.setText("Помилка: " + ex.getMessage()); }
    }
}
