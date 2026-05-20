package com.vinicius.transaction_api.controller.dtos;

import java.time.OffsetDateTime;

public record TransactionRequestDto(Double valor, OffsetDateTime dateTime) {}
