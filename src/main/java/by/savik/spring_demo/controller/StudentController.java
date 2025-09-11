package by.savik.spring_demo.controller;

import by.savik.spring_demo.model.Student;
import by.savik.spring_demo.repository.StudentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
@RequestMapping("/students")
@Tag(name = "Students", description = "API for managing students")
public class StudentController {
    private final StudentRepository repository;

    @Autowired
    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @Operation(summary = "Get All Students", description = "Retrieve List of All Students")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list"),
            @ApiResponse(responseCode = "500", description = "Internal server Error")
    })
    @GetMapping()
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @PostMapping()
    public Student addStudent(@RequestBody Student student){
        return repository.save(student);
    }


    @Operation(summary = "Get Student by ID", description = "Retrieve a Student by their ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student Found"),
            @ApiResponse(responseCode = "404", description = "Student Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@Parameter(description = "ID of the Student") @PathVariable Long id){
        Optional<Student> student = repository.findById(id);
        return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent){
        Optional<Student> student = repository.findById(id);
        if (student.isPresent()){
            Student student1 = student.get();
            student1.setFirstName(updatedStudent.getFirstName());
            student1.setLastName(updatedStudent.getLastName());
            student1.setAge(updatedStudent.getAge());
            return ResponseEntity.ok(repository.save(student1));
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/firstName/{name}")
    public List<Student> getStudentsByName(@PathVariable String firstName){
        return repository.findByFirstName(firstName);
    }


}
