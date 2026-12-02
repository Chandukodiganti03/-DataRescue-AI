
package com.datarescue.analysis;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quality")
@CrossOrigin(origins = "${APP_CORS_ORIGIN:http://localhost:4200}")
public class ColumnQualityController {

    private final ColumnQualityService columnQualityService;

    public ColumnQualityController(
            ColumnQualityService columnQualityService) {

        this.columnQualityService = columnQualityService;
    }

    @GetMapping("/columns/{datasetId}")
    public List<ColumnQualityResult> analyzeColumns(
            @PathVariable Long datasetId,
            @AuthenticationPrincipal Jwt jwt) {

        return columnQualityService.analyzeColumns(datasetId, jwt);
    }
}
