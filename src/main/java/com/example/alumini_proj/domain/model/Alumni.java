package com.example.alumini_proj.domain.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "alumni")

public class Alumni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "role_name", nullable = false, length = 255)
    private String currentRole;


    @Column(nullable = false, length = 255)
    private String university;

    @Column(length = 255)
    private String location;

    @Column(length = 255)
    private String linkedinHeadline;

    @Column
    private Integer passoutYear;

    @Column(nullable = false)
    private Instant createdAt;

    // Public no-args constructor required by JPA
    public Alumni() {}

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCurrentRole() {
        return currentRole;
    }
    public void setCurrentRole(String currentRole) {
        this.currentRole = currentRole;
    }

    public String getUniversity() {
        return university;
    }
    public void setUniversity(String university) {
        this.university = university;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getLinkedinHeadline() {
        return linkedinHeadline;
    }
    public void setLinkedinHeadline(String linkedinHeadline) {
        this.linkedinHeadline = linkedinHeadline;
    }

    public Integer getPassoutYear() {
        return passoutYear;
    }
    public void setPassoutYear(Integer passoutYear) {
        this.passoutYear = passoutYear;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

