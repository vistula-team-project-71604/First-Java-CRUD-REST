package com.vistula.crud_project.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * GET /api/info - basic information about the application.
 * The values come from application.properties. No authentication is required.
 */
@RestController
public class InfoController {

    private final String studentId;
    private final String applicationName;
    private final String version;

    public InfoController(@Value("${app.student-id}") String studentId,
                          @Value("${app.name}") String applicationName,
                          @Value("${app.version}") String version) {
        this.studentId = studentId;
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", studentId);
        info.put("applicationName", applicationName);
        info.put("version", version);
        return info;
    }
}
