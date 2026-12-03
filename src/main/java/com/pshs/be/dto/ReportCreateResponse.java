
package com.pshs.be.dto;

import com.pshs.be.domain.Report;
import com.pshs.be.domain.Status;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReportCreateResponse {

    private final Integer reportId;
    private final Status status;
    private final LocalDateTime createdAt;

    public ReportCreateResponse(Report report) {
        this.reportId = report.getReportId();
        this.status = report.getStatus();
        this.createdAt = report.getCreatedAt();
    }
}
