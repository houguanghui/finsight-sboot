// ProfitAnalysisController.java
package org.finsight.sboot.controller;

import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.dto.GrowthAnalysisDTO;
import org.finsight.sboot.dto.ProfitAnalysisDTO;
import org.finsight.sboot.dto.ProfitabilityAnalysisDTO;
import org.finsight.sboot.service.ProfitAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profit-analysis")
@RequiredArgsConstructor
public class ProfitAnalysisController {

    private final ProfitAnalysisService profitAnalysisService;

    /**
     * 获取股票利润表历史数据
     */
    @GetMapping("/history/{secucode}")
    public ApiResponse<List<ProfitAnalysisDTO>> getProfitHistory(
            @PathVariable String secucode) {
        List<ProfitAnalysisDTO> result = profitAnalysisService.getProfitHistory(secucode);
        return ApiResponse.success(result);
    }

    /**
     * 增长趋势分析
     */
    @GetMapping("/growth/{secucode}")
    public ApiResponse<List<GrowthAnalysisDTO>> analyzeGrowthTrend(
            @PathVariable String secucode,
            @RequestParam(defaultValue = "5") Integer years) {
        List<GrowthAnalysisDTO> result = profitAnalysisService.analyzeGrowthTrend(secucode, years);
        return ApiResponse.success(result);
    }

    /**
     * 综合盈利能力分析
     */
    @GetMapping("/profitability/{secucode}")
    public ApiResponse<ProfitabilityAnalysisDTO> analyzeProfitability(
            @PathVariable String secucode) {
        ProfitabilityAnalysisDTO result = profitAnalysisService.analyzeProfitability(secucode);
        if (result == null) {
            return ApiResponse.error(ApiResponse.NOT_FOUND, "未找到相关数据");
        }
        return ApiResponse.success(result);
    }
}