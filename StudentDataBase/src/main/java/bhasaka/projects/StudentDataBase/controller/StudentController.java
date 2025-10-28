package bhasaka.projects.StudentDataBase.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import bhasaka.projects.StudentDataBase.entity.Student;
import bhasaka.projects.StudentDataBase.repo.StudentRepo;

@RestController
public class StudentController {
	
	@Autowired
	StudentRepo studentRepo;

	@GetMapping("/students")
	public List<Student> getAllStudents(){
	List<Student> students= studentRepo.findAll();
	return students;
	}
	
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id) {
		Student student=studentRepo.findById(id).get();
		return student;
	}
	
	@PostMapping("/students/add")
	public void createStudent(@RequestBody Student student) {
		studentRepo.save(student);
		System.out.println("created new student");
	}
	@PutMapping("/students/update/{id}")
	public Student updateStudent(@PathVariable int id) {
		Student student=studentRepo.findById(id).get();
		student.setName("will");
		student.setMarks(9.6);
		student.setEmail("will444@malian");
		studentRepo.save(student);
		return student;
	}
	@DeleteMapping("/students/delete/{id}")
	public void deleteStudent(@PathVariable int id) {
	Student student=studentRepo.findById(id).get();
	studentRepo.delete(student);
	}
}
