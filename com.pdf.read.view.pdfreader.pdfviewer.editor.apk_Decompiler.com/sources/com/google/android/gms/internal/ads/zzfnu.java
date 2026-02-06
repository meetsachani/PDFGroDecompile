package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

public abstract class zzfnu extends AsyncTask {
    private zzfnv zza;
    protected final zzfnm zzd;

    public zzfnu(zzfnm zzfnm) {
        this.zzd = zzfnm;
    }

    /* renamed from: zza */
    public void onPostExecute(String str) {
        zzfnv zzfnv = this.zza;
        if (zzfnv != null) {
            zzfnv.zza(this);
        }
    }

    public final void zzb(zzfnv zzfnv) {
        this.zza = zzfnv;
    }
}
