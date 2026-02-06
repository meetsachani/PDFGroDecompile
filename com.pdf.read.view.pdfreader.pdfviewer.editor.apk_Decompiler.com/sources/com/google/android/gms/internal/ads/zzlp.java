package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

final class zzlp implements zzlg {
    public final zzvc zza;
    public final Object zzb = new Object();
    public final List zzc = new ArrayList();
    public int zzd;
    public boolean zze;

    public zzlp(zzvj zzvj, boolean z) {
        this.zza = new zzvc(zzvj, z);
    }

    public final zzbl zza() {
        return this.zza.zzC();
    }

    public final Object zzb() {
        return this.zzb;
    }

    public final void zzc(int i) {
        this.zzd = i;
        this.zze = false;
        this.zzc.clear();
    }
}
