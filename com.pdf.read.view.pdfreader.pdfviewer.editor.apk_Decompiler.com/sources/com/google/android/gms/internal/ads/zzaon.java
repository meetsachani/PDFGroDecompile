package com.google.android.gms.internal.ads;

import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzaon {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private String zze;

    public zzaon(int i, int i2, int i3) {
        this.zza = i != Integer.MIN_VALUE ? OooOOO0.DxDJysLV5r(i, RemoteSettings.FORWARD_SLASH_STRING) : "";
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = Integer.MIN_VALUE;
        this.zze = "";
    }

    private final void zzd() {
        if (this.zzd == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public final int zza() {
        zzd();
        return this.zzd;
    }

    public final String zzb() {
        zzd();
        return this.zze;
    }

    public final void zzc() {
        int i = this.zzd;
        int i2 = i == Integer.MIN_VALUE ? this.zzb : i + this.zzc;
        this.zzd = i2;
        String str = this.zza;
        this.zze = str + i2;
    }
}
