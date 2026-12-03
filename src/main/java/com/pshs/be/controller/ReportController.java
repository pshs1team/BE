
package com.pshs.be.controller;

import com.pshs.be.dto.ReportCreateRequest;
import com.pshs.be.dto.ReportCreateResponse;
import com.pshs.be.service.ReportService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ReportCreateResponse> createReport(
            @Valid @ModelAttribute ReportCreateRequest request) {

        ReportCreateResponse response =
                reportService.createReport(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
