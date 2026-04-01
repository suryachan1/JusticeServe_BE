package com.justiceserve.backend.report.repository;

import com.justiceserve.backend.report.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByScope(String scope);

}
