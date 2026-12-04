package com.pshs.be.service;

import com.pshs.be.common.ApiException; // 에러 처리를 위한 공통 예외 클래스
import com.pshs.be.common.ErrorStatus; // 에러 응답 코드가 담긴 enum
import com.pshs.be.domain.Report; // 신고 엔티티
import com.pshs.be.domain.ReportImage; // 신고 이미지 엔티티
import com.pshs.be.dto.report.ReportDetailResponse; // 응답으로 나갈 DTO
import com.pshs.be.repository.ReportImageRepository; // 이미지 DB 조회용 리포지토리
import com.pshs.be.repository.ReportRepository; // 신고 DB 조회용 리포지토리
import lombok.RequiredArgsConstructor; // final 필드 생성자 자동 생성
import org.springframework.stereotype.Service; // Spring의 Service 레이어 표시
import org.springframework.transaction.annotation.Transactional; // 트랜잭션 관리

import java.util.List;

@Service // 이 클래스를 Spring의 Service 빈으로 등록합니다.
@RequiredArgsConstructor // final이 붙은 리포지토리들을 자동으로 주입(생성자 주입)받습니다.
@Transactional(readOnly = true) // 데이터 조회용이므로 읽기 전용 트랜잭션을 적용해 성능을 높입니다.
public class ReportService {

    private final ReportRepository reportRepository; // 신고 테이블 접근용 리포지토리
    private final ReportImageRepository reportImageRepository; // 신고 이미지 테이블 접근용 리포지토리

    // 신고 상세 정보를 조회하는 비즈니스 로직 메서드
    public ReportDetailResponse getReportDetail(Integer reportId) {
        // 1. reportId로 DB에서 신고 정보를 찾고, 없으면 404 REPORT_NOT_FOUND 에러를 던집니다.
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ApiException(ErrorStatus.REPORT_NOT_FOUND));

        // 2. 해당 신고에 포함된 이미지 목록을 DB에서 조회합니다.
        List<ReportImage> images = reportImageRepository.findByReport(report);

        // 3. ReportImage 엔티티 리스트에서 이미지 URL(String)만 추출하여 리스트로 만듭니다.
        List<String> imageUrls = images.stream()
                .map(ReportImage::getImageUrl)
                .toList();

        // 4. 조회한 신고 엔티티와 이미지 URL 리스트를 DTO로 변환하여 최종 반환합니다.
        return ReportDetailResponse.from(report, imageUrls);
    }
}