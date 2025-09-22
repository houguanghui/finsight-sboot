package org.finsight.sboot.service;

import lombok.RequiredArgsConstructor;
import org.finsight.sboot.entity.StockDaily;
import org.finsight.sboot.repository.StockDailyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StockDailyService {

    private final StockDailyRepository stockDailyRepository;

    // 不分页查询：按股票代码和日期范围
    public List<StockDaily> findByCodeAndDateRange(String code, LocalDate startDate, LocalDate endDate) {
        return stockDailyRepository.findByCodeAndDateBetween(code, startDate, endDate);
    }

    // 不分页查询：按股票代码、复权标志和日期范围
    public List<StockDaily> findByCodeAndAdjustflagAndDateRange(String code, String adjustflag, LocalDate startDate, LocalDate endDate) {
        return stockDailyRepository.findByCodeAndAdjustflagAndDateBetween(code, adjustflag, startDate, endDate);
    }
}