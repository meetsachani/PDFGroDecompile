package com.inmobi.media;

import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class C6 {
    public static final B6 a(String str) {
        C8255OooO0o0.OooOOO0(str, "logLevel");
        return str.equalsIgnoreCase("DEBUG") ? B6.DEBUG : str.equalsIgnoreCase("ERROR") ? B6.ERROR : str.equalsIgnoreCase("INFO") ? B6.INFO : str.equalsIgnoreCase(InMobiNetworkKeys.STATE) ? B6.STATE : B6.ERROR;
    }
}
