package com.jobportal.service;

import com.jobportal.dto.VacancyDTO;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.EmployerProfile;
import com.jobportal.model.Vacancy;
import com.jobportal.repository.EmployerProfileRepository;
import com.jobportal.repository.VacancyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VacancyService {

    private final VacancyRepository vacancyRepository;
    private final EmployerProfileRepository employerProfileRepository;

    public Page<VacancyDTO> getAllActiveVacancies(Pageable pageable) {
        return vacancyRepository.findByIsActiveTrue(pageable)
                .map(this::convertToDTO);
    }

    public VacancyDTO getVacancyById(Long id) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacancy not found with id: " + id));
        return convertToDTO(vacancy);
    }

    public Page<VacancyDTO> searchVacancies(String keyword, Pageable pageable) {
        return vacancyRepository.searchVacancies(keyword, pageable)
                .map(this::convertToDTO);
    }

    @Transactional
    public VacancyDTO createVacancy(VacancyDTO vacancyDTO, Long userId) {
        EmployerProfile employer = employerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Employer profile not found"));

        Vacancy vacancy = new Vacancy();
        vacancy.setEmployer(employer);
        vacancy.setTitleRu(vacancyDTO.getTitleRu());
        vacancy.setTitleKk(vacancyDTO.getTitleKk());
        vacancy.setTitleEn(vacancyDTO.getTitleEn());
        vacancy.setDescriptionRu(vacancyDTO.getDescriptionRu());
        vacancy.setDescriptionKk(vacancyDTO.getDescriptionKk());
        vacancy.setDescriptionEn(vacancyDTO.getDescriptionEn());
        vacancy.setType(Vacancy.VacancyType.valueOf(vacancyDTO.getType()));
        vacancy.setLocation(vacancyDTO.getLocation());
        vacancy.setSalaryMin(vacancyDTO.getSalaryMin());
        vacancy.setSalaryMax(vacancyDTO.getSalaryMax());
        vacancy.setCurrency(vacancyDTO.getCurrency());
        vacancy.setRequiredSkills(vacancyDTO.getRequiredSkills());
        vacancy.setExperienceYears(vacancyDTO.getExperienceYears());
        vacancy.setIsActive(true);
        vacancy.setDeadline(vacancyDTO.getDeadline());

        Vacancy savedVacancy = vacancyRepository.save(vacancy);
        return convertToDTO(savedVacancy);
    }

    @Transactional
    public VacancyDTO updateVacancy(Long id, VacancyDTO vacancyDTO, Long userId) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacancy not found"));

        // Check if the user owns this vacancy
        if (!vacancy.getEmployer().getUser().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to update this vacancy");
        }

        vacancy.setTitleRu(vacancyDTO.getTitleRu());
        vacancy.setTitleKk(vacancyDTO.getTitleKk());
        vacancy.setTitleEn(vacancyDTO.getTitleEn());
        vacancy.setDescriptionRu(vacancyDTO.getDescriptionRu());
        vacancy.setDescriptionKk(vacancyDTO.getDescriptionKk());
        vacancy.setDescriptionEn(vacancyDTO.getDescriptionEn());
        vacancy.setType(Vacancy.VacancyType.valueOf(vacancyDTO.getType()));
        vacancy.setLocation(vacancyDTO.getLocation());
        vacancy.setSalaryMin(vacancyDTO.getSalaryMin());
        vacancy.setSalaryMax(vacancyDTO.getSalaryMax());
        vacancy.setCurrency(vacancyDTO.getCurrency());
        vacancy.setRequiredSkills(vacancyDTO.getRequiredSkills());
        vacancy.setExperienceYears(vacancyDTO.getExperienceYears());
        vacancy.setDeadline(vacancyDTO.getDeadline());

        Vacancy updatedVacancy = vacancyRepository.save(vacancy);
        return convertToDTO(updatedVacancy);
    }

    @Transactional
    public void deleteVacancy(Long id, Long userId) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacancy not found"));

        if (!vacancy.getEmployer().getUser().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to delete this vacancy");
        }

        vacancy.setIsActive(false);
        vacancyRepository.save(vacancy);
    }

    public Page<VacancyDTO> getEmployerVacancies(Long userId, Pageable pageable) {
        EmployerProfile employer = employerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Employer profile not found"));

        return vacancyRepository.findByEmployerId(employer.getId(), pageable)
                .map(this::convertToDTO);
    }

    private VacancyDTO convertToDTO(Vacancy vacancy) {
        VacancyDTO dto = new VacancyDTO();
        dto.setId(vacancy.getId());
        dto.setEmployerId(vacancy.getEmployer().getId());
        dto.setCompanyName(vacancy.getEmployer().getCompanyName());
        dto.setTitleRu(vacancy.getTitleRu());
        dto.setTitleKk(vacancy.getTitleKk());
        dto.setTitleEn(vacancy.getTitleEn());
        dto.setDescriptionRu(vacancy.getDescriptionRu());
        dto.setDescriptionKk(vacancy.getDescriptionKk());
        dto.setDescriptionEn(vacancy.getDescriptionEn());
        dto.setType(vacancy.getType().name());
        dto.setLocation(vacancy.getLocation());
        dto.setSalaryMin(vacancy.getSalaryMin());
        dto.setSalaryMax(vacancy.getSalaryMax());
        dto.setCurrency(vacancy.getCurrency());
        dto.setRequiredSkills(vacancy.getRequiredSkills());
        dto.setExperienceYears(vacancy.getExperienceYears());
        dto.setIsActive(vacancy.getIsActive());
        dto.setDeadline(vacancy.getDeadline());
        dto.setCreatedAt(vacancy.getCreatedAt());
        dto.setUpdatedAt(vacancy.getUpdatedAt());
        return dto;
    }
}
