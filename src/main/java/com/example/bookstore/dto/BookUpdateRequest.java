package com.example.bookstore.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BookUpdateRequest(
        @NotBlank @Size(min = 2, max = 150) String title,
        @NotBlank @Size(min = 2, max = 120) String author,
        @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal price,
        @NotNull @Min(0) Integer stock,
        LocalDate publishedDate
) {}
