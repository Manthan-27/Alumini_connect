package com.example.alumini_proj.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.alumini_proj.api.dto.AlumniResponse;
import com.example.alumini_proj.api.dto.ApiResponse;
import com.example.alumini_proj.api.dto.SearchRequest;
import com.example.alumini_proj.domain.model.Alumni;
import com.example.alumini_proj.domain.service.AlumniService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alumni")   // Base path
public class AlumniController {

    @Autowired
    private AlumniService alumniService;

    // POST /api/alumni/search
    @PostMapping("/search")
    public ApiResponse<List<AlumniResponse>> searchAlumni(@Valid @RequestBody SearchRequest request) {
        List<AlumniResponse> result = alumniService.searchAndSavePlaceholder(request);
        return ApiResponse.success(result);
    }

    // GET /api/alumni/all
    @GetMapping("/all")
    public ApiResponse<List<AlumniResponse>> getAllAlumni() {
        List<AlumniResponse> result = alumniService.getAll();
        return ApiResponse.success(result);
    }

    @PostMapping
    public ApiResponse<Alumni> createAlumni(@Valid @RequestBody Alumni alumni) {
        Alumni savedAlumni = alumniService.save(alumni);
        return ApiResponse.success(savedAlumni);
    }
}
