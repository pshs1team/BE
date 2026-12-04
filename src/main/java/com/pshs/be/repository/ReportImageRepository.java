package com.pshs.be.repository;

import com.pshs.be.domain.Report; // Report 엔티티 클래스
import com.pshs.be.domain.ReportImage; // ReportImage 엔티티 클래스
import org.springframework.data.jpa.repository.JpaRepository; // JPA 인터페이스
import java.util.List; // List 컬렉션

// ReportImage DB 접근용 인터페이스
public interface ReportImageRepository extends JpaRepository<ReportImage, Integer> {
    // 특정 신고에 속한 이미지 목록 조회 메서드
    List<ReportImage> findByReport(Report report);
}