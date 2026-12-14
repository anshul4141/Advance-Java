package com.rays.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

@WebServlet("/ForgotPasswordCtl")
public class ForgotPasswordCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletUtility.forward("ForgotPasswordView.jsp", req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = req.getParameter("login");

		bean = model.forgotPassword(login);

		if (bean != null) {
			req.setAttribute("password", bean.getPassword());
		} else {
			req.setAttribute("errorMsg", "user not found");
		}

		ServletUtility.forward("ForgotPasswordView.jsp", req, resp);

	}

}
