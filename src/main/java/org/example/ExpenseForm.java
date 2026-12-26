package org.example;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ExpenseForm {
    @NotNull(message = "Enter an amount.")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero.")
    @Digits(integer = 10, fraction = 2, message = "Use up to 2 decimal places.")
    private BigDecimal amount;

    @NotBlank(message = "Choose a category.")
    @Pattern(regexp = "Food|Transport|Shopping|Bills|Health|Other",
            message = "Choose a valid category.")
    private String category;

    @NotBlank(message = "Add a short description.")
    @Size(max = 100, message = "Description must be 100 characters or fewer.")
    private String description;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
