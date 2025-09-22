package org.finsight.sboot.controller;

import lombok.RequiredArgsConstructor;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.entity.StockMonthly;
import org.finsight.sboot.service.StockMonthlyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stock-monthly")
public class StockMonthlyController {

    private final StockMonthlyService stockMonthlyService;

    // 按股票代码和年月范围查询（不分页）
    @GetMapping("/code/{code}/year-month-range")
    public ResponseEntity<ApiResponse<List<StockMonthly>>> getByCodeAndYearMonthRange(
            @PathVariable String code,
            @RequestParam String startYearMonth,
            @RequestParam String endYearMonth,
            @RequestParam(required = false) String adjustflag) {

        List<StockMonthly> result;
        if (adjustflag != null) {
            result = stockMonthlyService.findByCodeAndAdjustflagAndYearMonthRange(code, adjustflag, startYearMonth, endYearMonth);
        } else {
            result = stockMonthlyService.findByCodeAndYearMonthRange(code, startYearMonth, endYearMonth);
        }

        if (result.isEmpty()) {
            return ResponseEntity.ok(ApiResponse.empty());
        }

        return ResponseEntity.ok(ApiResponse.success(result));
    }
}