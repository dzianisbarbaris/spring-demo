package by.savik.spring_demo.repository;

import by.savik.spring_demo.model.Group;
import by.savik.spring_demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {
}
