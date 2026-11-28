package com.bruno.sistemafinanceiro.dto.responses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record IncomeResponseDTO(
        UUID id,
        BigDecimal amount,
        LocalDate startDate,
        LocalDate endDate
) {
}
