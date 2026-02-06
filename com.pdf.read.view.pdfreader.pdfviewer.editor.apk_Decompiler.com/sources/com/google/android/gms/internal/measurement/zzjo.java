package com.google.android.gms.internal.measurement;

import android.net.Uri;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public final class zzjo {
    private final C0787OooOOo zza;

    public zzjo(C0787OooOOo oooOOo) {
        this.zza = oooOOo;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C0787OooOOo oooOOo = uri != null ? (C0787OooOOo) this.zza.get(uri.toString()) : null;
        if (oooOOo == null) {
            return null;
        }
        return (String) oooOOo.get("".concat(str3));
    }
}
