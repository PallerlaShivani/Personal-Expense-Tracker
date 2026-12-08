package com.vcube.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.service.ExpenseTrackerService;

//Creating Mapping
//http://localhost:7777/expense/getExpenses
@RestController
@RequestMapping("/expense")
public class ExpenseController {
	
	@Autowired
	ExpenseTrackerService expenseTrackerService;
	//http://localhost:7777/expense/update/4
	@PutMapping("/update/{expenseId}")
	ExpenseTracker updateExpense(@PathVariable Long expenseId,@RequestBody ExpenseTracker expenseTracker) {
		return expenseTrackerService.updateExpense(expenseTracker, expenseId);
	}
	//http://localhost:7777/expense/del/1
	@DeleteMapping("/del/{expenseId}")
	String deleteExpense(@PathVariable Long expenseId) {
		expenseTrackerService.deleteExpense(expenseId);
		return "Expense with ID" + expenseId + "Deleted Successfully";
	}
	
	@GetMapping("/getExpenses")
	List<ExpenseTracker> getAllExpenses(){
		return expenseTrackerService.getAllExpenses();
	}
	
	//http://localhost:7777/expense/getExpense/1
	@GetMapping("/getExpense/{expenseId}")
	ExpenseTracker getExpense(@PathVariable Long expenseId){
		return expenseTrackerService.getExpenseById(expenseId);
	}
	//http://localhost:7777/expense/getExpense/cat/Shopping
	@GetMapping("/getExpense/cat/{category}")
	List<ExpenseTracker> getExpense(@PathVariable String category){
		return expenseTrackerService.getExpense(category);
	}
	
	@GetMapping("/hello")
	String hello123() {
		return "SpringBoot is simple than core java";
	}
	
	@PostMapping("/create")
	ExpenseTracker createExpense(@RequestBody ExpenseTracker expenseTracker) {
		return expenseTrackerService.createExpense(expenseTracker);
	}

}
