<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.qsp.Student_Management_System.Entity_layer.Student" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Students</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #4facfe, #00f2fe);
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: flex-start;
        padding: 40px 0;
    }

    .container {
        width: 90%;
        max-width: 1100px;
        background: white;
        padding: 30px;
        border-radius: 18px;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
        animation: fadeIn 0.8s ease-in-out;
    }

    h1 {
        text-align: center;
        color: #333;
        margin-bottom: 20px;
        font-size: 28px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
        overflow: hidden;
        border-radius: 12px;
    }

    th {
        background: linear-gradient(135deg, #4facfe, #00c6ff);
        color: white;
        padding: 12px;
        font-size: 15px;
        text-transform: uppercase;
        letter-spacing: 0.5px;
    }

    td {
        padding: 12px;
        text-align: center;
        font-size: 14px;
        color: #333;
        border-bottom: 1px solid #ddd;
    }

    tr:nth-child(even) {
        background: #f2f9ff;
    }

    tr:hover {
        background: #d9f3ff;
        transition: 0.3s;
    }

    a {
        text-decoration: none;
        padding: 8px 12px;
        border-radius: 8px;
        font-size: 14px;
        font-weight: bold;
        transition: 0.3s;
    }

    a:hover {
        transform: scale(1.05);
    }

    .update-btn {
        background: linear-gradient(135deg, #00c6ff, #0072ff);
        color: white;
    }

    .delete-btn {
        background: linear-gradient(135deg, #ff416c, #ff4b2b);
        color: white;
    }

    .home-btn {
        display: inline-block;
        margin-top: 20px;
        background: linear-gradient(135deg, #4facfe, #00c6ff);
        color: white;
        padding: 12px 18px;
        border-radius: 12px;
        font-weight: bold;
        text-align: center;
        box-shadow: 0px 5px 12px rgba(0,0,0,0.15);
    }

    .home-btn:hover {
        background: linear-gradient(135deg, #00c6ff, #4facfe);
    }

    .not-found {
        text-align: center;
        font-size: 22px;
        color: red;
        margin-top: 20px;
        font-weight: bold;
    }

    @keyframes fadeIn {
        from {
            opacity: 0;
            transform: translateY(-20px);
        }
        to {
            opacity: 1;
            transform: translateY(0);
        }
    }
</style>

</head>
<body>

<%
List<Student> std = (List<Student>) request.getAttribute("student");
%>

<div class="container">

    <h1>Student Details</h1>

    <table>
        <tr>
            <th>Sid</th>
            <th>Name</th>
            <th>Age</th>
            <th>Email</th>
            <th>Password</th>
            <th>Gender</th>
            <th>Update</th>
            <th>Delete</th>
            <th colspan="2"></th>
        </tr>

        <%
        if(std!=null){
            for (Student s : std) {
        %>
        <tr>
            <td><%=s.getSid()%></td>
            <td><%=s.getName()%></td>
            <td><%=s.getAge()%></td>
            <td><%=s.getEmail()%></td>
            <td><%=s.getPassword()%></td>
            <td><%=s.getGender()%></td>

            <%-- for delete record using query parameter--%>
            <td>
                <a class="update-btn" href="update-form.jsp?Sid=<%=s.getSid() %>">Update</a>
            </td>

            <td>
                <a class="delete-btn" href="delete?Sid=<%=s.getSid() %>">Delete</a>
            </td>
        </tr>

        <%
            }
        } else {
        %>

    </table>

    <div class="not-found">Data is not found</div>

    <%
    }
    %>

    <div style="text-align:center;">
        <a class="home-btn" href="HomePage.jsp">🏠 Go to Home</a>
    </div>

</div>

</body>
</html>