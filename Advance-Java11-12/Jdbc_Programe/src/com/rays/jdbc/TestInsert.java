package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

//		System.out.println("connection established successfully: " + conn.getCatalog());

		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate(
				"insert into st_user values(10, 'Durgesh', 'Badole', 'durgesh@gmail.com', 'pass123', '2004-10-25')");

		System.out.println("record insertes successfully: row affected: " + i);
	}

}
