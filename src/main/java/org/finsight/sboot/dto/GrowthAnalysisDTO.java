package org.finsight.sboot.dto;

import lombok.Data;

import java.math.BigDecimal;

// GrowthAnalysisDTO.java
@Data
public class GrowthAnalysisDTO {
    private String secucode;
    private Integer year;
    private BigDecimal revenueGrowth;
    private BigDecimal profitGrowth;
    private BigDecimal marginTrend;
}