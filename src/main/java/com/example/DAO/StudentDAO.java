package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.database.Database;
import com.example.models.Student;

public class StudentDAO {

	

	public Student[] getAllStudents() {
		String sql = "SELECT * FROM students";
		List<Student> students = new ArrayList<>();

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String firstname = rs.getString("firstname");
				int age = rs.getInt("age");
				String grade = rs.getString("grade");
				double average = rs.getDouble("average");

				Student s = new Student(id, name, firstname, age, grade, average);
				students.add(s);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			// En cas d'erreur, on retourne un tableau vide
			return new Student[0];
		}

		// Conversion de la liste en tableau, peut être vide
		return students.toArray(new Student[0]);
	}

	public boolean insertStudent(
		String name, 
		String firstname,
		String grade, 
		int age
		) 
		{
		String sql = "INSERT INTO students(name, firstname, age, grade) VALUES (?, ?, ?, ?)";

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, name);
			stmt.setString(2, firstname);
			stmt.setInt(3, age);
			stmt.setString(4, grade);

			int rowsAffected = stmt.executeUpdate();
			return rowsAffected > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}	
	}

	public boolean removeStudent(int studentId){
		
		String sql = "DELETE FROM students WHERE id = ?";

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, studentId);

			int rowsAffected = stmt.executeUpdate();
			return rowsAffected > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean updateStudent(Student student){
		
		String sql = "UPDATE students\r\n" + //
						"SET name = ?, \r\n" + //
						"    firstname = ?, \r\n" + //
						"    age = ?, \r\n" + //
						"    grade = ?\r\n" + //
						"WHERE id = ?;\r\n" + //
						"";

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, student.getName());
			stmt.setString(2, student.getFirstname());
			stmt.setInt(3, student.getAge());
			stmt.setString(4, student.getGrade());
			stmt.setInt(5, student.getId());

			int affectedRows = stmt.executeUpdate();
			return affectedRows > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}
