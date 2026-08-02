package roomSplit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import roomSplit.dto.ReportResponse;
import roomSplit.entity.Expense;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("SELECT e FROM Expense e ORDER BY e.date DESC, e.id DESC")
    List<Expense> findAllOrderByDateDesc();

    @Query("SELECT DISTINCT e FROM Expense e LEFT JOIN e.splits s " +
            "WHERE e.paidBy.id = :userId OR s.user.id = :userId " +
            "ORDER BY e.date DESC")
    List<Expense> findAllByUserInvolvement(@Param("userId") Long userId);
}
