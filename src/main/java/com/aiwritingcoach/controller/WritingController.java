
package com.aiwritingcoach.controller;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aiwritingcoach.service.WritingService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class WritingController {

    private final WritingService writingService;

    // Constructor DI
    public WritingController(WritingService writingService) {
        this.writingService = writingService;
    }

    @PostMapping(
    value = "/analyze",
    consumes = "application/json",
    produces = "application/json"
)
public ResponseEntity<?> analyzeText(@RequestBody Map<String, String> request) throws IOException, Exception {

    String text = request.get("text");

    if (text == null || text.trim().isEmpty()) {
        return ResponseEntity
                .badRequest()
                .body(Collections.singletonMap("error", "Text cannot be empty"));
    }

    return ResponseEntity.ok(writingService.analyzeText(text));
}

}
