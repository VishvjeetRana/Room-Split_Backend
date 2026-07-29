package roomSplit.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import roomSplit.dto.AddExpenseRequest;
import roomSplit.dto.Response;
import roomSplit.service.ExpenseService;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<Response> addExpense(@RequestBody @Valid AddExpenseRequest request) {
        return ResponseEntity.ok(expenseService.addExpense(request));
    }

    @GetMapping
    public ResponseEntity<Response> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }
}
