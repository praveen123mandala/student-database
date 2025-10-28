package bhasaka.projects.StudentDataBase.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import bhasaka.projects.StudentDataBase.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{

}
