<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String _succ = (String) request.getAttribute("successMsg");
	String _err = (String) request.getAttribute("errorMsg");
	%>
	<div align="center">
		<h1>User Registration</h1>

		<h2 style="color: green"><%=_succ != null ? _succ : ""%></h2>
		<h2 style="color: red"><%=_err != null ? _err : ""%></h2>

		<form action="UserRegistrationCtl" method="post">

			<table>

				<tr>
					<th>firstName</th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter your firstName"></td>
				</tr>

				<tr>
					<th>LastName</th>
					<td><input type="text" name="lastName" value=""
						placeholder="enter your lastName"></td>
				</tr>

				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="enter your email"></td>
				</tr>

				<tr>
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="enter your password"></td>
				</tr>

				<tr>
					<th>DOB</th>
					<td><input type="date" name="dob" value=""></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="SignUp"></td>
				</tr>

			</table>

		</form>

	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>