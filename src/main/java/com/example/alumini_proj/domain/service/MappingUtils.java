package com.example.alumini_proj.domain.service;

import com.example.alumini_proj.domain.model.Alumni;
import com.example.alumini_proj.api.dto.AlumniResponse;

import java.util.List;
import java.util.stream.Collectors;

public class MappingUtils {

    public static AlumniResponse toAlumniResponse(Alumni alumni) {
        if (alumni == null) return null;
        AlumniResponse response = new AlumniResponse();
        response.setName(alumni.getName());
        response.setCurrentRole(alumni.getCurrentRole());
        response.setUniversity(alumni.getUniversity());
        response.setLocation(alumni.getLocation());
        response.setLinkedinHeadline(alumni.getLinkedinHeadline());
        response.setPassoutYear(alumni.getPassoutYear());
        return response;
    }

    public static List<AlumniResponse> toAlumniResponseList(List<Alumni> alumniList) {
        if (alumniList == null) return null;
        return alumniList.stream()
                .map(MappingUtils::toAlumniResponse)
                .collect(Collectors.toList());
    }
}
