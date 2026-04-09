// Location: src/main/java/com/example/transactiondemo/repository/StudentRepository.java
package backend.repository;

import backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
    boolean existsByName(String name);
}