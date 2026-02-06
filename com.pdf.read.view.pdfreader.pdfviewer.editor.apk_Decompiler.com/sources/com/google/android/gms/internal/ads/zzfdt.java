package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzfdt {
    public static void zza(Context context, boolean z) {
        if (z) {
            int i = zze.zza;
            zzo.zzi("This request is sent from a test device.");
            return;
        }
        zzbb.zzb();
        String OooO00o = OooOOO0.OooO00o("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"", zzf.zzD(context), "\")) to get test ads on this device.");
        int i2 = zze.zza;
        zzo.zzi(OooO00o);
    }

    public static void zzb(int i, Throwable th, String str) {
        String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(i, "Ad failed to load : ");
        int i2 = zze.zza;
        zzo.zzi(cWbN6pumKk);
        zze.zzb(str, th);
        if (i != 3) {
            zzv.zzp().zzv(th, str);
        }
    }
}
