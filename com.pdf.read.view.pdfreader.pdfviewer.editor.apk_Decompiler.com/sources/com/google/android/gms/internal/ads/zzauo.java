package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;
import oOOO0O0O.o0OOo0OO.OooO0O0;

public final class zzauo implements PackageManager$OnChecksumsReadyListener {
    final zzgeh zza = zzgeh.zze();

    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.zza.zzc("");
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ApkChecksum Wja3o2vx62 = OooO0O0.Wja3o2vx62(list.get(i));
                if (Wja3o2vx62.getType() == 8) {
                    zzgeh zzgeh = this.zza;
                    zzgbd zzf = zzgbd.zzi().zzf();
                    byte[] OooO = Wja3o2vx62.getValue();
                    zzgeh.zzc(zzf.zzj(OooO, 0, OooO.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zzc("");
    }
}
