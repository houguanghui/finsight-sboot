// src/main/java/org/finance/controller/StockBalanceSheetController.java
package org.finsight.sboot.controller;

import lombok.RequiredArgsConstructor;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.dto.FinancialRatioDTO;
import org.finsight.sboot.entity.StockBalanceSheet;
import org.finsight.sboot.service.StockBalanceSheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/balance-sheet")
public class StockBalanceSheetController {

    private final StockBalanceSheetService balanceSheetService;

    // 按证券代码和报告日期范围查询
    @GetMapping("/secucode/{secucode}/date-range")
    public ResponseEntity<ApiResponse<Page<StockBalanceSheet>>> getBySecucodeAndDateRange(
            @PathVariable String secucode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("reportDate").descending());
        Page<StockBalanceSheet> result = balanceSheetService.findBySecucodeAndReportDateRange(secucode, startDate, endDate, pageable);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}