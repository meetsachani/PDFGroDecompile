package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.client.zzbd;

public final /* synthetic */ class zzecr implements Runnable {
    public final /* synthetic */ zzfll zza;
    public final /* synthetic */ View zzb;

    public /* synthetic */ zzecr(zzfll zzfll, View view) {
        this.zza = zzfll;
        this.zzb = view;
    }

    public final void run() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() && zzflj.zzb()) {
            this.zza.zzd(this.zzb);
        }
    }
}
