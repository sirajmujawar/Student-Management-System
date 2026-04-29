<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #4facfe, #00f2fe);
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .container {
        width: 500px;
        background: white;
        padding: 35px;
        border-radius: 18px;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
        text-align: center;
        animation: fadeIn 1s ease-in-out;
    }

    h1 {
        margin-bottom: 25px;
        color: #333;
        font-size: 26px;
    }

    .links {
        display: flex;
        flex-direction: column;
        gap: 15px;
        margin-top: 20px;
    }

    .links a {
        text-decoration: none;
        padding: 12px;
        border-radius: 12px;
        font-size: 16px;
        font-weight: bold;
        background: linear-gradient(135deg, #4facfe, #00c6ff);
        color: white;
        transition: 0.3s;
        box-shadow: 0px 5px 12px rgba(0,0,0,0.15);
    }

    .links a:hover {
        transform: scale(1.05);
        background: linear-gradient(135deg, #00c6ff, #4facfe);
    }

    .logout {
        background: linear-gradient(135deg, #ff416c, #ff4b2b) !important;
    }

    .logout:hover {
        background: linear-gradient(135deg, #ff4b2b, #ff416c) !important;
    }

    .error-box {
        width: 450px;
        background: white;
        padding: 30px;
        border-radius: 15px;
        text-align: center;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
        animation: shake 0.4s ease-in-out;
    }

    .error-box h1 {
        color: red;
        font-size: 24px;
        margin: 0;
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

    @keyframes shake {
        0% { transform: translateX(0); }
        25% { transform: translateX(-10px); }
        50% { transform: translateX(10px); }
        75% { transform: translateX(-10px); }
        100% { transform: translateX(0); }
    }
</style>

</head>
<body>

<%
String name=(String)session.getAttribute("name");
%>

<%
if(name!=null){
%>

<div class="container">
    <h1>Welcome to Student Management System</h1>

    <div class="links">
        <a href="register.html">➕ Add Student</a>
        <a href="display">📋 View Student</a>
        <a href="logout" class="logout">🚪 Logout</a>
    </div>
</div>

<%
} else{
%>

<div class="error-box">
    <h1>First Login Required!</h1>
</div>

<%
}
%>

</body>
</html>