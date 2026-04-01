package com.justiceserve.backend.report.dto;

import java.time.LocalDate;

public class ReportRequestDto {

    private String scope;
    private String metrics;
    private LocalDate generatedDate;

    public ReportRequestDto() {}

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getMetrics() {
        return metrics;
    }

    public void setMetrics(String metrics) {
        this.metrics = metrics;
    }

    public LocalDate getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDate generatedDate) {
        this.generatedDate = generatedDate;
    }
}
