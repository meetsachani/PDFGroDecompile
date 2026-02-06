package com.bytedance.sdk.component.rJU.Is.Is.Is.Is;

import android.content.Context;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.vDE.Is;
import oOOO0O0O.o000ooo0.OooOOO0;

public class rJU extends bTR {
    public rJU(Context context, Is is) {
        super(context, is);
    }

    public byte Eq() {
        return 3;
    }

    public byte Is() {
        return 1;
    }

    public String vDE() {
        return Da.bTR().EM().eV();
    }

    public static String Is(String str) {
        return OooOOO0.OooO00o("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }
}
