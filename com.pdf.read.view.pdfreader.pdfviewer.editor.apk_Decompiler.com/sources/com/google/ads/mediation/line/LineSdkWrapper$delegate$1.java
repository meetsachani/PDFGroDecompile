package com.google.ads.mediation.line;

import android.content.Context;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineSdkWrapper$delegate$1 implements SdkWrapper {
    public String getSdkVersion() {
        return "2.9.20250718";
    }

    public void initialize(Context context, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "configuration");
        BsUTWEAMAI.HISPj7KHQ7(context, sJowARcXwM, true);
    }

    public boolean isInitialized() {
        boolean z;
        synchronized (BsUTWEAMAI.OooO0O0) {
            z = BsUTWEAMAI.OooO0OO != null;
        }
        return z;
    }
}
