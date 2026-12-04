package com.pshs.be.controller;

import com.pshs.be.common.ApiResponse; // 공통 응답 규격 클래스
import com.pshs.be.common.SuccessStatus; // 성공 상태 enum 클래스 (선생님 정의)
import com.pshs.be.dto.report.ReportDetailResponse; // 신고 상세 조회 응답 DTO
import com.pshs.be.service.ReportService; // 비즈니스 로직 처리 서비스
import io.swagger.v3.oas.annotations.Operation; // Swagger 설명용 어노테이션
import io.swagger.v3.oas.annotations.tags.Tag; // Swagger 그룹 태그 어노테이션
import lombok.RequiredArgsConstructor; // final 필드 생성자 자동 생성
import org.springframework.web.bind.annotation.GetMapping; // GET 요청 매핑
import org.springframework.web.bind.annotation.PathVariable; // URL 경로 변수 추출
import org.springframework.web.bind.annotation.RequestMapping; // 기본 URL 경로 설정
import org.springframework.web.bind.annotation.RestController; // REST API 컨트롤러 선언

@RestController // RESTful 컨트롤러 선언 (JSON 형태 응답)
@RequestMapping("/api") // 기본 Base URL 설정 (/api)
@RequiredArgsConstructor // final로 선언된 ReportService 주입용 생성자 생성
@Tag(name = "Report", description = "신고 관련 학생 API") // Swagger 분류 태그 설정
public class ReportController {

    private final ReportService reportService; // 비즈니스 로직을 담당하는 서비스 주입

    // 신고 상세 정보를 조회하는 GET API
    @GetMapping("/reports/{reportId}") // GET /api/reports/{reportId} 경로 매핑
    @Operation(summary = "신고 상세 정보 조회", description = "특정 신고의 상세 정보를 조회합니다.") // Swagger 메서드 설명
    public ApiResponse<ReportDetailResponse> getReportDetail(@PathVariable Integer reportId) { // URL 매개변수를 integer로 전달받음
        // 서비스 메서드를 호출하여 상세 정보 DTO 받아오기
        ReportDetailResponse response = reportService.getReportDetail(reportId);

        // 선생님의 ApiResponse.ok() 메서드와 SuccessStatus를 사용하여 200 OK 응답 반환
        return ApiResponse.ok(SuccessStatus.REPORT_STATUS_CHANGED, response);
    }
}