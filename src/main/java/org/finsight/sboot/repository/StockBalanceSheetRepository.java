package org.finsight.sboot.repository;

import org.finsight.sboot.entity.StockBalanceSheet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface StockBalanceSheetRepository extends JpaRepository<StockBalanceSheet, Long>, JpaSpecificationExecutor<StockBalanceSheet> {

    // 按证券代码和报告日期范围查询
    Page<StockBalanceSheet> findBySecucodeAndReportDateBetween(String secucode, LocalDate startDate, LocalDate endDate, Pageable pageable);
}