package com.vinicius.transaction_api.business.service;

import com.vinicius.transaction_api.controller.dtos.ResponseDtoStatistics;
import com.vinicius.transaction_api.controller.dtos.TransactionRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StatisticsService {

    public final TransactionService transactionService;

    public ResponseDtoStatistics calculateTransactionStatistics(Integer intervalSearch) {
        log.info("Search for transaction statistics has begun.");
        List<TransactionRequestDto>transactions= transactionService.searchTransactions(intervalSearch);
        if(transactions.isEmpty()){
            return new ResponseDtoStatistics(0L,0.0,0.0,0.0,0.0);
        }

        DoubleSummaryStatistics transactionStatistics = transactions.stream().mapToDouble(TransactionRequestDto::valor).summaryStatistics();
        log.info("Transaction statistics search completed.");

        return new ResponseDtoStatistics(transactionStatistics.getCount(),
                transactionStatistics.getSum(),
                transactionStatistics.getAverage(),
                transactionStatistics.getMin(),
                transactionStatistics.getMax());

    }


}
