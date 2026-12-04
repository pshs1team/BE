package com.pshs.be.dto.report;

import com.pshs.be.domain.Report; // Report 엔티티
import java.time.LocalDateTime; // 날짜 시간
import java.util.List; // List 컬렉션

// 신고 상세 조회 응답 DTO
public record ReportDetailResponse(
        Integer reportId,
        String title,
        String content,
        String location,
        List<String> imageUrls,
        String reporterName,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ReportDetailResponse from(Report report, List<String> imageUrls) {
        return new ReportDetailResponse(
                report.getReportId(),
                report.getFacility() + " 고장",
                report.getContent(),
                report.getLocation(),
                imageUrls,
                report.getUser().getName(),
                report.getStatus().name(),
                report.getCreatedAt(),
                report.getUpdatedAt()
        );
    }
}