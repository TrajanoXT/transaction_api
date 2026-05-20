package com.vinicius.transaction_api.business.service;

import com.vinicius.transaction_api.controller.dtos.TransactionRequestDto;
import com.vinicius.transaction_api.infrastructure.exceptions.UnprocessableEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionService {
    private final List<TransactionRequestDto> listTransactions=new ArrayList<>();

    public void addTransaction(TransactionRequestDto dto) {
        log.info("Starting the transaction recording process");
        if(dto.dateTime().isAfter(OffsetDateTime.now())){
            log.error("Date and time are later than the current date and time.");
            throw new UnprocessableEntity("date and time are later than the current date and time");
        }
        if (dto.valor()<0){
            log.error("Value less than zero");
            throw new UnprocessableEntity("Invalid value");
        }
        log.info("Transactions added successfully.");
        listTransactions.add(dto);
    }

    public void clearTransactions(){
        log.info("Transaction deletion process initiated.");
        listTransactions.clear();
        log.info("Transactions successfully deleted.");
    }
    public List<TransactionRequestDto> searchTransactions(Integer intervalSearch){
        log.info("Looking for transactions");
        OffsetDateTime dateTimeInterval = OffsetDateTime.now().minusSeconds(intervalSearch);
        log.info("Transactions returned successfully.");
        return listTransactions.stream()
                .filter(transactions -> transactions.dateTime()
                        .isAfter(dateTimeInterval)).toList();

    }
}
