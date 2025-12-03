package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.example.database.Database;

public class UserDAO {

	public boolean login(String username, String password) {
		String sql = "SELECT password FROM users WHERE username = ?";

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, username);

			try (var rs = stmt.executeQuery()) {
				if (rs.next()) {
					String hashedPassword = rs.getString("password");
					return BCrypt.checkpw(password, hashedPassword);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}


	public boolean insertUser(String username, String password) {
		String sql = "INSERT INTO users(username, password) VALUES (?, ?)";

		try (Connection conn = Database.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			String hashed = BCrypt.hashpw(password, BCrypt.gensalt());

			stmt.setString(1, username);
			stmt.setString(2, hashed);

			int rowsAffected = stmt.executeUpdate();
			return rowsAffected > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}	
	}
	
	


}
