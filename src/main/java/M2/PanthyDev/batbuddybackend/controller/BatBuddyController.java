package M2.PanthyDev.batbuddybackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batbuddy")
public class BatBuddyController {

    @PostMapping("/data")
    public ResponseEntity<String> receiveBatBuddyData(@RequestBody String payload) {
        System.out.println("Received payload: " + payload);
        return ResponseEntity.ok("Payload received successfully!");
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
