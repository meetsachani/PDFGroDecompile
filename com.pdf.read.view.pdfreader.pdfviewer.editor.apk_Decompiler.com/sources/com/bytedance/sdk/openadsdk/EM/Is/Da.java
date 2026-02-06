package com.bytedance.sdk.openadsdk.EM.Is;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.rJU.Is.Is.eV;

public class Da implements eV {
    public static final Da Is = new Da();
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
                        this.vDE = com.bytedance.sdk.openadsdk.core.eV.Is(context).Is().Is();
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
