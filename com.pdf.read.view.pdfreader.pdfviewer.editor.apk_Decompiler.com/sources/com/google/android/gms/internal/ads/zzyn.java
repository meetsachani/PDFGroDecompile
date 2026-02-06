package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzyn extends zzyp implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    public zzyn(int i, zzbm zzbm, int i2, zzyi zzyi, int i3, @Nullable String str, @Nullable String str2) {
        super(i, zzbm, i2);
        int i4;
        int i5 = 0;
        this.zzf = zzmb.zza(i3, false);
        int i6 = this.zzd.zze;
        int i7 = zzyi.zzy;
        this.zzg = 1 == (i6 & 1);
        this.zzh = (i6 & 2) != 0;
        zzfyq zzo = str2 != null ? zzfyq.zzo(str2) : zzyi.zzv.isEmpty() ? zzfyq.zzo("") : zzyi.zzv;
        int i8 = 0;
        while (true) {
            if (i8 >= zzo.size()) {
                i8 = Integer.MAX_VALUE;
                i4 = 0;
                break;
            }
            i4 = zzyu.zzc(this.zzd, (String) zzo.get(i8), false);
            if (i4 > 0) {
                break;
            }
            i8++;
        }
        this.zzi = i8;
        this.zzj = i4;
        int zzb = zzyu.zzb(this.zzd.zzf, str2 != null ? 1088 : 0);
        this.zzk = zzb;
        this.zzm = (1088 & this.zzd.zzf) != 0;
        int zzc = zzyu.zzc(this.zzd, str, zzyu.zzh(str) == null);
        this.zzl = zzc;
        boolean z = i4 > 0 || (zzyi.zzv.isEmpty() && zzb > 0) || this.zzg || (this.zzh && zzc > 0);
        if (zzmb.zza(i3, zzyi.zzR) && z) {
            i5 = 1;
        }
        this.zze = i5;
    }

    /* renamed from: zza */
    public final int compareTo(zzyn zzyn) {
        zzfyf zzc = zzfyf.zzj().zzd(this.zzf, zzyn.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzyn.zzi), zzgab.zzc().zza());
        int i = this.zzj;
        zzfyf zzb = zzc.zzb(i, zzyn.zzj);
        int i2 = this.zzk;
        zzfyf zzb2 = zzb.zzb(i2, zzyn.zzk).zzd(this.zzg, zzyn.zzg).zzc(Boolean.valueOf(this.zzh), Boolean.valueOf(zzyn.zzh), i == 0 ? zzgab.zzc() : zzgab.zzc().zza()).zzb(this.zzl, zzyn.zzl);
        if (i2 == 0) {
            zzb2 = zzb2.zze(this.zzm, zzyn.zzm);
        }
        return zzb2.zza();
    }

    public final int zzb() {
        return this.zze;
    }

    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzyp) {
        zzyn zzyn = (zzyn) zzyp;
        return false;
    }
}
