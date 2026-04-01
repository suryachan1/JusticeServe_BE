package com.justiceserve.backend.report.service;

import com.justiceserve.backend.common.exception.ResourceNotFoundException;
import com.justiceserve.backend.report.dto.ReportRequestDto;
import com.justiceserve.backend.report.dto.ReportResponseDto;
import com.justiceserve.backend.report.entity.Report;
import com.justiceserve.backend.report.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public ReportResponseDto createReport(ReportRequestDto dto) {
        Report report = new Report();
        report.setScope(dto.getScope());
        report.setMetrics(dto.getMetrics());
        report.setGeneratedDate(dto.getGeneratedDate());

        Report saved = reportRepository.save(report);
        return mapToResponse(saved);
    }

    public List<ReportResponseDto> getAllReports() {
        return reportRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ReportResponseDto getReportById(Long reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Report not found with id: " + reportId));

        return mapToResponse(report);
    }

    public List<ReportResponseDto> getReportsByScope(String scope) {
        return reportRepository.findByScope(scope)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReportResponseDto mapToResponse(Report report) {
        ReportResponseDto dto = new ReportResponseDto();
        dto.setReportId(report.getReportId());
        dto.setScope(report.getScope());
        dto.setMetrics(report.getMetrics());
        dto.setGeneratedDate(report.getGeneratedDate());
        return dto;
    }
}
