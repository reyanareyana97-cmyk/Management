package com.example.StudentManagement.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.StudentManagement.Entity.Student;
import com.example.StudentManagement.Repository.StudentRepository;

@Service
public class StudentService {
	
	   @Autowired
	    StudentRepository repository;

	    public Student save(Student student) {
	        return repository.save(student);
	    }

	    public List<Student> getAll() {
	        return repository.findAll();
	    }

	    public Student getById(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    public Student update(Long id, Student student) {
	        Student s = repository.findById(id).orElse(null);

	        if(s!=null) {
	            s.setName(student.getName());
	            s.setAge(student.getAge());
	            s.setEmail(student.getEmail());
	            s.setMobileNumber(student.getMobileNumber());

	            return repository.save(s);
	        }

	        return null;
	    }

	    public void delete(Long id) {
	        repository.deleteById(id);
	    }

}
