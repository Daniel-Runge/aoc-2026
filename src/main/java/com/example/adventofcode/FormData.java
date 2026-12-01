package com.example.adventofcode;

import com.example.adventofcode.validation.NotFileSelected;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public class FormData {
    @NotNull(message = "Day cannot be empty")
    @Min(value = 1, message = "Day must be between 1 and 24")
    @Max(value = 24, message = "Day must be between 1 and 24")
    private Integer day;
    @NotFileSelected(message = "File cannot be empty")
    private MultipartFile file;

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
