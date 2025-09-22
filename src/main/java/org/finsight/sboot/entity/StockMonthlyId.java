// src/main/java/org/finance/entity/StockMonthlyId.java
package org.finsight.sboot.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;

@Data
@Embeddable
@EqualsAndHashCode
public class StockMonthlyId implements Serializable {
    private String yearMonth;
    private String code;
    private String adjustflag;
}