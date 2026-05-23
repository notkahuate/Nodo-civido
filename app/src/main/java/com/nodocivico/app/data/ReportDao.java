package com.nodocivico.app.data;

import androidx.room.*;
import java.util.List;

@Dao
public interface ReportDao {

    @Insert
    long insert(Report r);

    @Update
    void update(Report r);

    @Delete
    void delete(Report r);

    @Query("SELECT * FROM reports ORDER BY createdAt DESC")
    List<Report> getAll();

    @Query("SELECT * FROM reports WHERE id = :id")
    Report getById(int id);

    @Query("SELECT COUNT(*) FROM reports")
    int count();

    @Query("SELECT COUNT(*) FROM reports WHERE status = :status")
    int countByStatus(String status);

    @Query("SELECT * FROM reports WHERE synced = 0")
    List<Report> getPendingSync();

    @Query("SELECT COUNT(*) FROM reports WHERE synced = 0")
    int countPendingSync();
}
