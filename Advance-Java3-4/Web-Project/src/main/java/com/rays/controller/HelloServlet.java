package com.rays.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) // call when HTTP's GET request
			throws ServletException, IOException {

		System.out.println("this is do get method");

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) // call when HTTP's POST request
			throws ServletException, IOException {

		System.out.println("this is do post method");

	}

}
