package org.finsight.sboot.repository;

import org.finsight.sboot.entity.StockCashFlow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CashFlowRepository extends JpaRepository<StockCashFlow, Long> {

    // 根据证券代码和时间范围查询
    List<StockCashFlow> findBySecucodeAndReportDateBetweenOrderByReportDateDesc(
            String secucode, LocalDate startDate, LocalDate endDate);

    // 根据证券代码和报告日期查询
    Optional<StockCashFlow> findBySecucodeAndReportDate(String secucode, LocalDate reportDate);

    // 获取多家公司同一报告期数据
    @Query("SELECT c FROM StockCashFlow c WHERE c.secucode IN :secucodes AND c.reportDate = :reportDate")
    List<StockCashFlow> findBySecucodesAndReportDate(
            @Param("secucodes") List<String> secucodes,
            @Param("reportDate") LocalDate reportDate);

    // 获取年度数据
    @Query("SELECT c FROM StockCashFlow c WHERE c.secucode = :secucode " +
            "AND EXTRACT(YEAR FROM c.reportDate) BETWEEN :startYear AND :endYear " +
            "ORDER BY c.reportDate")
    List<StockCashFlow> findYearlyData(@Param("secucode") String secucode,
                                       @Param("startYear") int startYear,
                                       @Param("endYear") int endYear);
}