package com.jobportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VacancyDTO {
    
    private Long id;
    
    private Long employerId;
    private String companyName;
    
    @NotBlank(message = "Title in Russian is required")
    private String titleRu;
    private String titleKk;
    private String titleEn;
    
    @NotBlank(message = "Description in Russian is required")
    private String descriptionRu;
    private String descriptionKk;
    private String descriptionEn;
    
    @NotNull(message = "Vacancy type is required")
    private String type; // INTERNSHIP, PART_TIME, FULL_TIME, REMOTE
    
    private String location;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String currency;
    private String[] requiredSkills;
    private Integer experienceYears;
    private Boolean isActive;
    private LocalDate deadline;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
