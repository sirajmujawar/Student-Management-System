package com.qsp.Student_Management_System.Controller_layer;

import java.io.IOException;

import com.qsp.Student_Management_System.Dao_layer.StudentDao;
import com.qsp.Student_Management_System.Entity_layer.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class SaveStudentController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String sid=req.getParameter("StudentSid");
		String name=req.getParameter("StudentName");
		String age=req.getParameter("StudentAge");
		String email=req.getParameter("StudentEmail");
		String gender=req.getParameter("Studentgender");
		String password=req.getParameter("StudentPassword");
		
		
		//bind all data into object
		
		Student std = new Student();
		
		//using wrapper class convert string data to integer bcz inside postmethod return type is string
		int id=Integer.parseInt(sid);
		int userAge=Integer.parseInt(age);
		
		std.setSid(id);
		std.setName(name);
		std.setAge(userAge);
		std.setGender(gender);
		std.setEmail(email);
		std.setPassword(password);
		
		
		//call save method of dao class
		
		StudentDao dao=new StudentDao();
		boolean b=dao.saveStudent(std);
		if(b) {
			resp.sendRedirect("login.html");
			System.out.println("data is inserted");
			
		}else {
			System.out.println("data is not inserted");
		}
		
	}
	

}
