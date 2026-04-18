package com.arth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.arth.entity.IncomeEntity;

public interface IncomeRepository extends JpaRepository<IncomeEntity, Integer> {

	List<IncomeEntity> findByUserId(Integer userId);

	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM incomes WHERE date = CAST(CURRENT_DATE() AS CHAR)", nativeQuery = true)
	Integer getTotalIncomeToday();

	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM incomes WHERE MONTH(date) = MONTH(CURRENT_DATE()) AND YEAR(date) = YEAR(CURRENT_DATE())", nativeQuery = true)
	Integer getTotalIncomeThisMonth();

	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM incomes WHERE YEAR(date) = YEAR(CURRENT_DATE())", nativeQuery = true)
	Integer getTotalIncomeThisYear();

}
