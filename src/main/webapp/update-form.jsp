<%@page import="com.qsp.Student_Management_System.Entity_layer.Student"%>
<%@page import="com.qsp.Student_Management_System.Dao_layer.StudentDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(135deg, #4facfe, #00f2fe);
    }

    .update-container {
        width: 450px;
        background: white;
        padding: 35px;
        border-radius: 18px;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
        animation: fadeIn 0.8s ease-in-out;
    }

    h2 {
        text-align: center;
        color: #333;
        margin-bottom: 25px;
        font-size: 28px;
    }

    .input-box {
        margin-bottom: 15px;
    }

    .input-box label {
        display: block;
        font-size: 14px;
        font-weight: bold;
        color: #444;
        margin-bottom: 6px;
    }

    .input-box input[type="text"] {
        width: 100%;
        padding: 12px;
        border: 1px solid #ccc;
        border-radius: 10px;
        outline: none;
        font-size: 15px;
        transition: 0.3s;
    }

    .input-box input:focus {
        border-color: #4facfe;
        box-shadow: 0px 0px 8px rgba(79, 172, 254, 0.6);
    }

    .input-box input[readonly] {
        background: #f0f0f0;
        cursor: not-allowed;
        font-weight: bold;
    }

    .gender-box {
        margin-top: 10px;
        margin-bottom: 15px;
    }

    .gender-box label {
        font-size: 14px;
        font-weight: bold;
        color: #444;
        display: block;
        margin-bottom: 8px;
    }

    .gender-options {
        display: flex;
        gap: 20px;
        align-items: center;
        font-size: 15px;
        color: #333;
    }

    .gender-options input {
        margin-right: 5px;
        transform: scale(1.1);
    }

    .btn-update {
        width: 100%;
        padding: 12px;
        border: none;
        border-radius: 10px;
        background: linear-gradient(135deg, #4facfe, #00c6ff);
        color: white;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: 0.3s;
        margin-top: 10px;
    }

    .btn-update:hover {
        transform: scale(1.05);
        background: linear-gradient(135deg, #00c6ff, #4facfe);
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
StudentDao dao=new StudentDao();

String sid=(String)request.getParameter("Sid");

int id=Integer.parseInt(sid);

Student std=dao.getAllStudentById(id);
%>

<div class="update-container">
    <h2>Update Student</h2>

    <form action="update" method="post">

        <div class="input-box">
            <label>Sid</label>
            <input type="text" name="StudentSid" value="<%=std.getSid() %>" readonly/>
        </div>

        <div class="input-box">
            <label>Name</label>
            <input type="text" name="StudentName" value="<%=std.getName() %>"/>
        </div>

        <div class="input-box">
            <label>Age</label>
            <input type="text" name="StudentAge" value="<%=std.getAge() %>"/>
        </div>

        <div class="input-box">
            <label>Email</label>
            <input type="text" name="StudentEmail" value="<%=std.getEmail() %>"/>
        </div>

        <div class="input-box">
            <label>Password</label>
            <input type="text" name="StudentPassword" value="<%=std.getPassword() %>"/>
        </div>

        <div class="gender-box">
            <label>Gender</label>
            <div class="gender-options">
                <div>
                    <input type="radio" name="Studentgender" value="male"> Male
                </div>
                <div>
                    <input type="radio" name="Studentgender" value="female"> Female
                </div>
            </div>
        </div>

        <input type="submit" value="Update" class="btn-update">

    </form>
</div>

</body>
</html>