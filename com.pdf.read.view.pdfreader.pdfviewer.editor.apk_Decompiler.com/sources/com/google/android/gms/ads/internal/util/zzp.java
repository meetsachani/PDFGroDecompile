package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.internal.util.client.zzl;
import java.util.Objects;

final class zzp extends BroadcastReceiver {
    public /* synthetic */ zzp(zzs zzs, zzr zzr) {
        Objects.requireNonNull(zzs);
    }

    public final void onReceive(Context context, Intent intent) {
        zzl.zzi();
        zzd.zza(context);
    }
}
