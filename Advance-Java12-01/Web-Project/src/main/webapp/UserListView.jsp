<!DOCTYPE html>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	List<UserBean> list = (List<UserBean>) request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	String errorMsg = (String) request.getAttribute("errorMsg");
	int index = ((pageNo - 1) * pageSize) + 1;
	Iterator<UserBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">
		<h1>User List</h1>

		<h2 style="color: red">
			<%=errorMsg != null ? errorMsg : ""%>
		</h2>

		<table border="1px" width="100%">

			<tr style="background: skyblue;">
				<th>S No.</th>
				<th>First Name</th>
				<th>Last Name</th>
				<th>Login</th>
				<th>DOB</th>
			</tr>

			<%
			while (it.hasNext()) {
				UserBean bean = it.next();
			%>

			<tr align="center" style="background: lightgrey;">
				<td><%=index++%></td>
				<td><%=bean.getFirstName()%></td>
				<td><%=bean.getLastName()%></td>
				<td><%=bean.getLogin()%></td>
				<td><%=bean.getDob()%></td>
			</tr>
			<%
			}
			%>

		</table>

		<table width="100%">

			<tr>
				<td><input type="submit" name="operation" value="previous"
					disabled></td>
				<td align="center"><input type="submit" name="operation"
					value="delete" disabled></td>
				<td align="right"><input type="submit" name="operation"
					value="next" disabled></td>
			</tr>

		</table>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>