package com.pshs.be.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
public class ReportCreateRequest {

    @NotBlank
    private String location;

    @NotBlank
    private String facility;

    @NotBlank
    private String content;

    private List<MultipartFile> images;
}