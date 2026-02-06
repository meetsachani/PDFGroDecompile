package com.google.android.gms.internal.ads;

import android.os.IBinder;

public final /* synthetic */ class zzfuf implements IBinder.DeathRecipient {
    public final /* synthetic */ zzfun zza;

    public /* synthetic */ zzfuf(zzfun zzfun) {
        this.zza = zzfun;
    }

    public final void binderDied() {
        zzfun.zzh(this.zza);
    }
}
