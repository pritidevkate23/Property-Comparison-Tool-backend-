package org.techhub.repository;

import java.util.List;
import org.techhub.model.Training;

public interface TrainingRepository 
{
    boolean addDataset(Training t);
    boolean updateDataset(Training t);
    boolean deleteDataset(int id);
    List<Training> getAllDataset();
}
