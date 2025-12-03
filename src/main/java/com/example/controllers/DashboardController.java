package com.example.controllers;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.example.App;
import com.example.DAO.StudentDAO;
import com.example.models.Student;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.util.converter.DoubleStringConverter;
import javafx.util.converter.IntegerStringConverter;

public class DashboardController {

    private static final int ROWS_PER_PAGE = 10;
    private int currentPage = 0;
    private ObservableList<Student> allStudents = FXCollections.observableArrayList();

    // --- FXML UI Components ---
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, Integer> idColumn;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> firstnameColumn;
    @FXML private TableColumn<Student, Integer> ageColumn;
    @FXML private TableColumn<Student, String> gradeColumn;
    @FXML private TableColumn<Student, Double> averageColumn;
    @FXML private TableColumn<Student, String> controlsColumn;

    @FXML private TextField nameField;
    @FXML private TextField firstnameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> gradeField;
    @FXML private Button exportButton;


    @FXML private TextField searchField;

    // --- Initialization ---
    @FXML
    public void initialize() {

        setupTableColumns();
        loadStudents();
        setupControlsColumn();

        // Debug : compter les colonnes
        System.out.println("Nombre de colonnes : " + studentTable.getColumns().size());
        for (int i = 0; i < studentTable.getColumns().size(); i++) {
            System.out.println("Colonne " + i + " : " + studentTable.getColumns().get(i).getText());
        }
    }

    // --- Setup methods ---
    private void setupTableColumns() {
        
        studentTable.setEditable(true);
        
        studentTable.setRowFactory(tv -> {
            javafx.scene.control.TableRow<Student> row = new javafx.scene.control.TableRow<>();
            return row;
        });

        studentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Configure cell value factories
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        firstnameColumn.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        gradeColumn.setCellValueFactory(new PropertyValueFactory<>("grade"));
        averageColumn.setCellValueFactory(new PropertyValueFactory<>("average"));

        // Activer les cellules éditables
        nameColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        nameColumn.setOnEditCommit(event -> {
            Student s = event.getRowValue();
            s.setName(event.getNewValue());
            s.modified = true;
            studentTable.refresh();
        });

        firstnameColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        firstnameColumn.setOnEditCommit(event -> {
            Student s = event.getRowValue();
            s.setFirstname(event.getNewValue());
            s.modified = true;
            studentTable.refresh();
        });

        ageColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        ageColumn.setOnEditCommit(event -> {
            Student s = event.getRowValue();
            s.setAge(event.getNewValue());
            s.modified = true;
            studentTable.refresh();
        });

        gradeColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        gradeColumn.setOnEditCommit(event -> {
            Student s = event.getRowValue();
            s.setGrade(event.getNewValue());
            s.modified = true;
            studentTable.refresh();
        });
        
        averageColumn.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        averageColumn.setOnEditCommit(event -> {
            Student s = event.getRowValue();
            s.setAverage(event.getNewValue());
            s.modified = true;
            studentTable.refresh();
        });
    }

    private void loadStudents() {
        StudentDAO dao = new StudentDAO();
        Student[] studentArray = dao.getAllStudents();
        allStudents = FXCollections.observableArrayList(studentArray);
        updateTablePage(); // affiche la première page
    }

    private void updateTablePage() {
        System.out.println("Updating table page...");
        int fromIndex = currentPage * ROWS_PER_PAGE;
        int toIndex = Math.min(fromIndex + ROWS_PER_PAGE, allStudents.size());
        ObservableList<Student> page = FXCollections.observableArrayList(allStudents.subList(fromIndex, toIndex));
        System.out.println("Students to display: " + page.size());

        studentTable.setItems(page);
    }

    private void setupControlsColumn() {

        searchField.textProperty().addListener((obs, oldText, newText) -> {
            currentPage = 0; // reset page à 0 à chaque nouvelle recherche
            filterAndUpdateTable(newText);
        });
        gradeField.getItems().addAll("B1", "B2", "B3", "M1", "M2");
        
        controlsColumn.setCellFactory(col -> new TableCell<Student, String>() {

            private final Button saveButton = new Button("Save");
            private final Button deleteButton = new Button("Delete");
            private final HBox buttonBox = new HBox(8, saveButton, deleteButton);

            {
                deleteButton.setCursor(Cursor.HAND);
                saveButton.setCursor(Cursor.HAND);

                buttonBox.setAlignment(Pos.CENTER);
                buttonBox.setMaxWidth(Double.MAX_VALUE);
                buttonBox.setPadding(new javafx.geometry.Insets(5, 10, 5, 10));
                
                this.setAlignment(Pos.CENTER);
                
                saveButton.setStyle("-fx-font-size: 11px; -fx-padding: 4 10 4 10; -fx-background-radius: 3; -fx-border-radius: 3;");
                deleteButton.setStyle("-fx-font-size: 11px; -fx-padding: 4 10 4 10; -fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 3; -fx-border-radius: 3;");
                
                saveButton.setMinWidth(55);
                saveButton.setMaxWidth(55);
                deleteButton.setMinWidth(55);
                deleteButton.setMaxWidth(55);

                saveButton.setOnAction(e -> {
                    Student student = getTableView().getItems().get(getIndex());
                    StudentDAO dao = new StudentDAO();
                    boolean success = dao.updateStudent(student);
                    if (success) {
                        student.modified = false;
                        studentTable.refresh();
                        showAlert(AlertType.CONFIRMATION, "Succès", "Modification réussie !");
                    } else {
                        showAlert(AlertType.ERROR, "Erreur", "Erreur lors de la modification.");
                    }
                });

                deleteButton.setOnAction(e -> {
                    Student student = getTableView().getItems().get(getIndex());
                    StudentDAO dao = new StudentDAO();
                    boolean deleted = dao.removeStudent(student.getId());
                    if (deleted) {
                        showAlert(AlertType.CONFIRMATION, "Succès", "Suppression réussie !");
                        allStudents.remove(student);
                        updateTablePage();
                    } else {
                        showAlert(AlertType.ERROR, "Erreur", "Erreur lors de la suppression.");
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Student student = getTableView().getItems().get(getIndex());
                    boolean isModified = student.modified;
                    
                    buttonBox.getChildren().clear();
                    
                    if (isModified) {
                        buttonBox.getChildren().addAll(saveButton, deleteButton);
                        saveButton.setStyle("-fx-font-size: 11px; -fx-padding: 4 10 4 10; -fx-background-color: #28a745; -fx-text-fill: white; -fx-background-radius: 3; -fx-border-radius: 3;");
                    } else {
                        buttonBox.getChildren().add(deleteButton);
                    }
                    
                    setGraphic(buttonBox);
                }
            }
        });
    }

    // --- UI helpers ---
    private void showAlert(AlertType type, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle("Information");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearFields() {
        nameField.clear();
        firstnameField.clear();
        ageField.clear();
        gradeField.getSelectionModel().clearSelection();
    }

    // --- Event handlers ---

    @FXML
    public void saveNewStudent() {
        String name = nameField.getText().trim();
        String firstname = firstnameField.getText().trim();
        String ageText = ageField.getText().trim();
        String grade = gradeField.getValue();
        if (grade == null || grade.trim().isEmpty()) {
            showAlert(AlertType.WARNING, "Champs manquants", "Veuillez sélectionner un grade.");
            return;
        }
        grade = grade.trim();

        if (name.isEmpty() || firstname.isEmpty() || ageText.isEmpty() || grade.isEmpty()) {
            showAlert(AlertType.WARNING, "Champs manquants", "Veuillez remplir tous les champs.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0) {
                showAlert(AlertType.WARNING, "Âge invalide", "L'âge doit être un nombre positif.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert(AlertType.WARNING, "Âge invalide", "Veuillez saisir un âge numérique valide.");
            return;
        }

        StudentDAO dao = new StudentDAO();
        boolean success = dao.insertStudent(name, firstname, grade, age);

        if (success) {
            showAlert(AlertType.INFORMATION, "Succès", name + " a été ajouté à la base de données.");
            loadStudents();
            clearFields();
        } else {
            showAlert(AlertType.ERROR, "Erreur", "Une erreur est survenue lors de la création de l'étudiant.");
        }
    }

    @FXML
    public void previousPage() {
        if (currentPage > 0) {
            currentPage--;
            updateTablePage();
        }
    }

    @FXML
    public void nextPage() {
        int maxPage = (int) Math.ceil((double) allStudents.size() / ROWS_PER_PAGE) - 1;
        if (currentPage < maxPage) {
            currentPage++;
            updateTablePage();
        }
    }

    // --- Ajout de la méthode clearSearch demandée ---
    @FXML
    public void clearSearch() {
        if (searchField != null) {
            searchField.clear();
            // Si vous avez un filtre sur la table, appliquez-le ici aussi
            // Par exemple, reloadStudents() ou reset du filtre
        }
    }

    private void filterAndUpdateTable(String filterText) {

        if (filterText == null || filterText.isEmpty()) {
            updateTablePage();
        } else {
            String lowerFilter = filterText.toLowerCase();
            ObservableList<Student> filtered = FXCollections.observableArrayList();
            for (Student s : allStudents) {
                // On convertit tout en chaîne et on compare en minuscule
                String idStr = String.valueOf(s.getId());
                String ageStr = String.valueOf(s.getAge());
                String averageStr = String.valueOf(s.getAverage());
                String gradeStr = s.getGrade() != null ? s.getGrade() : "";

                if (idStr.contains(lowerFilter)
                    || s.getName().toLowerCase().contains(lowerFilter)
                    || s.getFirstname().toLowerCase().contains(lowerFilter)
                    || ageStr.contains(lowerFilter)
                    || gradeStr.toLowerCase().contains(lowerFilter)
                    || averageStr.contains(lowerFilter)) {
                    filtered.add(s);
                }
            }
            // Affiche la liste filtrée sans pagination (possible à adapter)
            studentTable.setItems(filtered);
        }
    }

    public void goToStatistics() throws IOException {
        App.setContentView("statisticsView");
    }

    @FXML
    private void handleExport() {

        StudentDAO dao = new StudentDAO();
        Student[] studentsArray = dao.getAllStudents();
        List<Student> students = Arrays.asList(studentsArray);
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exporter les élèves");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));

        File file = fileChooser.showSaveDialog(exportButton.getScene().getWindow());

        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("ID,Nom,Prénom,Email\n");
                for (Student s : students) {
                    writer.write(String.format("%d,%s,%s,%s\n",
                        s.getId(), s.getName(), s.getFirstname(), s.getGrade(), s.getAverage()));
                }
                // showAlert("Succès", "Exportation réussie !", Alert.AlertType.INFORMATION);
            } catch (IOException e) {
                e.printStackTrace();
                // showAlert("Erreur", "Impossible d'exporter les données.", Alert.AlertType.ERROR);
            }
        }
    }


}
