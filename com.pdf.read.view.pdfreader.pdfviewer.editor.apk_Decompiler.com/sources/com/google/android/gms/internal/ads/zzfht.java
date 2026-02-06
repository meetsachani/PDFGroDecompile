package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.nonagon.signalgeneration.zzaa;
import java.util.regex.Pattern;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfht {
    public static void zza(C5537OooOoOO oooOoOO, zzfhu zzfhu, zzfhj zzfhj) {
        zzg(oooOoOO, zzfhu, zzfhj, false);
    }

    public static void zzb(C5537OooOoOO oooOoOO, zzfhu zzfhu, zzfhj zzfhj) {
        zzg(oooOoOO, zzfhu, zzfhj, true);
    }

    public static void zzc(C5537OooOoOO oooOoOO, zzfhu zzfhu, zzfhj zzfhj) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(oooOoOO), new zzfhs(zzfhu, zzfhj), zzcaf.zzg);
        }
    }

    public static void zzd(C5537OooOoOO oooOoOO, zzfhj zzfhj) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(oooOoOO), new zzfhq(zzfhj), zzcaf.zzg);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) zzbd.zzc().zzb(zzbde.zzji), str);
    }

    public static int zzf(zzfcw zzfcw) {
        int zzg = zzaa.zzg(zzfcw) - 1;
        return (zzg == 0 || zzg == 1) ? 7 : 23;
    }

    private static void zzg(C5537OooOoOO oooOoOO, zzfhu zzfhu, zzfhj zzfhj, boolean z) {
        if (((Boolean) zzbex.zzc.zze()).booleanValue()) {
            zzgdn.zzr(zzgde.zzw(oooOoOO), new zzfhr(zzfhu, zzfhj, z), zzcaf.zzg);
        }
    }
}
