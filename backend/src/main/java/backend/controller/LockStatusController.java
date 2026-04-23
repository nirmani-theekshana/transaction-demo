// Location: src/main/java/com/example/transactiondemo/controller/LockStatusController.java
package backend.controller;

import backend.service.LockCheckService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LockStatusController {

    private final LockCheckService lockCheckService;

    public LockStatusController(LockCheckService lockCheckService) {
        this.lockCheckService = lockCheckService;
    }

    @GetMapping("/lock-status")
    public ResponseEntity<Map<String, Object>> getLockStatus() {
        List<String> lockedTables = lockCheckService.getLockedTables();
        boolean isLocked = !lockedTables.isEmpty();

        Map<String, Object> response = new HashMap<>();
        response.put("locked", isLocked);
        response.put("lockedTables", lockedTables);
        response.put("message",
            lockCheckService.buildLockMessage(lockedTables));

        return ResponseEntity.ok(response);
    }
}