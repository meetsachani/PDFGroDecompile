package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;
import oOOO0O0O.o0OOo0OO.OooO0O0;

public final /* synthetic */ class zzaym implements PackageManager$OnChecksumsReadyListener {
    public final /* synthetic */ zzgeh zza;

    public /* synthetic */ zzaym(zzgeh zzgeh) {
        this.zza = zzgeh;
    }

    public final void onChecksumsReady(List list) {
        zzgeh zzgeh = this.zza;
        if (list == null) {
            zzgeh.zzc((Object) null);
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ApkChecksum Wja3o2vx62 = OooO0O0.Wja3o2vx62(list.get(i));
                if (Wja3o2vx62.getType() == 8) {
                    zzgeh.zzc(zzaxa.zzb(Wja3o2vx62.getValue()));
                    return;
                }
            }
            zzgeh.zzc((Object) null);
        } catch (Throwable unused) {
            zzgeh.zzc((Object) null);
        }
    }
}
