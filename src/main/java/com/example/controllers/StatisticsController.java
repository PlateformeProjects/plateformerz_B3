package com.example.controllers;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.App;
import com.example.DAO.StudentDAO;
import com.example.models.Student;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;

public class StatisticsController extends App {

    @FXML
    private BarChart<String, Number> barChart;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    @FXML
    private Button switchButton;

    private boolean showingGrades = true;
    private List<Student> students;

    @FXML
    public void initialize() {
        StudentDAO dao = new StudentDAO();
        Student[] studentsArray = dao.getAllStudents(); 
        students = Arrays.asList(studentsArray); // stocke en liste

        showGradeChart(); // affiche les moyennes au lancement
    }

    @FXML
    public void switchChart() {
        if (showingGrades) {
            showAgeChart();
            switchButton.setText("Voir la moyenne des étudiants");
        } else {
            showGradeChart();
            switchButton.setText("Voir répartition par tranche d’âge");
        }
        showingGrades = !showingGrades;
    }

    private void showGradeChart() {
        barChart.setTitle("Moyenne des étudiants");
        xAxis.setLabel("Nom");
        yAxis.setLabel("Moyenne");
        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (Student student : students) {
            series.getData().add(new XYChart.Data<>(student.getName(), student.getAverage()));
			System.out.println(student.getName());
        }

        barChart.getData().add(series);
    }

    private void showAgeChart() {
		barChart.setTitle("Répartition par tranche d’âge");
		xAxis.setLabel("Tranche d’âge");
		yAxis.setLabel("Nombre d’étudiants");

		barChart.getData().clear();

		Map<String, Long> ageStats = students.stream()
			.collect(Collectors.groupingBy(s -> {
				int age = s.getAge();
				if (age >= 15 && age <= 17) return "15-17";
				else if (age >= 18 && age <= 20) return "18-20";
				else if (age >= 21 && age <= 25) return "21-25";
				else if (age >= 26 && age <= 35) return "26-35";
				else if (age >= 36) return "36+";
				else return "Autre";
			}, Collectors.counting()));

		// Ordre fixe des tranches d'âge
		List<String> ageOrder = Arrays.asList("15-17", "18-20", "21-25", "26-35", "36+");

		XYChart.Series<String, Number> series = new XYChart.Series<>();

		for (String range : ageOrder) {
			Long count = ageStats.getOrDefault(range, 0L);
			series.getData().add(new XYChart.Data<>(range, count));
		}

		barChart.getData().add(series);
	}


    @FXML
    public void gotToDashboard() {
        try {
            App.setContentView("dashboardView");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
