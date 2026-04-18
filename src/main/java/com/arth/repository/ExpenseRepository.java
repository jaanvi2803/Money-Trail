package com.arth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.arth.dto.ExpenseDto;
import com.arth.entity.ExpenseEntity;

public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Integer> {

	@Query(value = " select * from expenses where month(date) = :month and user_id = :userId",nativeQuery = true)
	List<ExpenseEntity> getCurrentMonthExpByUserId(Integer month,Integer userId);

	
	@Query(value = " select sum(amount) from expenses where month(date) = :month and user_id = :userId",nativeQuery = true)
	Integer getCurrentMonthExpAmountByUserId(Integer month,Integer userId);

	@Query(value = " select sum(amount) from expenses where year(date) = :year and user_id = :userId",nativeQuery = true)
	Integer getCurrentYearExpAmountByUserId(Integer year,Integer userId);

	
	@Query(value = "SELECT e.title AS expenseTitle, e.expense_id AS expenseId, e.amount, e.description, e.date, "
			+ "u.first_name AS firstName, s.status_name AS statusName, a.title AS title, v.vendor_name AS vendorName, "
			+ "c.category_name AS categoryName, sc.sub_category_name AS subCategoryName "
			+ "FROM expenses e "
			+ "LEFT JOIN users u ON e.user_id = u.user_id "
			+ "LEFT JOIN status s ON e.status_id = s.status_id "
			+ "LEFT JOIN accounts a ON e.account_id = a.account_id "
			+ "LEFT JOIN vendors v ON e.vendor_id = v.vendor_id "
			+ "LEFT JOIN categories c ON e.category_id = c.category_id "
			+ "LEFT JOIN subcategories sc ON e.subcategory_id = sc.sub_category_id", nativeQuery = true)
	List<ExpenseDto> getAllExpenses();
	

	@Query(value = " select sum(amount),month(date) from expenses group by month(date)",nativeQuery = true)
	List<Integer[]> getExpenseSumByMonth();

	
	@Query(value = " select sum(amount),month(date) from expenses where user_id = :userId group by month(date)",nativeQuery = true)
	List<Integer[]> getExpenseSumByMonthByUser(Integer userId);


	@Query(value = "select sum(amount),c.category_name  from expenses e,categories c  where c.category_id = e.category_id group by e.category_id",nativeQuery = true)
	List<Integer[]> getMonthlyCategorywise();
	

	@Query(value = "select sum(amount),c.category_name  from expenses e,categories c  where c.category_id = e.category_id  and e.user_id = :userId group by e.category_id",nativeQuery = true)
	List<Integer[]> getMonthlyCategorywiseByUser(Integer userId);
	
	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM expenses WHERE date = CAST(CURRENT_DATE() AS CHAR)", nativeQuery = true)
	Integer getTotalExpenseToday();

	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM expenses WHERE MONTH(date) = MONTH(CURRENT_DATE()) AND YEAR(date) = YEAR(CURRENT_DATE())", nativeQuery = true)
	Integer getTotalExpenseThisMonth();

	@Query(value = "SELECT COALESCE(SUM(amount), 0) FROM expenses WHERE YEAR(date) = YEAR(CURRENT_DATE())", nativeQuery = true)
	Integer getTotalExpenseThisYear();

}
