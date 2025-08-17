package com.example.alumini_proj.domain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.alumini_proj.api.dto.AlumniResponse;
import com.example.alumini_proj.api.dto.SearchRequest;
import com.example.alumini_proj.domain.model.Alumni;
import com.example.alumini_proj.domain.repository.AlumniRepository;

@Service
public class AlumniService {
    @Autowired
    private  AlumniRepository alumniRepository;

    // Constructor injection ensures dependency is provided by Spring
    public AlumniService(AlumniRepository alumniRepository) {
        this.alumniRepository = alumniRepository;
    }

    /**
     * Fetch all alumni from DB and map to DTOs (AlumniResponse).
     * This is what the controller layer will call when the API endpoint is hit.
     */
    public List<AlumniResponse> getAll() {
        List<Alumni> alumniList = alumniRepository.findAll();

        // Map each Alumni entity into AlumniResponse DTO
        return alumniList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Placeholder method for searching alumni via external tool (PhantomBuster).
     * For now, it just returns an empty list until that integration is added.
     */
    public List<AlumniResponse> searchAndSavePlaceholder(SearchRequest request) {
        return List.of(); // nothing yet
    }

    /**
     * Utility method to convert Alumni entity into AlumniResponse DTO.
     * Keeps mapping logic in one place → avoids repetition.
     */
    private AlumniResponse mapToResponse(Alumni alumni) {
        AlumniResponse response = new AlumniResponse();
        response.setName(alumni.getName());
        response.setCurrentRole(alumni.getCurrentRole());
        response.setUniversity(alumni.getUniversity());
        response.setLocation(alumni.getLocation());
        response.setLinkedinHeadline(alumni.getLinkedinHeadline());
        response.setPassoutYear(alumni.getPassoutYear());
        return response;
    }

    public Alumni save(Alumni alumni) {
        return alumniRepository.save(alumni);
    }
}
