package com.nodocivico.app.data;

import android.content.Context;
import java.util.List;

public class ReportRepository {
    private final ReportDao dao;

    public ReportRepository(Context ctx) {
        this.dao = AppDatabase.get(ctx).reportDao();
    }

    public long insert(Report r) { return dao.insert(r); }
    public void update(Report r) { dao.update(r); }
    public void delete(Report r) { dao.delete(r); }
    public List<Report> getAll() { return dao.getAll(); }
    public Report getById(int id) { return dao.getById(id); }
    public int count() { return dao.count(); }
    public int countByStatus(String s) { return dao.countByStatus(s); }
    public List<Report> getPendingSync() { return dao.getPendingSync(); }
    public int countPendingSync() { return dao.countPendingSync(); }
}
