package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.model.ComparisonHistory;
import org.techhub.dbConfig.DBInitialize;

public class ComparisonHistoryRepositoryImpl extends DBInitialize implements ComparisonHistoryRepository 
{

    @Override
    public boolean addHistory(ComparisonHistory ch) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO comparison_history(history_id, compared_pids, best_pid, date_time) VALUES(?,?,?,?)");
            stmt.setInt(1, ch.getHistory_id());
            stmt.setString(2, ch.getCompared_pids());
            stmt.setInt(3, ch.getBest_pid());
            stmt.setTimestamp(4, ch.getDate_time());

            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean updateHistory(ComparisonHistory ch) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE comparison_history SET compared_pids=?, best_pid=?, date_time=? WHERE history_id=?");
            stmt.setString(1, ch.getCompared_pids());
            stmt.setInt(2, ch.getBest_pid());
            stmt.setTimestamp(3, ch.getDate_time());
            stmt.setInt(4, ch.getHistory_id());

            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean deleteHistory(int historyId) {
        try {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM comparison_history WHERE history_id=?");
            stmt.setInt(1, historyId);
            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public List<ComparisonHistory> getAllHistory() 
    {
        List<ComparisonHistory> list = new ArrayList<>();
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM comparison_history");
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) 
            {
                ComparisonHistory ch = new ComparisonHistory();
                ch.setHistory_id(rs.getInt("history_id"));
                ch.setCompared_pids(rs.getString("compared_pids"));
                ch.setBest_pid(rs.getInt("best_pid"));
                ch.setDate_time(rs.getTimestamp("date_time"));
                list.add(ch);
            }
        } 
        catch(Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return list;
    }
}
