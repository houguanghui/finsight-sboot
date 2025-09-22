package org.finsight.sboot.service;

import org.finsight.sboot.dto.DatanodeDTO;
import org.finsight.sboot.dto.ReturndataDTO;
import org.finsight.sboot.dto.WdnodeDTO;
import org.finsight.sboot.entity.StatisticsFactdata;
import org.finsight.sboot.entity.StatisticsWdnodes;

public interface StatsAnalysisService {

    ReturndataDTO<DatanodeDTO<StatisticsFactdata>, WdnodeDTO<StatisticsWdnodes>> findGDPFactDataByTypeAndTimeBetween(String type, String startTime, String endTime);
}
