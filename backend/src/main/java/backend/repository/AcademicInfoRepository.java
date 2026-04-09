// Location: src/main/java/com/example/transactiondemo/repository/AcademicInfoRepository.java
package backend.repository;

import backend.model.AcademicInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademicInfoRepository extends JpaRepository<AcademicInfo, Long> {}