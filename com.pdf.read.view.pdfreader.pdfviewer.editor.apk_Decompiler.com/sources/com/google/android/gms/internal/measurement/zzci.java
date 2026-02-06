package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class zzci {
    private static final ThreadLocal zza = new zzch();

    public static SharedPreferences zza(Context context, String str, int i, zzcc zzcc) {
        zzbx.zza();
        zzcg zzcg = str.equals("") ? new zzcg() : null;
        if (zzcg != null) {
            return zzcg;
        }
        ThreadLocal threadLocal = zza;
        C5505OooOOO0.Oooo0o(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th) {
            zza.set(Boolean.TRUE);
            throw th;
        }
    }
}
