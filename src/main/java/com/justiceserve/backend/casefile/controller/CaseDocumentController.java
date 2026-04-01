package com.justiceserve.backend.casefile.controller;

import com.justiceserve.backend.casefile.dto.CaseDocumentRequestDto;
import com.justiceserve.backend.casefile.dto.CaseDocumentResponseDto;
import com.justiceserve.backend.casefile.dto.CaseDocumentVerificationStatusDto;
import com.justiceserve.backend.casefile.service.CaseDocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CaseDocumentController {

    private final CaseDocumentService caseDocumentService;

    public CaseDocumentController(CaseDocumentService caseDocumentService) {
        this.caseDocumentService = caseDocumentService;
    }

    @PostMapping("/cases/{caseId}/documents")
    public ResponseEntity<CaseDocumentResponseDto> addDocumentToCase(@PathVariable Long caseId,
                                                                     @RequestBody CaseDocumentRequestDto dto) {
        return new ResponseEntity<>(caseDocumentService.addDocumentToCase(caseId, dto), HttpStatus.CREATED);
    }

    @GetMapping("/cases/{caseId}/documents")
    public ResponseEntity<List<CaseDocumentResponseDto>> getDocumentsByCaseId(@PathVariable Long caseId) {
        return ResponseEntity.ok(caseDocumentService.getDocumentsByCaseId(caseId));
    }

    @PutMapping("/case-documents/{documentId}/verification-status")
    public ResponseEntity<CaseDocumentResponseDto> updateVerificationStatus(
            @PathVariable Long documentId,
            @RequestBody CaseDocumentVerificationStatusDto dto) {
        return ResponseEntity.ok(caseDocumentService.updateVerificationStatus(documentId, dto));
    }
}
