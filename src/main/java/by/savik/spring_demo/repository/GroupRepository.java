package by.savik.spring_demo.repository;

import by.savik.spring_demo.model.GroupForStudent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<GroupForStudent, Long> {
}
