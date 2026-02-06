package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

final class zzsr extends Handler {
    final /* synthetic */ zzst zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzsr(zzst zzst, Looper looper) {
        super(looper);
        Objects.requireNonNull(zzst);
        this.zza = zzst;
    }

    public final void handleMessage(Message message) {
        zzst.zza(this.zza, message);
    }
}
