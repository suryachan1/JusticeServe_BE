package com.justiceserve.backend.casefile.repository;

import com.justiceserve.backend.casefile.entity.CaseDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CaseDocumentRepository extends JpaRepository<CaseDocument, Long> {
    List<CaseDocument> findByCaseFileCaseId(Long caseId);
}
