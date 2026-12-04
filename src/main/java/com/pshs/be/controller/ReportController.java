package com.pshs.be.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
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
}