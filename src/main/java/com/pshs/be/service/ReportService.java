
package com.pshs.be.service;

import com.pshs.be.domain.Report;
import com.pshs.be.domain.ReportImage;
import com.pshs.be.domain.User;
import com.pshs.be.dto.ReportCreateRequest;
import com.pshs.be.dto.ReportCreateResponse;
import com.pshs.be.repository.ReportRepository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;
    private final EntityManager entityManager;

    private final Path uploadDir = Path.of("uploads").toAbsolutePath();

    @Transactional
    public ReportCreateResponse createReport(ReportCreateRequest request) {

        // 첨부된 사진 확인
        List<MultipartFile> images = request.getImages() == null
                ? List.of()
                : request.getImages().stream()
                    .filter(image -> image != null && !image.isEmpty())
                    .toList();

        // 사진은 최대 5장
        if (images.size() > 5) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "사진은 최대 5장까지 가능합니다."
            );
        }

        // 사진 형식 및 용량 확인
        for (MultipartFile image : images) {
            String type = image.getContentType();

            if (!"image/jpeg".equals(type) && !"image/png".equals(type)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "JPG 또는 PNG 파일만 가능합니다."
                );
            }

            if (image.getSize() > 5 * 1024 * 1024) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "사진은 한 장당 5MB 이하여야 합니다."
                );
            }
        }

        // 개발 단계에서는 userId를 1로 고정
        User user = entityManager.find(User.class, 1);

        if (user == null) {
            throw new IllegalStateException("DB에 userId=1인 사용자가 없습니다.");
        }

        // 신고 정보 저장
        Report report = new Report(
                user,
                request.getLocation(),
                request.getFacility(),
                request.getContent()
        );

        reportRepository.save(report);

        List<Path> savedFiles = new ArrayList<>();

        try {
            if (!images.isEmpty()) {
                Files.createDirectories(uploadDir);
            }

            // 사진 파일과 경로 저장
            for (MultipartFile image : images) {

                String type = image.getContentType();
                String extension = "image/png".equals(type) ? ".png" : ".jpg";

                String fileName = UUID.randomUUID() + extension;
                Path filePath = uploadDir.resolve(fileName);

                image.transferTo(filePath);
                savedFiles.add(filePath);

                ReportImage reportImage = new ReportImage(
                        report,
                        "uploads/" + fileName
                );

                entityManager.persist(reportImage);
            }

        } catch (IOException | RuntimeException e) {

            // 저장에 실패하면 이미 저장한 파일 삭제
            for (Path path : savedFiles) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                }
            }

            throw new RuntimeException("신고 또는 사진 저장에 실패했습니다.", e);
        }

        return new ReportCreateResponse(report);
    }
}
