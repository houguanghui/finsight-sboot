package org.finsight.sboot.controller;

import org.finsight.sboot.dto.request.CashFlowCompareRequest;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.dto.response.CashFlowHealthResponse;
import org.finsight.sboot.dto.response.CashFlowRatioResponse;
import org.finsight.sboot.dto.response.CashFlowTrendResponse;
import org.finsight.sboot.entity.StockCashFlow;
import org.finsight.sboot.service.CashFlowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cash-flow")
@RequiredArgsConstructor
@Validated
@Slf4j
public class CashFlowController {

    private final CashFlowService cashFlowService;

    @GetMapping("/{secucode}")
    public ResponseEntity<ApiResponse<List<StockCashFlow>>> getCashFlowData(
            @PathVariable String secucode,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        if (startDate == null) {
            startDate = LocalDate.now().minusYears(5);
        }
        if (endDate == null) {
            endDate = LocalDate.now();
        }

        List<StockCashFlow> data = cashFlowService.getCashFlowData(secucode, startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @GetMapping("/{secucode}/trend")
    public ResponseEntity<ApiResponse<CashFlowTrendResponse>> getCashFlowTrend(
            @PathVariable String secucode,
            @RequestParam(defaultValue = "5") int years) {

        if (years < 1 || years > 10) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("年份范围必须在1-10之间"));
        }

        CashFlowTrendResponse trendData = cashFlowService.getCashFlowTrend(secucode, years);
        return ResponseEntity.ok(ApiResponse.success(trendData));
    }

    @PostMapping("/compare")
    public ResponseEntity<ApiResponse<Map<String, Object>>> compareCashFlow(
            @Validated @RequestBody CashFlowCompareRequest request) {

        Map<String, Object> comparisonResult = cashFlowService.compareWithPeers(
                request.getSecucodes().get(0), // 第一个证券代码作为目标公司
                request.getSecucodes().subList(1, request.getSecucodes().size()), // 其余作为同行
                request.getReportDate()
        );

        return ResponseEntity.ok(ApiResponse.success(comparisonResult));
    }

    @GetMapping("/{secucode}/health")
    public ResponseEntity<ApiResponse<CashFlowHealthResponse>> getCashFlowHealth(
            @PathVariable String secucode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate reportDate) {
        Map<String, Object> healthData = cashFlowService.assessCashFlowHealth(secucode, reportDate);

        CashFlowHealthResponse response = new CashFlowHealthResponse();
        response.setScore((Integer) healthData.get("score"));
        response.setHealthLevel((String) healthData.get("healthLevel"));
        response.setWarnings((List<String>) healthData.get("warnings"));

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{secucode}/quality")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCashFlowQuality(
            @PathVariable String secucode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate reportDate) {

        Map<String, Object> quality = cashFlowService.analyzeCashFlowQuality(secucode, reportDate);
        return ResponseEntity.ok(ApiResponse.success(quality));
    }
}