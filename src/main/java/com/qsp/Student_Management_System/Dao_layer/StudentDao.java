package com.qsp.Student_Management_System.Dao_layer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.Student_Management_System.Connection_layer.GetConnection;
import com.qsp.Student_Management_System.Entity_layer.Student;

public class StudentDao {
	Connection con=GetConnection.getConnection();
	public boolean saveStudent(Student s) {
		String insertquery="insert into student values(?,?,?,?,?,?)";
		
		try {
			PreparedStatement pstm=con.prepareStatement(insertquery);
			pstm.setInt(1, s.getSid());
			pstm.setString(2, s.getName());
			pstm.setInt(3, s.getAge());
			pstm.setString(4, s.getEmail());
			pstm.setString(5, s.getPassword());
			pstm.setString(6, s.getGender());
			//execute query
			int row=pstm.executeUpdate();
			return row>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
		
		
	}
	
	
	
	
	//design a method to fetch Student details
	
	public List<Student> getAllStudent() {
		String sql = "select * from student";
		List<Student> liststd=new ArrayList<Student>();
		try {
			PreparedStatement statement = con.prepareStatement(sql);
			ResultSet executeQuery = statement.executeQuery();
			while (executeQuery.next()) {
				int sid = executeQuery.getInt("Sid");
				String name = executeQuery.getString("name");
				int age = executeQuery.getInt("age");
				String email = executeQuery.getString("email");

				String password = executeQuery.getString("password");
				String gender = executeQuery.getString("gender");
				Student obj=new Student();
				obj.setAge(age);
				obj.setSid(sid);
				obj.setEmail(email);
				obj.setGender(gender);
				obj.setName(name);
				obj.setPassword(password);
				liststd.add(obj);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return liststd;
	}
	
	
	
	
	
	
	
	
	
	
	//design a method to delete record based on id
	public boolean deleteStudentById(int id) {
		String deleteQuery="delete from student where Sid=?";
		try {
			PreparedStatement pstm=con.prepareStatement(deleteQuery);
			pstm.setInt(1, id);
			
			
			int row=pstm.executeUpdate();
			
			return row>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	
	
	
	
	//design a method to fetch  student by id
	public Student getAllStudentById(int id) {

	    String sql = "select * from student where sid=?";

	    try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {   // VERY IMPORTANT

	            Student obj = new Student();
	            obj.setSid(rs.getInt("sid"));
	            obj.setName(rs.getString("name"));
	            obj.setAge(rs.getInt("age"));
	            obj.setEmail(rs.getString("email"));
	            obj.setPassword(rs.getString("password"));
	            obj.setGender(rs.getString("gender"));

	            return obj;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null; // if no record found
	}
	
	
	
	
	
	//design a method to update student by id
	
	public boolean updateStudent(Student std) {
		String updatequery= "update student set name=?, age=?, email=?, password=?, gender=? where sid=?";
		
		try {
			PreparedStatement pstm=con.prepareStatement(updatequery);
			pstm.setString(1, std.getName());
			pstm.setInt(2, std.getAge());
			pstm.setString(3, std.getEmail());
			pstm.setString(4, std.getPassword());
			pstm.setString(5, std.getGender());
			pstm.setInt(6, std.getSid());
			
			int row=pstm.executeUpdate();
			return row>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	
	
	
	
	//design a method to fetch student based on email and password
	
	public Student getAllStudentByEmailAndPassword(String useremail, String userpassword) {

	    String selectQuery = "select * from student where email=? and password=?";

	    try {
	        PreparedStatement statement = con.prepareStatement(selectQuery);
	        statement.setString(1, useremail);
	        statement.setString(2, userpassword);

	        ResultSet rs = statement.executeQuery();

	           if (rs.next()) {

	            int sid = rs.getInt("sid");
	            String name = rs.getString("name");
	            int age = rs.getInt("age");
	            String email = rs.getString("email");
	            String password = rs.getString("password");
	            String gender = rs.getString("gender");

	            Student obj = new Student();
	            obj.setSid(sid);
	            obj.setName(name);
	            obj.setAge(age);
	            obj.setEmail(email);
	            obj.setPassword(password);
	            obj.setGender(gender);

	            return obj;   // record found
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;   // record not found
	}
}