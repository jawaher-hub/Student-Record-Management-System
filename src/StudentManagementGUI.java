import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
 
public class StudentManagementGUI extends Application {
 
    private StudentRecordManagement recordManagement = new StudentRecordManagement();
    private TableView<Student> table = new TableView<>();
    private ObservableList<Student> studentData = FXCollections.observableArrayList();
    private Label resultLabel = new Label();
 
    private static final String BG_MAIN     = "#F0F4FF";
    private static final String BG_CARD     = "#FFFFFF";
    private static final String BG_HEADER   = "#1A237E";
    private static final String ACCENT      = "#3949AB";
    private static final String ACCENT_SOFT = "#5C6BC0";
    private static final String ACCENT_HOVER= "#283593";
    private static final String TEXT_DARK   = "#1A1A2E";
    private static final String TEXT_MID    = "#4A4A6A";
    private static final String DANGER      = "#C62828";
    private static final String DANGER_HOVER= "#B71C1C";
    private static final String SUCCESS     = "#2E7D32";
    private static final String BORDER      = "#C5CAE9";
 
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("KFUPM — Student Record Management");
 
        LoadDetails loader = new LoadDetails();
        loader.loadCSVToDataStructure(recordManagement);
        studentData.addAll(recordManagement.studentIndexID.values());
 
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_MAIN + ";");
        root.setTop(buildHeader());
        root.setCenter(buildMainContent());
 
        Scene scene = new Scene(root, 880, 580);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
 
    private HBox buildHeader() {
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 32, 18, 32));
        header.setStyle("-fx-background-color: " + BG_HEADER + ";");
 
        VBox titleBox = new VBox(2);
        Text title = new Text("Student Record Management");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 20));
        title.setFill(Color.WHITE);
        Text subtitle = new Text("King Fahd University of Petroleum & Minerals");
        subtitle.setFont(Font.font("Segoe UI", 11));
        subtitle.setFill(Color.web("#9FA8DA"));
        titleBox.getChildren().addAll(title, subtitle);
 
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
 
        Label countBadge = new Label();
        countBadge.textProperty().bind(
            Bindings.createStringBinding(() -> studentData.size() + " students", studentData)
        );
        countBadge.setStyle(
            "-fx-background-color: #3949AB; -fx-text-fill: #C5CAE9;" +
            "-fx-padding: 5 14; -fx-background-radius: 20; -fx-font-size: 11;"
        );
 
        header.getChildren().addAll(titleBox, spacer, countBadge);
        return header;
    }
 
    private SplitPane buildMainContent() {
        SplitPane split = new SplitPane();
        split.setStyle("-fx-background-color: " + BG_MAIN + "; -fx-padding: 0;");
        split.setDividerPositions(0.30);
        split.getItems().addAll(buildSidebar(), buildTablePanel());
        return split;
    }
 
    private VBox buildSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20, 16, 20, 16));
        sidebar.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + "; -fx-border-width: 0 1 0 0;"
        );
 
        sidebar.getChildren().add(sectionLabel("SEARCH"));
        sidebar.getChildren().add(buildSearchPanel());
 
        Separator sep = new Separator();
        sep.setStyle("-fx-background-color: " + BORDER + ";");
        VBox.setMargin(sep, new Insets(6, 0, 6, 0));
        sidebar.getChildren().add(sep);
 
        sidebar.getChildren().add(sectionLabel("ACTIONS"));
        sidebar.getChildren().add(buildActionsPanel());
 
        resultLabel.setWrapText(true);
        resultLabel.setStyle("-fx-text-fill: " + TEXT_MID + "; -fx-font-size: 11;");
        VBox.setMargin(resultLabel, new Insets(6, 0, 0, 0));
        sidebar.getChildren().add(resultLabel);
 
        return sidebar;
    }
 
    private Label sectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle(
            "-fx-text-fill: " + ACCENT_SOFT + "; -fx-font-size: 10;" +
            "-fx-font-weight: bold; -fx-padding: 0 0 2 2;"
        );
        return lbl;
    }
 
    private VBox buildSearchPanel() {
        VBox panel = new VBox(8);
 
        ComboBox<String> searchType = new ComboBox<>();
        searchType.getItems().addAll("By ID", "By First Name", "By Last Name", "By Level");
        searchType.setValue("By ID");
        searchType.setMaxWidth(Double.MAX_VALUE);
        styleCombo(searchType);
 
        TextField searchField = new TextField();
        searchField.setPromptText("Enter search term...");
        styleTextField(searchField);
 
        Button searchBtn = styledButton("Search", ACCENT, ACCENT_HOVER);
        searchBtn.setMaxWidth(Double.MAX_VALUE);
 
        Button resetBtn = outlineButton("Show All");
        resetBtn.setMaxWidth(Double.MAX_VALUE);
 
        searchBtn.setOnAction(e -> handleSearch(searchType.getValue(), searchField.getText().trim()));
        resetBtn.setOnAction(e -> {
            table.setItems(studentData);
            searchField.clear();
            resultLabel.setText("");
        });
 
        panel.getChildren().addAll(searchType, searchField, searchBtn, resetBtn);
        return panel;
    }
 
    private VBox buildActionsPanel() {
        VBox panel = new VBox(8);
 
        Button addBtn    = styledButton("+ Add Student",      SUCCESS,      "#1B5E20");
        Button editBtn   = styledButton("✎  Edit Selected",   ACCENT_SOFT,  ACCENT);
        Button deleteBtn = styledButton("✕  Delete Selected", DANGER,       DANGER_HOVER);
 
        addBtn.setMaxWidth(Double.MAX_VALUE);
        editBtn.setMaxWidth(Double.MAX_VALUE);
        deleteBtn.setMaxWidth(Double.MAX_VALUE);
 
        addBtn.setOnAction(e -> showAddDialog());
        editBtn.setOnAction(e -> {
            Student s = table.getSelectionModel().getSelectedItem();
            if (s != null) showEditDialog(s);
            else showInfo("Select a student from the table first.");
        });
        deleteBtn.setOnAction(e -> {
            Student s = table.getSelectionModel().getSelectedItem();
            if (s != null) handleDelete(s);
            else showInfo("Select a student from the table first.");
        });
 
        panel.getChildren().addAll(addBtn, editBtn, deleteBtn);
        return panel;
    }
 
    private VBox buildTablePanel() {
        table.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-table-cell-border-color: " + BORDER + ";" +
            "-fx-font-size: 13;"
        );
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
 
        table.getColumns().addAll(
            makeColumn("ID",               "id"),
            makeColumn("First Name",       "firstName"),
            makeColumn("Last Name",        "lastName"),
            makeColumn("Date of Birth",    "dateOfBirth"),
            makeColumn("Level",            "universityLevel")
        );
        table.setItems(studentData);
 
        table.setRowFactory(tv -> {
            TableRow<Student> row = new TableRow<>();
            row.selectedProperty().addListener((obs, was, is) ->
                row.setStyle(is ? "-fx-background-color: #E8EAF6;" : "-fx-background-color: " + BG_CARD + ";")
            );
            row.setOnMouseEntered(e -> { if (!row.isSelected()) row.setStyle("-fx-background-color: #F5F6FF;"); });
            row.setOnMouseExited(e  -> { if (!row.isSelected()) row.setStyle("-fx-background-color: " + BG_CARD + ";"); });
            return row;
        });
 
        VBox panel = new VBox(table);
        VBox.setVgrow(table, Priority.ALWAYS);
        panel.setPadding(new Insets(16));
        panel.setStyle("-fx-background-color: " + BG_MAIN + ";");
        VBox.setVgrow(panel, Priority.ALWAYS);
        return panel;
    }
 
    private <T> TableColumn<Student, T> makeColumn(String title, String prop) {
        TableColumn<Student, T> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(prop));
        col.setReorderable(false);
        col.setStyle("-fx-alignment: CENTER-LEFT;");
        return col;
    }
 
    private void handleSearch(String type, String term) {
        if (term.isEmpty()) { table.setItems(studentData); return; }
        switch (type) {
            case "By ID" -> {
                try {
                    Student s = recordManagement.searchById(Integer.parseInt(term));
                    if (s != null) { table.setItems(FXCollections.observableArrayList(s)); resultLabel.setText("1 result found."); }
                    else           { table.setItems(FXCollections.observableArrayList()); resultLabel.setText("No student found."); }
                } catch (NumberFormatException ex) { showInfo("ID must be a number."); }
            }
            case "By First Name" -> showList(recordManagement.searchByFirstName(term));
            case "By Last Name"  -> showList(recordManagement.searchByLastName(term));
            case "By Level"      -> {
                String lvl = term.toUpperCase();
                if (!lvl.matches("FR|SO|JR|SR")) { showInfo("Level must be: FR, SO, JR, or SR."); return; }
                showList(recordManagement.searchByLevel(lvl));
            }
        }
    }
 
    private void showList(java.util.List<Student> list) {
        table.setItems(FXCollections.observableArrayList(list));
        resultLabel.setText(list.isEmpty() ? "No results found." : list.size() + " result(s) found.");
    }
 
    private void handleDelete(Student student) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText("Delete " + student.getFirstName() + " " + student.getLastName() + "?");
        confirm.setContentText("This action cannot be undone.");
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) {
                recordManagement.deleteStudent(student.getId());
                studentData.remove(student);
                table.setItems(studentData);
                resultLabel.setText("Student deleted.");
            }
        });
    }
 
    private void showAddDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Add New Student");
 
        VBox box = new VBox(12);
        box.setPadding(new Insets(24));
        box.setStyle("-fx-background-color: " + BG_CARD + ";");
 
        Label heading = new Label("New Student");
        heading.setFont(Font.font("Georgia", FontWeight.BOLD, 16));
        heading.setStyle("-fx-text-fill: " + TEXT_DARK + ";");
 
        TextField idF    = field("Student ID (5 digits)");
        TextField fnameF = field("First Name");
        TextField lnameF = field("Last Name");
        TextField dobF   = field("Date of Birth (dd/mm/yyyy)");
        ComboBox<String> levelC = new ComboBox<>(FXCollections.observableArrayList("FR", "SO", "JR", "SR"));
        levelC.setPromptText("University Level");
        levelC.setMaxWidth(Double.MAX_VALUE);
        styleCombo(levelC);
 
        Label errLabel = new Label();
        errLabel.setStyle("-fx-text-fill: " + DANGER + "; -fx-font-size: 11;");
        errLabel.setWrapText(true);
 
        Button saveBtn = styledButton("Add Student", SUCCESS, "#1B5E20");
        saveBtn.setMaxWidth(Double.MAX_VALUE);
 
        saveBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(idF.getText().trim());
                if (String.valueOf(id).length() != 5)       { errLabel.setText("ID must be exactly 5 digits."); return; }
                if (recordManagement.searchById(id) != null) { errLabel.setText("A student with this ID already exists."); return; }
                if (fnameF.getText().isBlank() || lnameF.getText().isBlank()) { errLabel.setText("Name fields cannot be empty."); return; }
                if (levelC.getValue() == null)               { errLabel.setText("Please select a level."); return; }
                if (!dobF.getText().matches("\\d{2}/\\d{2}/\\d{4}")) { errLabel.setText("Date must be dd/mm/yyyy."); return; }
 
                Student s = new Student(id,
                    fnameF.getText().trim().toLowerCase(),
                    lnameF.getText().trim().toLowerCase(),
                    dobF.getText().trim(),
                    levelC.getValue());
                recordManagement.addStudent(s);
                studentData.add(s);
                dialog.close();
            } catch (NumberFormatException ex) { errLabel.setText("ID must be a number."); }
        });
 
        box.getChildren().addAll(heading, idF, fnameF, lnameF, dobF, levelC, errLabel, saveBtn);
        dialog.setScene(new Scene(box, 320, 390));
        dialog.showAndWait();
    }
 
    private void showEditDialog(Student student) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Edit Student");
 
        VBox box = new VBox(12);
        box.setPadding(new Insets(24));
        box.setStyle("-fx-background-color: " + BG_CARD + ";");
 
        Label heading = new Label("Edit Student #" + student.getId());
        heading.setFont(Font.font("Georgia", FontWeight.BOLD, 16));
        heading.setStyle("-fx-text-fill: " + TEXT_DARK + ";");
 
        TextField fnameF = field("First Name");  fnameF.setText(student.getFirstName());
        TextField lnameF = field("Last Name");   lnameF.setText(student.getLastName());
        TextField dobF   = field("dd/mm/yyyy");  dobF.setText(student.getDateOfBirth());
        ComboBox<String> levelC = new ComboBox<>(FXCollections.observableArrayList("FR", "SO", "JR", "SR"));
        levelC.setValue(student.getUniversityLevel());
        levelC.setMaxWidth(Double.MAX_VALUE);
        styleCombo(levelC);
 
        Label errLabel = new Label();
        errLabel.setStyle("-fx-text-fill: " + DANGER + "; -fx-font-size: 11;");
        errLabel.setWrapText(true);
 
        Button saveBtn = styledButton("Save Changes", ACCENT, ACCENT_HOVER);
        saveBtn.setMaxWidth(Double.MAX_VALUE);
 
        saveBtn.setOnAction(e -> {
            if (fnameF.getText().isBlank() || lnameF.getText().isBlank()) { errLabel.setText("Name fields cannot be empty."); return; }
            if (!dobF.getText().matches("\\d{2}/\\d{2}/\\d{4}"))          { errLabel.setText("Date must be dd/mm/yyyy."); return; }
 
            student.setFirstName(fnameF.getText().trim());
            student.setLastName(lnameF.getText().trim());
            student.setDateOfBirth(dobF.getText().trim());
            student.setUniversityLevel(levelC.getValue());
            recordManagement.updateIndexes(student);
            table.refresh();
            resultLabel.setText("Student updated.");
            dialog.close();
        });
 
        box.getChildren().addAll(heading, fnameF, lnameF, dobF, levelC, errLabel, saveBtn);
        dialog.setScene(new Scene(box, 320, 330));
        dialog.showAndWait();
    }
 
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
 
    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        styleTextField(tf);
        return tf;
    }
 
    private void styleTextField(TextField tf) {
        String base = "-fx-background-color: #F5F6FF; -fx-border-color: " + BORDER + "; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 7 12; -fx-font-size: 12; -fx-text-fill: " + TEXT_DARK + ";";
        String focus= "-fx-background-color: #F5F6FF; -fx-border-color: " + ACCENT_SOFT + "; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 7 12; -fx-font-size: 12; -fx-text-fill: " + TEXT_DARK + ";";
        tf.setStyle(base);
        tf.focusedProperty().addListener((obs, o, focused) -> tf.setStyle(focused ? focus : base));
    }
 
    private void styleCombo(ComboBox<?> cb) {
        cb.setStyle(
            "-fx-background-color: #F5F6FF; -fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 5; -fx-background-radius: 5; -fx-font-size: 12;"
        );
    }
 
    private Button styledButton(String label, String bg, String hover) {
        Button btn = new Button(label);
        String base = "-fx-background-color: " + bg + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-padding: 8 16; -fx-cursor: hand; -fx-font-size: 12;";
        String hov  = "-fx-background-color: " + hover + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-padding: 8 16; -fx-cursor: hand; -fx-font-size: 12;";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hov));
        btn.setOnMouseExited(e  -> btn.setStyle(base));
        return btn;
    }
 
    private Button outlineButton(String label) {
        Button btn = new Button(label);
        String base = "-fx-background-color: transparent; -fx-border-color: " + BORDER + "; -fx-text-fill: " + TEXT_MID + "; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 7 16; -fx-cursor: hand; -fx-font-size: 12;";
        String hov  = "-fx-background-color: #EEF0FF; -fx-border-color: " + ACCENT_SOFT + "; -fx-text-fill: " + ACCENT + "; -fx-border-radius: 5; -fx-background-radius: 5; -fx-padding: 7 16; -fx-cursor: hand; -fx-font-size: 12;";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hov));
        btn.setOnMouseExited(e  -> btn.setStyle(base));
        return btn;
    }
 
    public static void main(String[] args) {
        launch(args);
    }
}