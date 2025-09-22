package org.finsight.sboot.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.finsight.sboot.dto.DatanodeDTO;
import org.finsight.sboot.dto.ReturndataDTO;
import org.finsight.sboot.dto.WdnodeDTO;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.entity.StatisticsFactdata;
import org.finsight.sboot.entity.StatisticsWdnodes;
import org.finsight.sboot.service.StatsAnalysisService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
@Validated
@Slf4j
public class StatsAnalysisController {
    public final StatsAnalysisService statsAnalysisService;

    @GetMapping("{salesMetric}")
    public ApiResponse<ReturndataDTO<DatanodeDTO<StatisticsFactdata>, WdnodeDTO<StatisticsWdnodes>>> findGDPFactDataByTypeAndTimeBetween(
            @PathVariable String salesMetric,
            @RequestParam String startTime,
            @RequestParam String endTime) {

        ReturndataDTO<DatanodeDTO<StatisticsFactdata>, WdnodeDTO<StatisticsWdnodes>> returndataDTO =
                statsAnalysisService.findGDPFactDataByTypeAndTimeBetween(salesMetric, startTime, endTime);

        return ApiResponse.success(returndataDTO);
    }
}
