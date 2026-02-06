package com.google.android.gms.internal.ads;

import android.util.SparseArray;

public final class zzmq {
    private final zzv zza;
    private final SparseArray zzb;

    public zzmq(zzv zzv, SparseArray sparseArray) {
        this.zza = zzv;
        SparseArray sparseArray2 = new SparseArray(zzv.zzb());
        for (int i = 0; i < zzv.zzb(); i++) {
            int zza2 = zzv.zza(i);
            zzmp zzmp = (zzmp) sparseArray.get(zza2);
            zzmp.getClass();
            sparseArray2.append(zza2, zzmp);
        }
        this.zzb = sparseArray2;
    }

    public final int zza(int i) {
        return this.zza.zza(i);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzmp zzc(int i) {
        zzmp zzmp = (zzmp) this.zzb.get(i);
        zzmp.getClass();
        return zzmp;
    }

    public final boolean zzd(int i) {
        return this.zza.zzc(i);
    }
}
