package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public final class zzdje {
    public static final zzdje zza = new zzdje(new zzdjc());
    @Nullable
    private final zzbhq zzb;
    @Nullable
    private final zzbhn zzc;
    @Nullable
    private final zzbid zzd;
    @Nullable
    private final zzbia zze;
    @Nullable
    private final zzbmy zzf;
    private final C0787OooOOo zzg;
    private final C0787OooOOo zzh;

    @Nullable
    public final zzbhn zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbhq zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbht zzc(String str) {
        return (zzbht) this.zzh.get(str);
    }

    @Nullable
    public final zzbhw zzd(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (zzbhw) this.zzg.get(str);
    }

    @Nullable
    public final zzbia zze() {
        return this.zze;
    }

    @Nullable
    public final zzbid zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzbmy zzg() {
        return this.zzf;
    }

    public final ArrayList zzh() {
        C0787OooOOo oooOOo = this.zzg;
        ArrayList arrayList = new ArrayList(oooOOo.size());
        for (int i = 0; i < oooOOo.size(); i++) {
            arrayList.add((String) oooOOo.SJowARcXwM(i));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    private zzdje(zzdjc zzdjc) {
        this.zzb = zzdjc.zza;
        this.zzc = zzdjc.zzb;
        this.zzd = zzdjc.zzc;
        this.zzg = new C0787OooOOo(zzdjc.zzf);
        this.zzh = new C0787OooOOo(zzdjc.zzg);
        this.zze = zzdjc.zzd;
        this.zzf = zzdjc.zze;
    }
}
