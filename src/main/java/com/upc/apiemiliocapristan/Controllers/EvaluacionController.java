package com.upc.apiemiliocapristan.Controllers;

import com.upc.apiemiliocapristan.Dtos.ReportDTO;
import com.upc.apiemiliocapristan.Services.EvaluacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*", exposedHeaders = "Authorization")
@RestController
@RequestMapping("/api")
public class EvaluacionController {
    @Autowired
    private EvaluacionService ejcgEvaluacionService;

    @GetMapping("/promedio")
    @PreAuthorize("hasRole('RRAA')")
    public ResponseEntity<List<ReportDTO>> listCount() {
        List<ReportDTO> result = ejcgEvaluacionService.listCount();
        return ResponseEntity.ok(result);
    }
}
