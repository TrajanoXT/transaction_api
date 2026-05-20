package com.vinicius.transaction_api.controller.dtos;

public record ResponseDtoStatistics(Long count,
                                    Double sum,
                                    Double avg,
                                    Double min,
                                    Double max) {
}
