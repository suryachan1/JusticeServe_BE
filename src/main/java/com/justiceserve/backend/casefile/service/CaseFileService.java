package com.justiceserve.backend.casefile.service;

import com.justiceserve.backend.casefile.dto.CaseRequestDto;
import com.justiceserve.backend.casefile.dto.CaseResponseDto;
import com.justiceserve.backend.casefile.dto.CaseStatusUpdateDto;
import com.justiceserve.backend.casefile.entity.CaseFile;
import com.justiceserve.backend.casefile.repository.CaseFileRepository;
import com.justiceserve.backend.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CaseFileService {

    private final CaseFileRepository caseFileRepository;

    public CaseFileService(CaseFileRepository caseFileRepository) {
        this.caseFileRepository = caseFileRepository;
    }

    public CaseResponseDto createCase(CaseRequestDto dto) {
        CaseFile caseFile = new CaseFile();
        caseFile.setCitizenId(dto.getCitizenId());
        caseFile.setLawyerId(dto.getLawyerId());
        caseFile.setTitle(dto.getTitle());
        caseFile.setDescription(dto.getDescription());
        caseFile.setFiledDate(dto.getFiledDate());
        caseFile.setStatus(dto.getStatus());

        CaseFile saved = caseFileRepository.save(caseFile);
        return mapToResponse(saved);
    }

    public List<CaseResponseDto> getAllCases() {
        return caseFileRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CaseResponseDto getCaseById(Long caseId) {
        CaseFile caseFile = caseFileRepository.findById(caseId)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id: " + caseId));

        return mapToResponse(caseFile);
    }

    public CaseResponseDto updateCase(Long caseId, CaseRequestDto dto) {
        CaseFile caseFile = caseFileRepository.findById(caseId)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id: " + caseId));

        caseFile.setCitizenId(dto.getCitizenId());
        caseFile.setLawyerId(dto.getLawyerId());
        caseFile.setTitle(dto.getTitle());
        caseFile.setDescription(dto.getDescription());
        caseFile.setFiledDate(dto.getFiledDate());
        caseFile.setStatus(dto.getStatus());

        CaseFile updated = caseFileRepository.save(caseFile);
        return mapToResponse(updated);
    }

    public void deleteCase(Long caseId) {
        CaseFile caseFile = caseFileRepository.findById(caseId)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id: " + caseId));

        caseFileRepository.delete(caseFile);
    }

    public List<CaseResponseDto> getCasesByCitizenId(Long citizenId) {
        return caseFileRepository.findByCitizenId(citizenId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CaseResponseDto> getCasesByLawyerId(Long lawyerId) {
        return caseFileRepository.findByLawyerId(lawyerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CaseResponseDto updateCaseStatus(Long caseId, CaseStatusUpdateDto dto) {
        CaseFile caseFile = caseFileRepository.findById(caseId)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id: " + caseId));

        caseFile.setStatus(dto.getStatus());
        CaseFile updated = caseFileRepository.save(caseFile);

        return mapToResponse(updated);
    }

    private CaseResponseDto mapToResponse(CaseFile caseFile) {
        CaseResponseDto dto = new CaseResponseDto();
        dto.setCaseId(caseFile.getCaseId());
        dto.setCitizenId(caseFile.getCitizenId());
        dto.setLawyerId(caseFile.getLawyerId());
        dto.setTitle(caseFile.getTitle());
        dto.setDescription(caseFile.getDescription());
        dto.setFiledDate(caseFile.getFiledDate());
        dto.setStatus(caseFile.getStatus());
        return dto;
    }
}
