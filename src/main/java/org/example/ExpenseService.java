package org.example;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> findAll() {
        return expenseRepository.findAllByOrderByDateDescIdDesc();
    }

    public void add(ExpenseForm form) {
        expenseRepository.save(new Expense(form.getAmount(), form.getCategory().trim(),
                form.getDescription().trim(), LocalDate.now()));
    }

    public void delete(long id) {
        expenseRepository.deleteById(id);
    }
}
