// src/main/java/org/finance/dto/FinancialRatioDTO.java
package org.finsight.sboot.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FinancialRatioDTO {
    private LocalDate reportDate;
    private BigDecimal ratioValue;
    private String ratioName;

    public FinancialRatioDTO(LocalDate reportDate, BigDecimal ratioValue, String ratioName) {
        this.reportDate = reportDate;
        this.ratioValue = ratioValue;
        this.ratioName = ratioName;
    }

    public FinancialRatioDTO(Object[] result, String ratioName) {
        this.reportDate = (LocalDate) result[0];
        this.ratioValue = (BigDecimal) result[3]; // 假设ratio在第四个位置
        this.ratioName = ratioName;
    }
}