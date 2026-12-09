

package com.vcube.expenseTracker.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.expenseTracker.model.ExpenseTracker;

@Repository
public interface ExpenseTrackerRepo extends JpaRepository<ExpenseTracker, Long> {

	public abstract List<ExpenseTracker> findByCategory(String category);

}