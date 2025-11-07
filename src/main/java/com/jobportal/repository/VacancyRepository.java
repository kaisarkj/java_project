package com.jobportal.repository;

import com.jobportal.model.Vacancy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy, Long> {
    
    Page<Vacancy> findByIsActiveTrue(Pageable pageable);
    
    Page<Vacancy> findByEmployerId(Long employerId, Pageable pageable);
    
    Page<Vacancy> findByType(Vacancy.VacancyType type, Pageable pageable);
    
    @Query("SELECT v FROM Vacancy v WHERE v.isActive = true AND " +
           "(LOWER(v.titleRu) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.titleKk) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.titleEn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(v.descriptionRu) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Vacancy> searchVacancies(@Param("keyword") String keyword, Pageable pageable);
    
    List<Vacancy> findByIsActiveTrueOrderByCreatedAtDesc();
}
