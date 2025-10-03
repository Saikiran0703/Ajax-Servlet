package service;

import java.util.List;


import dao.StudentDAO1;
import model.Student;

public class StudentService {
	StudentDAO1 dao = new StudentDAO1();

	public int addStudent(Student s) {
		return dao.addStudent(s);

	}

	public List<Student> fetchStudent() {
		return dao.fetchStudent();
	}

	public List<Student> searchStudent(String str) {
		return dao.searchStudent(str);
	}
	
	public int updateStudent(Student s) {
        return dao.updateStudent(s);
    }

  
    public int deleteStudent(int sid) {
        return dao.deleteStudent(sid);
    }

}
