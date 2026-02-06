package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.Objects;

final class zzbzp extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzbzs zza;

    public zzbzp(zzbzs zzbzs) {
        Objects.requireNonNull(zzbzs);
        this.zza = zzbzs;
    }

    public final void onAvailable(Network network) {
        this.zza.zzo.set(true);
    }

    public final void onLost(Network network) {
        this.zza.zzo.set(false);
    }
}
