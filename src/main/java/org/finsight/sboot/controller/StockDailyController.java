// src/main/java/org/finance/controller/StockDailyController.java
package org.finsight.sboot.controller;

import lombok.RequiredArgsConstructor;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.entity.StockDaily;
import org.finsight.sboot.service.StockDailyService;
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

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stock-daily")
public class StockDailyController {

    private final StockDailyService stockDailyService;

    // 按股票代码和日期范围查询（不分页）
    @GetMapping("/code/{code}/date-range")
    public ResponseEntity<ApiResponse<List<StockDaily>>> getByCodeAndDateRange(
            @PathVariable String code,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String adjustflag) {

        List<StockDaily> result;
        if (adjustflag != null) {
            result = stockDailyService.findByCodeAndAdjustflagAndDateRange(code, adjustflag, startDate, endDate);
        } else {
            result = stockDailyService.findByCodeAndDateRange(code, startDate, endDate);
        }

        if (result.isEmpty()) {
            return ResponseEntity.ok(ApiResponse.empty());
        }

        return ResponseEntity.ok(ApiResponse.success(result));
    }
}