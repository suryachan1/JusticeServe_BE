package com.justiceserve.backend.casefile.service;

import com.justiceserve.backend.casefile.dto.CaseDocumentRequestDto;
import com.justiceserve.backend.casefile.dto.CaseDocumentResponseDto;
import com.justiceserve.backend.casefile.dto.CaseDocumentVerificationStatusDto;
import com.justiceserve.backend.casefile.entity.CaseDocument;
import com.justiceserve.backend.casefile.entity.CaseFile;
import com.justiceserve.backend.casefile.repository.CaseDocumentRepository;
import com.justiceserve.backend.casefile.repository.CaseFileRepository;
import com.justiceserve.backend.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CaseDocumentService {

    private final CaseDocumentRepository caseDocumentRepository;
    private final CaseFileRepository caseFileRepository;

    public CaseDocumentService(CaseDocumentRepository caseDocumentRepository,
                               CaseFileRepository caseFileRepository) {
        this.caseDocumentRepository = caseDocumentRepository;
        this.caseFileRepository = caseFileRepository;
    }

    public CaseDocumentResponseDto addDocumentToCase(Long caseId, CaseDocumentRequestDto dto) {
        CaseFile caseFile = caseFileRepository.findById(caseId)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id: " + caseId));

        CaseDocument document = new CaseDocument();
        document.setCaseFile(caseFile);
        document.setDocType(dto.getDocType());
        document.setFileUri(dto.getFileUri());
        document.setUploadedDate(dto.getUploadedDate());
        document.setVerificationStatus(dto.getVerificationStatus());

        CaseDocument saved = caseDocumentRepository.save(document);
        return mapToResponse(saved);
    }

    public List<CaseDocumentResponseDto> getDocumentsByCaseId(Long caseId) {
        return caseDocumentRepository.findByCaseFileCaseId(caseId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CaseDocumentResponseDto updateVerificationStatus(Long documentId,
                                                            CaseDocumentVerificationStatusDto dto) {
        CaseDocument document = caseDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Case document not found with id: " + documentId));

        document.setVerificationStatus(dto.getVerificationStatus());
        CaseDocument updated = caseDocumentRepository.save(document);

        return mapToResponse(updated);
    }

    private CaseDocumentResponseDto mapToResponse(CaseDocument document) {
        CaseDocumentResponseDto dto = new CaseDocumentResponseDto();
        dto.setDocumentId(document.getDocumentId());
        dto.setCaseId(document.getCaseFile().getCaseId());
        dto.setDocType(document.getDocType());
        dto.setFileUri(document.getFileUri());
        dto.setUploadedDate(document.getUploadedDate());
        dto.setVerificationStatus(document.getVerificationStatus());
        return dto;
    }
}
