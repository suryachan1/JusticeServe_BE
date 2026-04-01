package com.justiceserve.backend.casefile.controller;

import com.justiceserve.backend.casefile.dto.CaseRequestDto;
import com.justiceserve.backend.casefile.dto.CaseResponseDto;
import com.justiceserve.backend.casefile.dto.CaseStatusUpdateDto;
import com.justiceserve.backend.casefile.service.CaseFileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin(origins = "*")
public class CaseFileController {

    private final CaseFileService caseFileService;

    public CaseFileController(CaseFileService caseFileService) {
        this.caseFileService = caseFileService;
    }

    @PostMapping
    public ResponseEntity<CaseResponseDto> createCase(@RequestBody CaseRequestDto dto) {
        return new ResponseEntity<>(caseFileService.createCase(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CaseResponseDto>> getAllCases() {
        return ResponseEntity.ok(caseFileService.getAllCases());
    }

    @GetMapping("/{caseId}")
    public ResponseEntity<CaseResponseDto> getCaseById(@PathVariable Long caseId) {
        return ResponseEntity.ok(caseFileService.getCaseById(caseId));
    }

    @PutMapping("/{caseId}")
    public ResponseEntity<CaseResponseDto> updateCase(@PathVariable Long caseId,
                                                      @RequestBody CaseRequestDto dto) {
        return ResponseEntity.ok(caseFileService.updateCase(caseId, dto));
    }

    @DeleteMapping("/{caseId}")
    public ResponseEntity<String> deleteCase(@PathVariable Long caseId) {
        caseFileService.deleteCase(caseId);
        return ResponseEntity.ok("Case deleted successfully");
    }

    @GetMapping("/citizen/{citizenId}")
    public ResponseEntity<List<CaseResponseDto>> getCasesByCitizenId(@PathVariable Long citizenId) {
        return ResponseEntity.ok(caseFileService.getCasesByCitizenId(citizenId));
    }

    @GetMapping("/lawyer/{lawyerId}")
    public ResponseEntity<List<CaseResponseDto>> getCasesByLawyerId(@PathVariable Long lawyerId) {
        return ResponseEntity.ok(caseFileService.getCasesByLawyerId(lawyerId));
    }

    @PutMapping("/{caseId}/status")
    public ResponseEntity<CaseResponseDto> updateCaseStatus(@PathVariable Long caseId,
                                                            @RequestBody CaseStatusUpdateDto dto) {
        return ResponseEntity.ok(caseFileService.updateCaseStatus(caseId, dto));
    }
}
