<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Marks Calculator</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Student Marks and Grade Calculator</h1>
    <form class="box" action="result.jsp" method="post">
        <label>Name <input type="text" name="name"></label>
        <label>Roll No <input type="text" name="rollNo"></label>
        <label>Mathematics <input type="text" name="m1"></label>
        <label>Physics <input type="text" name="m2"></label>
        <label>Chemistry <input type="text" name="m3"></label>
        <label>English <input type="text" name="m4"></label>
        <label>Computer <input type="text" name="m5"></label>
        <button type="submit">Calculate</button>
    </form>
    <p>Grading scale: A+ &ge; 90%, A &ge; 75%, B &ge; 60%, C &ge; 50%, D &ge; 40%, below 40% = F (Fail)</p>
</div>
</body>
</html>
