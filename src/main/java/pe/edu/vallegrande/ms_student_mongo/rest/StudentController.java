package pe.edu.vallegrande.ms_student_mongo.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.ms_student_mongo.model.Student;
import pe.edu.vallegrande.ms_student_mongo.service.StudentService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/v1/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @GetMapping
    public Flux<Student> getAll() {
        return service.findAllActive();
    }

    @PostMapping
    public Mono<Student> create(@Valid @RequestBody Student student) {
        return service.save(student);
    }

    @PutMapping("/{id}")
    public Mono<Student> update(@PathVariable String id, @Valid @RequestBody Student student) {
        return service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public Mono<Student> deleteLogical(@PathVariable String id) {
        return service.deleteLogical(id);
    }

    @PutMapping("/restore/{id}")
    public Mono<Student> restore(@PathVariable String id) {
        return service.restore(id);
    }

    @DeleteMapping("/physical/{id}")
    public Mono<Void> deletePhysical(@PathVariable String id) {
        return service.deletePhysical(id);
    }
}