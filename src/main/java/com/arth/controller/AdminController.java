package com.arth.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.arth.repository.ExpenseRepository;
import com.arth.repository.IncomeRepository;

@Controller
public class AdminController {

	@Autowired
	ExpenseRepository expenseRepository;

	@Autowired
	IncomeRepository incomeRepository;

	@GetMapping("/admindashboard")
	public String adminDashboard(Model model) {

		List<Integer[]> exp = expenseRepository.getExpenseSumByMonth();


		// 0:expense amount
		// 1: month number
		HashMap<String, Integer> map = new HashMap<>();
		for(int i=1;i<=12;i++) {
			map.put(i+"", 0); //1:0 ,2:0 , 3:0 
		}
		
		
		for (Integer[] e : exp) {
			map.put(e[1] + "", e[0]);
		}

		StringBuilder chartData = new StringBuilder();
		for (int i = 1; i <= 12; i++) {
			chartData.append(map.get(i + ""));
			if (i < 12) {
				chartData.append(",");
			}
		}

		model.addAttribute("chartData", chartData.toString());
		model.addAttribute("datamap", map);

		int incomeToday = incomeRepository.getTotalIncomeToday() != null ? incomeRepository.getTotalIncomeToday() : 0;
		int incomeMonth = incomeRepository.getTotalIncomeThisMonth() != null ? incomeRepository.getTotalIncomeThisMonth() : 0;
		int incomeYear = incomeRepository.getTotalIncomeThisYear() != null ? incomeRepository.getTotalIncomeThisYear() : 0;

		int expenseToday = expenseRepository.getTotalExpenseToday() != null ? expenseRepository.getTotalExpenseToday() : 0;
		int expenseMonth = expenseRepository.getTotalExpenseThisMonth() != null ? expenseRepository.getTotalExpenseThisMonth() : 0;
		int expenseYear = expenseRepository.getTotalExpenseThisYear() != null ? expenseRepository.getTotalExpenseThisYear() : 0;

		model.addAttribute("incomeToday", incomeToday);
		model.addAttribute("incomeMonth", incomeMonth);
		model.addAttribute("incomeYear", incomeYear);

		model.addAttribute("expenseToday", expenseToday);
		model.addAttribute("expenseMonth", expenseMonth);
		model.addAttribute("expenseYear", expenseYear);

		model.addAttribute("savingsToday", incomeToday - expenseToday);
		model.addAttribute("savingsMonth", incomeMonth - expenseMonth);
		model.addAttribute("savingsYear", incomeYear - expenseYear);

		return "AdminDashboard";
	}
}
