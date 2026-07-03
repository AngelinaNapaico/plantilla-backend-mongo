package pe.edu.vallegrande.ms_student_mongo.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import pe.edu.vallegrande.ms_student_mongo.model.Student;
import reactor.core.publisher.Flux;

public interface StudentRepository extends ReactiveMongoRepository<Student, String> {
    Flux<Student> findByStatus(String status);
}