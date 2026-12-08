package com.vcube.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.repo.ExpenseTrackerRepo;

//Implementing Business logics in service layer
@Service
public class ExpenseTrackerServiceImpl implements ExpenseTrackerService {
	
	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;
	

	@Override
	public ExpenseTracker createExpense(ExpenseTracker expenseTracker) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.save(expenseTracker);
	}

	@Override
	public List<ExpenseTracker> getAllExpenses() {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findAll();
	}

	@Override
	public ExpenseTracker getExpenseById(Long expenseId) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findById(expenseId).get();
	}

	@Override
	public List<ExpenseTracker> getExpense(String category) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findByCategory(category);
	}

	@Override
	public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId) {
		ExpenseTracker dbExpenseTracker = getExpenseById(expenseId);
		
		dbExpenseTracker.setAmount(expenseTracker.getAmount());
		dbExpenseTracker.setCategory(expenseTracker.getCategory());
		dbExpenseTracker.setDescription(expenseTracker.getDescription());
		dbExpenseTracker.setExpenseDate(expenseTracker.getExpenseDate());
		dbExpenseTracker. setLocation(expenseTracker. getLocation());
		dbExpenseTracker. setMerchantName(expenseTracker.getMerchantName());
		dbExpenseTracker.setPaymentMode(expenseTracker.getPaymentMode());
		dbExpenseTracker.setTitle(expenseTracker.getTitle());
		return expenseTrackerRepo.save(dbExpenseTracker);
	}

	@Override
	public void deleteExpense(Long exopenseId) {
		// TODO Auto-generated method stub
		expenseTrackerRepo.deleteById(exopenseId);
		
	}

}
