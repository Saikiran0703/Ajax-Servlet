package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import model.Student;
import util.DBConnection;

public class StudentDAO1 {

	public int addStudent(Student s) {
		
		String sql="insert into Student(sname,scourse,sfees) values(?,?,?)";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement p=con.prepareStatement(sql)){
			p.setString(1, s.getSname());
			p.setString(2,s.getScourse());
			p.setDouble(3, s.getSfees());
			
			return p.executeUpdate();
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e);
	}
		return 0;
	
	}

	   public List<Student> fetchStudent() {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM Student";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                Student st = new Student();
	                st.setSid(rs.getInt("sid")); 
	                st.setSname(rs.getString("sname"));
	                st.setScourse(rs.getString("scourse"));
	                st.setSfees(rs.getDouble("sfees"));
	                list.add(st);
	            }
	        } catch (SQLException e) {
	            System.out.println(e);
	        }
	        return list;
	    }

	    public List<Student> searchStudent(String str) {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM Student WHERE sname LIKE ? OR scourse LIKE ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, "%" + str + "%");
	            ps.setString(2, "%" + str + "%");

	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    Student st = new Student();
	                    st.setSid(rs.getInt("sid"));
	                    st.setSname(rs.getString("sname"));
	                    st.setScourse(rs.getString("scourse"));
	                    st.setSfees(rs.getDouble("sfees"));
	                    list.add(st);
	                }
	            }
	        } catch (SQLException e) {
	            System.out.println(e);
	        }
	        return list;
	    }
	    public int updateStudent(Student s) {
	        String sql = "UPDATE Student SET sname=?, scourse=?, sfees=? WHERE sid=?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, s.getSname());
	            ps.setString(2, s.getScourse());
	            ps.setDouble(3, s.getSfees());
	            ps.setInt(4, s.getSid());
	            return ps.executeUpdate();
	        } catch (SQLException e) {
	            System.out.println(e);
	        }
	        return 0;
	    }

	  
	    public int deleteStudent(int sid) {
	        String sql = "DELETE FROM Student WHERE sid=?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, sid);
	            return ps.executeUpdate();
	        } catch (SQLException e) {
	            System.out.println(e);
	        }
	        return 0;
	    }
	
}
