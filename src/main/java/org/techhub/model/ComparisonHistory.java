package org.techhub.model;

import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;  

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ComparisonHistory 
{
    private int history_id;
    private String compared_pids;
    private int best_pid;
    private Timestamp date_time;  
}
