package by.savik.spring_demo.repository;

import by.savik.spring_demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByFirstname(String firstName);

}
