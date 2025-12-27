package com.example.bookstore.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BookCreateRequest(
        @NotBlank @Size(min = 2, max = 150) String title,
        @NotBlank @Size(min = 2, max = 120) String author,
        @NotBlank @Size(min = 10, max = 17) String isbn,
        @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal price,
        @NotNull @Min(0) Integer stock,
        LocalDate publishedDate
) {}
