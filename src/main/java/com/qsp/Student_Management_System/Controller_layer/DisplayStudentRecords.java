package com.qsp.Student_Management_System.Controller_layer;

import java.io.IOException;
import java.util.List;

import com.qsp.Student_Management_System.Dao_layer.StudentDao;
import com.qsp.Student_Management_System.Entity_layer.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/display")
public class DisplayStudentRecords extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentDao s=new StudentDao();
		
		List<Student>list=s.getAllStudent();
		
		req.setAttribute("student", list);
		
		RequestDispatcher rd=req.getRequestDispatcher("display-student.jsp");
		rd.forward(req, resp);
	}

}
