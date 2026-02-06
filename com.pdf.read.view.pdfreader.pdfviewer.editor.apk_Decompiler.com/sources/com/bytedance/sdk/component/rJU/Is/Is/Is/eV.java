package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class eV implements com.bytedance.sdk.component.rJU.Is.Is.eV {
    public static final eV Is = new eV();
    private volatile SQLiteDatabase vDE;

    public String EM() {
        return "logstats";
    }

    public String Eq() {
        return null;
    }

    public SQLiteDatabase Is(Context context) {
        if (this.vDE == null) {
            synchronized (this) {
                try {
                    if (this.vDE == null) {
                        this.vDE = new EM(context).getWritableDatabase();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.vDE;
    }

    public String eV() {
        return "logstatsbatch";
    }

    public String rJU() {
        return null;
    }

    public String vDE() {
        return "adevent";
    }

    public String Is() {
        return "loghighpriority";
    }
}
