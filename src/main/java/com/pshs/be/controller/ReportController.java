
package com.pshs.be.controller;

import java.util.List;

import com.pshs.be.common.ApiResponse;
import com.pshs.be.common.SuccessStatus;
import com.pshs.be.dto.report.ReportDetailResponse;
import com.pshs.be.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Report", description = "신고 관련 학생 API")
public class ReportController {

    private final ReportService reportService;

    // 신고 등록 API
    @PostMapping(value = "/reports", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> createReport(
            @RequestParam String building,
            @RequestParam String floor,
            @RequestParam String place,
            @RequestParam String facility,
            @RequestParam String content,
            @RequestParam(required = false) List<MultipartFile> images
    ) {
        return ResponseEntity.status(201)
                .body("신고가 등록되었습니다.");
    }

    // 신고 상세 정보 조회 API
    @GetMapping("/reports/{reportId}")
    @Operation(
            summary = "신고 상세 정보 조회",
            description = "특정 신고의 상세 정보를 조회합니다."
    )
    public ApiResponse<ReportDetailResponse> getReportDetail(
            @PathVariable Integer reportId
    ) {
        ReportDetailResponse response =
                reportService.getReportDetail(reportId);

        return ApiResponse.ok(SuccessStatus.REPORT_STATUS_CHANGED, response);
    }
}
