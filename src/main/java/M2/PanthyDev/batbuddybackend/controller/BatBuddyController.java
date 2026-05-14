package M2.PanthyDev.batbuddybackend.controller;

import M2.PanthyDev.batbuddybackend.dto.BatBuddyPayload;
import M2.PanthyDev.batbuddybackend.service.DataSyncService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/batbuddy")
public class BatBuddyController {

    private final DataSyncService dataSyncService;

    public BatBuddyController(DataSyncService dataSyncService) {
        this.dataSyncService = dataSyncService;
    }

    @PostMapping("/data")
    public ResponseEntity<String> receiveBatBuddyData(@RequestBody BatBuddyPayload payload) {
        try {
            dataSyncService.syncData(payload);
            return ResponseEntity.ok("Data synced successfully!");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error syncing data: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
