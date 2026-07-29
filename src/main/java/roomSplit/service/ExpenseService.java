package roomSplit.service;

import roomSplit.dto.AddExpenseRequest;
import roomSplit.dto.Response;

public interface ExpenseService {

    Response addExpense(AddExpenseRequest request);

    Response getAllExpenses();
}
