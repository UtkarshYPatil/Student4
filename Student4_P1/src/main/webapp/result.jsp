<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String[] subjects = {"Mathematics", "Physics", "Chemistry", "English", "Computer"};
    int[] marks = new int[5];
    String error = null;

    String name = request.getParameter("name");
    String rollNo = request.getParameter("rollNo");
    if (name == null || name.isBlank() || rollNo == null || rollNo.isBlank()) {
        error = "Name and roll number are required.";
    }

    // check every mark: present, a number and between 0 and 100
    for (int i = 0; i < 5 && error == null; i++) {
        String value = request.getParameter("m" + (i + 1));
        if (value == null || value.isBlank()) {
            error = "Marks for " + subjects[i] + " are missing.";
        } else {
            try {
                marks[i] = Integer.parseInt(value.trim());
                if (marks[i] < 0 || marks[i] > 100) error = "Marks for " + subjects[i] + " must be between 0 and 100.";
            } catch (NumberFormatException e) {
                error = "Marks for " + subjects[i] + " must be a number.";
            }
        }
    }

    int total = 0;
    for (int m : marks) total += m;
    double percentage = total / 5.0;

    String grade;
    if (percentage >= 90) grade = "A+";
    else if (percentage >= 75) grade = "A";
    else if (percentage >= 60) grade = "B";
    else if (percentage >= 50) grade = "C";
    else if (percentage >= 40) grade = "D";
    else grade = "F";
%>
<!DOCTYPE html>
<html>
<head>
    <title>Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Result</h1>
<% if (error != null) { %>
    <p class="error"><%= error %></p>
<% } else { %>
    <div class="box">
        <p><b>Name:</b> <%= name %> &nbsp; <b>Roll No:</b> <%= rollNo %></p>
        <table>
            <tr><th>Subject</th><th>Marks (out of 100)</th></tr>
<% for (int i = 0; i < 5; i++) { %>
            <tr><td><%= subjects[i] %></td><td><%= marks[i] %></td></tr>
<% } %>
            <tr><td><b>Total</b></td><td><b><%= total %> / 500</b></td></tr>
            <tr><td><b>Percentage</b></td><td><b><%= String.format("%.2f", percentage) %>%</b></td></tr>
            <tr><td><b>Grade</b></td><td><b><%= grade %></b></td></tr>
        </table>
        <p class="<%= grade.equals("F") ? "error" : "success" %>"><%= grade.equals("F") ? "Result: FAIL" : "Result: PASS" %></p>
    </div>
<% } %>
    <a class="button" href="index.jsp">Back</a>
</div>
</body>
</html>
