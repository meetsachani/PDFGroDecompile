package com.bytedance.sdk.component.rJU.Is.Is.Is.Is;

import android.content.Context;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.vDE.Is;
import com.bytedance.sdk.component.rJU.Is.Is.eV;
import oOOO0O0O.o000ooo0.OooOOO0;

public class EM extends Is {
    public EM(Context context, Is is) {
        super(context, is);
    }

    public byte EM() {
        return 0;
    }

    public byte Eq() {
        return 1;
    }

    public long rJU() {
        return (long) com.bytedance.sdk.component.rJU.Is.bTR.Is.vDE();
    }

    public String vDE() {
        eV EM = Da.bTR().EM();
        if (EM != null) {
            return EM.Is();
        }
        return null;
    }

    public static String Eq(String str) {
        return OooOOO0.OooO00o("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }
}
