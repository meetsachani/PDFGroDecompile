package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class zzdu implements Handler.Callback {
    public final /* synthetic */ zzdz zza;

    public /* synthetic */ zzdu(zzdz zzdz) {
        this.zza = zzdz;
    }

    public final boolean handleMessage(Message message) {
        zzdz.zzg(this.zza, message);
        return true;
    }
}
