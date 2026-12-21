<%@ page language="java" contentType="text/html; charset=UTF-8" import="org.hibernate.*,org.hibernate.cfg.*,com.Util.HibernateUtil"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EMS</title>
</head>
<body>
<h2>Employee Registration Form</h2>

<form action="InsertEmployee" method="post">

Name: <input type="text" name="name" required> <br><br>

Email: <input type="email" name="email" required> <br><br>



<input type="submit"/>

</form>
</body>
</html>