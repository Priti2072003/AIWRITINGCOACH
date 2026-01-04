package com.aiwritingcoach.service;



import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

import org.springframework.stereotype.Service;

@Service
public class WritingService {

 public String analyzeText(String text) throws IOException, InterruptedException {

    ProcessBuilder pb = new ProcessBuilder(
            "ai_module_python/venv/Scripts/python.exe",
            "ai_module_python/ai_integration.py",
            text
    );

    pb.directory(new File(System.getProperty("user.dir")));
    pb.redirectErrorStream(true);

    Process process = pb.start();

    BufferedReader reader = new BufferedReader(
            new InputStreamReader(process.getInputStream())
    );

    StringBuilder output = new StringBuilder();
    String line;
    String jsonResult = null;

    while ((line = reader.readLine()) != null) {
        output.append(line);
        // Capture JSON line
        if (line.trim().startsWith("{")) {
            jsonResult = line;
        }
    }

    process.waitFor();

    // Return JSON if found, otherwise error JSON
    if (jsonResult != null) {
        return jsonResult;
    }

    return "{\"error\":\"Python script did not return valid JSON\"}";
}

}
 


