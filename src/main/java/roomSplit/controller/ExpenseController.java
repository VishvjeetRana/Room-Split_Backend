package roomSplit.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import roomSplit.dto.AddExpenseRequest;
import roomSplit.dto.Response;
import roomSplit.service.ExpenseService;
import java.time.LocalDate;
import roomSplit.dto.ReportResponse;
import org.springframework.format.annotation.DateTimeFormat;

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

    @GetMapping("/report")
    public ResponseEntity<ReportResponse> getReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(required = false) Long userId) {
        return ResponseEntity.ok(expenseService.getReport(fromDate, toDate, userId));
    }

    @GetMapping("/Delete")
    public ResponseEntity<Response> deleteExpenses(
            @RequestParam(required = true) Long expensesId) {
        return ResponseEntity.ok(expenseService.deleteExpense (expensesId));
    }

}
