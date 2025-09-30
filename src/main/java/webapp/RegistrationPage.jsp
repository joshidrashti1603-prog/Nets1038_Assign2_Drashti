<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Register Page</title>
</head>
<body>
<div align="center">
    <h1>Student Register Page</h1>

    <form action="<%=request.getContextPath()%>/StudentServlet" method="post">
        <table style="width: 80%">
            <tr>
                <td>First Name</td>
                <td><input type="text" name="firstName" required /></td>
            </tr>
            <tr>
                <td>Last Name</td>
                <td><input type="text" name="lastName" required /></td>
            </tr>
            <tr>
                <td>Grade</td>
                <td><input type="text" name="grade" required /></td>
            </tr>
        </table>
        <br/>
        <input type="submit" value="Submit" />
    </form>
</div>
</body>
</html>
