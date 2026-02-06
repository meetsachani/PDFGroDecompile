package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

final class zzch extends BroadcastReceiver {
    final /* synthetic */ zzci zza;

    public zzch(zzci zzci) {
        Objects.requireNonNull(zzci);
        this.zza = zzci;
    }

    public final void onReceive(Context context, Intent intent) {
        this.zza.zze(context, intent);
    }
}
