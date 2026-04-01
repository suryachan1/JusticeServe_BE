package com.justiceserve.backend.casefile.repository;

import com.justiceserve.backend.casefile.entity.CaseFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CaseFileRepository extends JpaRepository<CaseFile, Long> {
    List<CaseFile> findByCitizenId(Long citizenId);
    List<CaseFile> findByLawyerId(Long lawyerId);
    List<CaseFile> findByStatus(String status);
}
