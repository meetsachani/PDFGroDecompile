package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;

final class zzeq implements zzds {
    @Nullable
    private Message zza;

    private zzeq() {
        throw null;
    }

    public final void zza() {
        Message message = this.zza;
        message.getClass();
        message.sendToTarget();
        this.zza = null;
        zzes.zzm(this);
    }

    public final zzeq zzb(Message message, zzes zzes) {
        this.zza = message;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        message.getClass();
        boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        this.zza = null;
        zzes.zzm(this);
        return sendMessageAtFrontOfQueue;
    }

    public /* synthetic */ zzeq(zzer zzer) {
    }
}
