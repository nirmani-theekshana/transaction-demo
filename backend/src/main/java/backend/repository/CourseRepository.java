// Location: src/main/java/com/example/transactiondemo/repository/CourseRepository.java
package backend.repository;

import backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {}