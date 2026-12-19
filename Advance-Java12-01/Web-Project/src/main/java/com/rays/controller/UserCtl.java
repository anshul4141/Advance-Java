package com.rays.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.net.ssl.HttpsURLConnection;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

@WebServlet("/UserCtl")
public class UserCtl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		String id = request.getParameter("id");

		if (id != null) {
			bean = model.findByPk(Integer.parseInt(id));
			request.setAttribute("bean", bean);
		}

		RequestDispatcher rd = request.getRequestDispatcher("UserView.jsp");
		rd.forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String op = request.getParameter("operation");

		String fn = request.getParameter("firstName");
		String ln = request.getParameter("lastName");
		String lgn = request.getParameter("login");
		String pwd = request.getParameter("password");
		String dob = request.getParameter("dob");

//		System.out.println(fn + "\n" + ln + "\n" + lgn + "\n" + pwd + "\n" + dob);

		try {

			bean.setFirstName(fn);
			bean.setLastName(ln);
			bean.setLogin(lgn);
			bean.setPassword(pwd);
			bean.setDob(sdf.parse(dob));

			if (op.equals("Update")) {
				bean.setId(Integer.parseInt(request.getParameter("id")));
				model.update(bean);
				request.setAttribute("successMsg", "user updated successfully");
			} else {
				model.add(bean);
				request.setAttribute("successMsg", "user saved successfully");
			}
		} catch (Exception e) {
			request.setAttribute("errorMsg", e.getMessage());
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("UserView.jsp");
		rd.forward(request, response);

	}
}
