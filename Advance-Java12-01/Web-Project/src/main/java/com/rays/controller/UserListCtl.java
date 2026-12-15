package com.rays.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

@WebServlet("/UserListCtl")
public class UserListCtl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		int pageNo = 1;
		int pageSize = 5;

		List<UserBean> list = model.search(bean, pageNo, pageSize);
		request.setAttribute("list", list);
		request.setAttribute("pageNo", pageNo);
		request.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			request.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("UserListView.jsp", request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = request.getParameter("operation");

		System.out.println("op == " + op);

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		int pageNo = Integer.parseInt(request.getParameter("pageNo"));
		int pageSize = 5;

		if (op.equals("previous")) {
			pageNo--;
		}

		if (op.equals("next")) {
			pageNo++;
		}

		if (op.equals("search")) {
			pageNo = 1;
			bean.setFirstName(request.getParameter("firstName"));
		}

		List<UserBean> list = model.search(bean, pageNo, pageSize);
		request.setAttribute("list", list);
		request.setAttribute("pageNo", pageNo);
		request.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			request.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("UserListView.jsp", request, response);

	}

}
