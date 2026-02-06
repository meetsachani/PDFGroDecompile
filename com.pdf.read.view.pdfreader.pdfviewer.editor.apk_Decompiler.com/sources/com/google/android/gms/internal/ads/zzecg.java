package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import com.google.android.gms.ads.internal.overlay.zzm;

public final /* synthetic */ class zzecg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ zzecl zza;
    public final /* synthetic */ zzm zzb;

    public /* synthetic */ zzecg(zzecl zzecl, zzm zzm) {
        this.zza = zzecl;
        this.zzb = zzm;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        zzecl.zzd(this.zza, this.zzb, dialogInterface);
    }
}
