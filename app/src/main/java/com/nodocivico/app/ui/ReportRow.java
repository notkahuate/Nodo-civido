package com.nodocivico.app.ui;

public class ReportRow {
    public final int id;
    public final String iconLetter;
    public final String title;
    public final String meta;
    public final String status;
    public ReportRow(int id, String l, String t, String m, String s) {
        this.id = id; this.iconLetter = l; this.title = t; this.meta = m; this.status = s;
    }
}
