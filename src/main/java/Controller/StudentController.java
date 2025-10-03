package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;
import service.StudentService;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;

import dao.StudentDAO;

/**
 * Servlet implementation class StudentController
 */


@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
     StudentService service=new StudentService();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String action = request.getParameter("action");
		 
		  switch(action) {
		  case "list":
			  List<Student> st=service.fetchStudent();
			  Gson gs=new Gson();
			  response.getWriter().write(gs.toJson(st));
			  break;
		  }
		  
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String action = request.getParameter("action");
		 
		  switch(action) {
		  case "add" :
			  
			  String sname, scourse;
			  double sfees;
			  
			  sname=request.getParameter("sname");
			  scourse=request.getParameter("scourse");
			  sfees=Double.parseDouble(request.getParameter("sfees"));
			  
			  int row=service.addStudent(new Student(sname,scourse,sfees));
			  if(row>0)
			  {
				  response.getWriter().write("{\"message\":\"Student added successfully\"}");
			  }
			  else
			  {
				  response.getWriter().write("{\"message\":\"Something went wrong\"}");
			  }
			  break;
			  
		  case "search":
			  String str = request.getParameter("str");
			  List<Student> st = service.searchStudent(str);
			  Gson gs= new Gson();
			  response.getWriter().write(gs.toJson(st));
			  break;
			  
		  case "update":
              int updateId = Integer.parseInt(request.getParameter("sid"));
              String updateName = request.getParameter("sname");
              String updateCourse = request.getParameter("scourse");
              double updateFees = Double.parseDouble(request.getParameter("sfees"));

              int updateRow = service.updateStudent(new Student(updateId, updateName, updateCourse, updateFees));
              if (updateRow > 0) {
                  response.getWriter().write("{\"message\":\"Student updated successfully\"}");
              } else {
                  response.getWriter().write("{\"message\":\"Update failed\"}");
              }
              break;

          case "delete":
              int deleteId = Integer.parseInt(request.getParameter("sid"));
              int deleteRow = service.deleteStudent(deleteId);
              if (deleteRow > 0) {
                  response.getWriter().write("{\"message\":\"Student deleted successfully\"}");
              } else {
                  response.getWriter().write("{\"message\":\"Delete failed\"}");
              }
              break;
			  
			  		
			  
		  }
	}

}
