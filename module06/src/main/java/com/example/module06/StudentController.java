package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIdColumn;

    @FXML
    private TableColumn<Student, String> studentNameColumn;

    @FXML
    public void initialize() {
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        studentNameColumn.setCellValueFactory((new PropertyValueFactory<>("name")));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student("2510817110011", "Favian", 1),
                new Student("2510817110012", "Ijai", 2),
                new Student("2510817110013", "Zainil", 3),
                new Student("2510817110014", "Raffa", 4),
                new Student("2510817110015", "Daffa", 5),
                new Student("2510817110016", "Ilmi", 6),
                new Student("2510817110017", "Hamdani", 7),
                new Student("2510817110018", "Nashry", 8),
                new Student("2510817110019", "Rajak", 9),
                new Student("2510817110020", "Denny", 10)
        );

        studentTable.setItems(studentList);
    }
}
