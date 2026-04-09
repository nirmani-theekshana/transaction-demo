// Location: src/main/java/com/example/transactiondemo/controller/EnrollmentController.java
package backend.controller;

import backend.dto.EnrollmentRequest;
import backend.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/enroll")
    public ResponseEntity<Map<String, Object>> enroll(@RequestBody EnrollmentRequest request) {
        try {
            Map<String, Object> result = enrollmentService.enrollStudent(request);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Transaction failed. All changes rolled back.", "reason", e.getMessage()));
        }
    }

    @GetMapping("/data")
    public ResponseEntity<Map<String, Object>> getAllData() {
        return ResponseEntity.ok(enrollmentService.getAllData());
    }
}