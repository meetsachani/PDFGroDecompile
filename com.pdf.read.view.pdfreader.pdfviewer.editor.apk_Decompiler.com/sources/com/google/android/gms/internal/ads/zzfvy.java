package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;

final class zzfvy extends zzfwc {
    final /* synthetic */ zzfva zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzfvy(zzfwe zzfwe, CharSequence charSequence, zzfva zzfva) {
        super(zzfwe, charSequence);
        this.zza = zzfva;
    }

    public final int zzc(int i) {
        return i + 1;
    }

    public final int zzd(int i) {
        CharSequence charSequence = this.zzb;
        int length = charSequence.length();
        zzfvp.zzb(i, length, FirebaseAnalytics.Param.INDEX);
        while (i < length) {
            if (this.zza.zzb(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
