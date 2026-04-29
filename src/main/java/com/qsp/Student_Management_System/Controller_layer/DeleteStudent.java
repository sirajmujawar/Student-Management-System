package com.qsp.Student_Management_System.Controller_layer;

import java.io.IOException;

import com.qsp.Student_Management_System.Dao_layer.StudentDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/delete")
public class DeleteStudent extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    StudentDao dao=new StudentDao();
    
    String Sid=req.getParameter("Sid");
    
    int id=Integer.parseInt(Sid);
    
    boolean b=dao.deleteStudentById(id);
    if(b) {
    	System.out.println("data is deleted");
    	resp.sendRedirect("display");
    }else {
    	System.out.println("given id is not found");
    }
	}
}





