package roomSplit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import roomSplit.entity.ExpenseSplit;

import java.util.List;

public interface ExpenseSplitRepository extends JpaRepository<ExpenseSplit, Long> {

    List<ExpenseSplit> findByUserId(Long userId);
}
