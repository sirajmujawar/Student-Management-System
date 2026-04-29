package com.qsp.Student_Management_System.Controller_layer;

import java.io.IOException;

import com.qsp.Student_Management_System.Dao_layer.StudentDao;
import com.qsp.Student_Management_System.Entity_layer.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class UpdateStudentController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//step1:read all updated form data
		String sid=req.getParameter("StudentSid");
		String name=req.getParameter("StudentName");
		String age=req.getParameter("StudentAge");
		String email=req.getParameter("StudentEmail");
		String gender=req.getParameter("Studentgender");
		String password=req.getParameter("StudentPassword");
		
	   
		//step2:convert all data into object
		Student std = new Student();
		int id=Integer.parseInt(sid);
		int userAge=Integer.parseInt(age);
		
		std.setSid(id);
		std.setName(name);
		std.setAge(userAge);
		std.setGender(gender);
		std.setEmail(email);
		std.setPassword(password);
		
		
		
		//call the layer method to update record
		StudentDao dao=new StudentDao();
		boolean b=dao.updateStudent(std);
			if(b) {
				System.out.println("data is updated");
				resp.sendRedirect("display");
			}else {
				System.out.println("data is not updated");
			}
			
		}
		
		
	}


