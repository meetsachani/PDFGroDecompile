package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

final class zzef extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final zzel zza;

    public zzef(zzel zzel) {
        this.zza = zzel;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int eyd3OXAZgV = telephonyDisplayInfo.getOverrideNetworkType();
        int i = 5;
        boolean z = eyd3OXAZgV == 3 || eyd3OXAZgV == 4 || eyd3OXAZgV == 5;
        zzel zzel = this.zza;
        if (true == z) {
            i = 10;
        }
        zzel.zzh(i);
    }
}
