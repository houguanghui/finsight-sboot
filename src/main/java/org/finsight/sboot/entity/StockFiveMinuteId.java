// src/main/java/org/finance/entity/StockMinuteId.java
package org.finsight.sboot.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Data
@Embeddable
@EqualsAndHashCode
public class StockFiveMinuteId implements Serializable {
    private Long time;
    private String code;
}