package org.finsight.sboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.finsight.sboot.entity.StatisticsWds;

import java.util.List;

@AllArgsConstructor
@Data
public class DatanodeDTO<T> {
    private String code;
    private T data;
    private List<StatisticsWds> wds;
}
