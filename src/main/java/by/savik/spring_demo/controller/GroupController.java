package by.savik.spring_demo.controller;

import by.savik.spring_demo.model.Group;
import by.savik.spring_demo.model.Student;
import by.savik.spring_demo.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequestMapping("/groups")
public class GroupController {
    private final GroupRepository groupRepository;

    @Autowired
    public GroupController(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @GetMapping()
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    @PostMapping()
    public Group addGroup(@RequestBody Group group) {
        return groupRepository.save(group);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        Optional<Group> group = groupRepository.findById(id);
        return group.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupById(@PathVariable Long id) {
        if (groupRepository.existsById(id)) {
            groupRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Group> updateStudent(@PathVariable Long id, @RequestBody Group updatedGroup) {
        Optional<Group> group = groupRepository.findById(id);
        if (group.isPresent()) {
            Group group1 = group.get();
            group1.setGroupName(updatedGroup.getGroupName());
            group1.setStudents(updatedGroup.getStudents());
            return ResponseEntity.ok(groupRepository.save(group1));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
