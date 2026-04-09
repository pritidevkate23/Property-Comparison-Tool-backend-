package org.techhub.repository;

import org.techhub.model.ComparisonHistory;
import java.util.List;

public interface ComparisonHistoryRepository 
{
    boolean addHistory(ComparisonHistory ch);
    boolean updateHistory(ComparisonHistory ch);
    boolean deleteHistory(int historyId);
    List<ComparisonHistory> getAllHistory();
}
