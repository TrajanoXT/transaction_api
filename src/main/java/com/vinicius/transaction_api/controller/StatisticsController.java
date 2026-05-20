package com.vinicius.transaction_api.controller;

import com.vinicius.transaction_api.business.service.StatisticsService;
import com.vinicius.transaction_api.controller.dtos.ResponseDtoStatistics;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/statistic")
@RequiredArgsConstructor
public class StatisticsController {
    private final StatisticsService statisticsService;
    @GetMapping
    @Operation(description = "Endpoint responsible for retrieving transaction statistics.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",description = "Search completed successfully."),
            @ApiResponse(responseCode = "400",description = "Error in statistics search"),
            @ApiResponse(responseCode = "500",description = "Internal server error")
    })
    public ResponseEntity<ResponseDtoStatistics> searchStatistics(
            @RequestParam(value = "intervalSearch",required = false, defaultValue = "60")Integer interval) {

        return ResponseEntity.ok(statisticsService.calculateTransactionStatistics(interval));
    }


}
