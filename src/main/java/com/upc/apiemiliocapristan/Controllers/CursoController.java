package com.upc.apiemiliocapristan.Controllers;

import com.upc.apiemiliocapristan.Services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", allowedHeaders = "*", exposedHeaders = "Authorization")
@RestController
@RequestMapping("/api")
public class CursoController {
    @Autowired
    private CursoService ejcgCursoService;
}
