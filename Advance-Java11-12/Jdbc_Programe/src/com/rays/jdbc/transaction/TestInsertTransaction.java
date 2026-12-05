package com.rays.jdbc.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsertTransaction {

	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate(
					"insert into st_user values(12, 'Neel', 'Rawal', 'neel@gmail.com', 'neel123', '2006-07-01')");

			i = stmt.executeUpdate(
					"insert into st_user values(12, 'Uday', 'Dabi', 'uday@gmail.com', 'uday123', '2005-07-01')");

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			conn.rollback();

		} finally {
			conn.close();
		}

	}

}
