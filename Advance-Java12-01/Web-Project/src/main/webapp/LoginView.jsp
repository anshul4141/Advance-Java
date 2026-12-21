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
		<h1>Login View</h1>

		<h2 style="color: green"><%=_succ != null ? _succ : ""%></h2>
		<h2 style="color: red"><%=_err != null ? _err : ""%></h2>

		<form action="LoginCtl" method="post">

			<table>

				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="enter your email"></td>
					<td style="color: red"><%=request.getAttribute("login") != null ? request.getAttribute("login") : ""%></td>
				</tr>

				<tr>
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="enter your password"></td>
					<td style="color: red"><%=request.getAttribute("password") != null ? request.getAttribute("password") : ""%></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="SignIn"></td>
				</tr>

				<tr>
					<th></th>
					<td><a href="ForgotPasswordCtl">forgot your password ?</a></td>
				</tr>

			</table>

		</form>

	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>