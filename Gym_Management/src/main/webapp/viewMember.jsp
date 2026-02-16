<%@ page language="java" %>
<html>
<head>
<title>View Member</title>
</head>
<body>

<h2>View Member Record</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="viewRecord">

Member Name:
<input type="text" name="memberName" required><br><br>

Joining Date:
<input type="date" name="joiningDate" required><br><br>

<input type="submit" value="View Member">

</form>

</body>
</html>
