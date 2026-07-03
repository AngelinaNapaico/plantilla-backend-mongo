package pe.edu.vallegrande.ms_student_mongo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.ms_student_mongo.model.Student;
import pe.edu.vallegrande.ms_student_mongo.repository.StudentRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    // 1. LISTAR ACTIVOS
    public Flux<Student> findAllActive() {
        log.info("Acción: Invocar - Listando estudiantes activos (Reactivo - Cloud)");
        return repository.findByStatus("A");
    }

    // 2. CREAR
    public Mono<Student> save(Student student) {
        log.info("Acción: Registrar - Guardando datos en Mongo Cloud: {}", student);
        student.setDate(LocalDateTime.now());
        student.setStatus("A");
        return repository.save(student);
    }

    // 3. ACTUALIZAR
    public Mono<Student> update(String id, Student student) {
        log.info("Acción: Actualizar - ID: {}", id);
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setDni(student.getDni());
                    existing.setFirstName(student.getFirstName());
                    existing.setLastName(student.getLastName());
                    existing.setPromotion(student.getPromotion());
                    return repository.save(existing);
                });
    }

    // 4. ELIMINACIÓN LÓGICA (Status -> "I")
    public Mono<Student> deleteLogical(String id) {
        log.info("Acción: Eliminación Lógica - ID: {}", id);
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setStatus("I");
                    return repository.save(existing);
                });
    }

    // 5. RESTAURAR (Status -> "A")
    public Mono<Student> restore(String id) {
        log.info("Acción: Restaurar - ID: {}", id);
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setStatus("A");
                    return repository.save(existing);
                });
    }

    // 6. ELIMINACIÓN FÍSICA
    public Mono<Void> deletePhysical(String id) {
        log.info("Acción: Eliminación Física - ID: {}", id);
        return repository.deleteById(id);
    }
}