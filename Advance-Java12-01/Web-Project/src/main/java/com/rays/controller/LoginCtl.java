package com.rays.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {

	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (request.getParameter("login") == null || request.getParameter("login").equals("")) {
			request.setAttribute("login", "login is required");
			pass = false;
		} else if (!request.getParameter("login").endsWith("@gmail.com")) {
			request.setAttribute("login", "email is invalid format");
			pass = false;
		}

		if (request.getParameter("password") == null || request.getParameter("password").equals("")) {
			request.setAttribute("password", "password is required");
			pass = false;
		}

		return pass;

	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in service method: " + request.getMethod());

		if (request.getMethod().equals("POST") && validate(request) == false) {
			ServletUtility.forward("LoginView.jsp", request, response);
			return;
		}

		super.service(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in do get method");

		String op = request.getParameter("operation");
		System.out.println("op === " + op);

		if (op != null) {
			HttpSession session = request.getSession();
			session.invalidate();
		}

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in do post method");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = request.getParameter("login");
		String password = request.getParameter("password");

		bean = model.authenticate(login, password);

		HttpSession session = request.getSession();

		if (bean != null) {
			System.out.println("user login successfully");
//			request.setAttribute("user", bean);
			session.setAttribute("user", bean);
//			session.setMaxInactiveInterval(30);
//			RequestDispatcher rd = request.getRequestDispatcher("WelcomeView.jsp");
//			rd.forward(request, response);
			response.sendRedirect("WelcomeCtl");
			return;

		} else {
			System.out.println("invalid login or password");
			request.setAttribute("errorMsg", "Invalid login or password");
		}

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

}
