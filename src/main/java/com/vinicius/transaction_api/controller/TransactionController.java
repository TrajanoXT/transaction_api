package com.vinicius.transaction_api.controller;

import com.vinicius.transaction_api.business.service.TransactionService;
import com.vinicius.transaction_api.controller.dtos.TransactionRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    @Operation(description = "Endpoint responsible for adding transactions")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",description = "Transaction successfully recorded."),
            @ApiResponse(responseCode = "402",description = "The fields do not meet the transaction requirements."),
            @ApiResponse(responseCode = "400",description = "Error in request"),
            @ApiResponse(responseCode = "500",description = "Server error")
    })
    public ResponseEntity<Void> AddTransaction(@RequestBody TransactionRequestDto transacaoRequestDto){
        transactionService.addTransaction(transacaoRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @DeleteMapping
    @Operation(description = "Endpoint responsible for deleting transactions")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",description = "Transactions successfully deleted."),
            @ApiResponse(responseCode = "400",description = "Error in request"),
            @ApiResponse(responseCode = "500",description = "Server error")
    })
    public ResponseEntity<Void> deleteTransaction(){
        transactionService.clearTransactions();
        return ResponseEntity.ok().build();
    }


}
