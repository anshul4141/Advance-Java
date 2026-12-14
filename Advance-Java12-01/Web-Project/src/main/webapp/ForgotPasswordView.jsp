<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String password = (String) request.getAttribute("password");
	String _err = (String) request.getAttribute("errorMsg");
	%>
	<div align="center">
		<h1>Forgot Password</h1>

		<h2 style="color: green"><%=password != null ? password : ""%></h2>
		<h2 style="color: red"><%=_err != null ? _err : ""%></h2>

		<form action="ForgotPasswordCtl" method="post">

			<table>

				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="enter your email"></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="Go"></td>
				</tr>

			</table>

		</form>

	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>