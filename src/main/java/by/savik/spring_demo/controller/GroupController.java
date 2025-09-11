package by.savik.spring_demo.controller;

import by.savik.spring_demo.model.GroupForStudent;
import by.savik.spring_demo.repository.GroupRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequestMapping("/groups")
@Tag(name = "Groups", description = "API for managing groups")
public class GroupController {
    private final GroupRepository groupRepository;

    @Autowired
    public GroupController(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Operation(summary = "Get All Groups", description = "Retrieve List of All Groups")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list"),
            @ApiResponse(responseCode = "500", description = "Internal server Error")
    })
    @GetMapping()
    public List<GroupForStudent> getAllGroups() {
        return groupRepository.findAll();
    }

    @PostMapping()
    public GroupForStudent addGroup(@RequestBody GroupForStudent groupForStudent) {
        return groupRepository.save(groupForStudent);
    }

    @Operation(summary = "Get Group by ID", description = "Retrieve a Group by their ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Group Found"),
            @ApiResponse(responseCode = "404", description = "Group Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<GroupForStudent> getGroupById(@PathVariable Long id) {
        Optional<GroupForStudent> group = groupRepository.findById(id);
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
    public ResponseEntity<GroupForStudent> updateStudent(@PathVariable Long id, @RequestBody GroupForStudent updatedGroupForStudent) {
        Optional<GroupForStudent> group = groupRepository.findById(id);
        if (group.isPresent()) {
            GroupForStudent groupForStudent1 = group.get();
            groupForStudent1.setGroupName(updatedGroupForStudent.getGroupName());
            groupForStudent1.setStudents(updatedGroupForStudent.getStudents());
            return ResponseEntity.ok(groupRepository.save(groupForStudent1));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
