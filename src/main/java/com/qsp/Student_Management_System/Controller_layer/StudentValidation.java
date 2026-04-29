package com.qsp.Student_Management_System.Controller_layer;

import java.io.IOException;

import com.qsp.Student_Management_System.Dao_layer.StudentDao;
import com.qsp.Student_Management_System.Entity_layer.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/validation")
public class StudentValidation extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String currentEmail=req.getParameter("userEmail");
		String currentpassword=req.getParameter("userPwd");
		
		StudentDao dao=new StudentDao();
		
		Student student=dao.getAllStudentByEmailAndPassword(currentEmail, currentpassword);
		
		if(student!=null) {
			
			//create session for login purpose if we give home page url int browser it will show first loggin
			HttpSession session=req.getSession();
			session.setAttribute("name", student.getName());
			
			resp.sendRedirect("HomePage.jsp");
		}else {
			resp.sendRedirect("register.html");
		}
	}

}
