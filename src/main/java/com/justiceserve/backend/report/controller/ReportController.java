package com.justiceserve.backend.report.controller;

import com.justiceserve.backend.report.dto.ReportRequestDto;
import com.justiceserve.backend.report.dto.ReportResponseDto;
import com.justiceserve.backend.report.service.ReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // ✅ Create report
    @PostMapping
    public ResponseEntity<ReportResponseDto> createReport(@RequestBody ReportRequestDto dto) {
        return new ResponseEntity<>(reportService.createReport(dto), HttpStatus.CREATED);
    }

    // ✅ Get all reports
    @GetMapping
    public ResponseEntity<List<ReportResponseDto>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    // ✅ Get report by ID
    @GetMapping("/{reportId}")
    public ResponseEntity<ReportResponseDto> getReportById(@PathVariable Long reportId) {
        return ResponseEntity.ok(reportService.getReportById(reportId));
    }

    // ✅ Get reports by scope
    @GetMapping("/scope/{scope}")
    public ResponseEntity<List<ReportResponseDto>> getReportsByScope(@PathVariable String scope) {
        return ResponseEntity.ok(reportService.getReportsByScope(scope));
    }
}