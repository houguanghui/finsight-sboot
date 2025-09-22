// src/main/java/org/finance/service/StockBalanceSheetService.java
package org.finsight.sboot.service;

import lombok.RequiredArgsConstructor;
import org.finsight.sboot.entity.StockBalanceSheet;
import org.finsight.sboot.repository.StockBalanceSheetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StockBalanceSheetService {

    private final StockBalanceSheetRepository balanceSheetRepository;

    // 按证券代码和报告日期范围查询
    public Page<StockBalanceSheet> findBySecucodeAndReportDateRange(String secucode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return balanceSheetRepository.findBySecucodeAndReportDateBetween(secucode, startDate, endDate, pageable);
    }
}