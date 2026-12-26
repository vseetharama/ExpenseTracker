package org.example;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ExpenseController {
    private static final List<String> CATEGORIES =
            List.of("Food", "Transport", "Shopping", "Bills", "Health", "Other");

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/expenses";
    }

    @GetMapping("/expenses")
    public String expenses(Model model) {
        addDashboardData(model);
        model.addAttribute("form", new ExpenseForm());
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("showForm", false);
        return "expenses";
    }

    @PostMapping("/expenses")
    public String addExpense(@Valid @ModelAttribute("form") ExpenseForm form,
                             BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            addDashboardData(model);
            model.addAttribute("categories", CATEGORIES);
            model.addAttribute("showForm", true);
            return "expenses";
        }
        expenseService.add(form);
        return "redirect:/expenses";
    }

    @PostMapping("/expenses/{id}/delete")
    public String deleteExpense(@PathVariable long id) {
        expenseService.delete(id);
        return "redirect:/expenses";
    }

    private void addDashboardData(Model model) {
        List<Expense> expenses = expenseService.findAll();
        BigDecimal monthTotal = expenses.stream()
                .filter(expense -> YearMonth.from(expense.getDate()).equals(YearMonth.now()))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal allTimeTotal = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = expenses.isEmpty() ? BigDecimal.ZERO
                : allTimeTotal.divide(BigDecimal.valueOf(expenses.size()), 2, RoundingMode.HALF_UP);

        model.addAttribute("expenses", expenses);
        model.addAttribute("monthTotal", monthTotal);
        model.addAttribute("allTimeTotal", allTimeTotal);
        model.addAttribute("expenseCount", expenses.size());
        model.addAttribute("averageExpense", average);
        model.addAttribute("categoryTotals", categoryTotals(expenses, allTimeTotal));
    }

    private List<CategorySummary> categoryTotals(List<Expense> expenses, BigDecimal allTimeTotal) {
        Map<String, BigDecimal> totals = new LinkedHashMap<>();
        CATEGORIES.forEach(category -> totals.put(category, BigDecimal.ZERO));
        expenses.forEach(expense -> totals.merge(expense.getCategory(), expense.getAmount(), BigDecimal::add));

        List<CategorySummary> result = new ArrayList<>();
        totals.forEach((name, amount) -> {
            int percent = allTimeTotal.signum() == 0 ? 0
                    : amount.multiply(BigDecimal.valueOf(100))
                    .divide(allTimeTotal, 0, RoundingMode.HALF_UP).intValue();
            result.add(new CategorySummary(name, amount, percent));
        });
        return result;
    }
}
