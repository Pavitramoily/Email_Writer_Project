package com.email.writer_app;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class EmailGeneratorController {

    private final EmailGeneratorService emailGeneratorService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest) {
        try {
            String generatedEmail = emailGeneratorService.generateEmailReply(emailRequest);
            return ResponseEntity.ok(generatedEmail);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error generating email: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Email Generator API is running!");
    }
}
