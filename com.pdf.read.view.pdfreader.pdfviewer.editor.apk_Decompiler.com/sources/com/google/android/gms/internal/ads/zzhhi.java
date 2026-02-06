package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;

public final class zzhhi extends C1651OooO {
    private final WeakReference zza;

    public zzhhi(zzbef zzbef) {
        this.zza = new WeakReference(zzbef);
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0) {
        zzbef zzbef = (zzbef) this.zza.get();
        if (zzbef != null) {
            zzbef.zzc(oooO0O0);
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzbef zzbef = (zzbef) this.zza.get();
        if (zzbef != null) {
            zzbef.zzd();
        }
    }
}
