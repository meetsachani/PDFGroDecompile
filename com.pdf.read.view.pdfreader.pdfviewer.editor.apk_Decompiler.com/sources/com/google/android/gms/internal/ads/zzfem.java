package com.google.android.gms.internal.ads;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzfem {
    private final zzfel zza = new zzfel();
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;

    public final zzfel zza() {
        zzfel zzfel = this.zza;
        zzfel zza2 = zzfel.clone();
        zzfel.zza = false;
        zzfel.zzb = false;
        return zza2;
    }

    public final String zzb() {
        StringBuilder sb = new StringBuilder("\n\tPool does not exist: ");
        sb.append(this.zzd);
        sb.append("\n\tNew pools created: ");
        sb.append(this.zzb);
        sb.append("\n\tPools removed: ");
        sb.append(this.zzc);
        sb.append("\n\tEntries added: ");
        sb.append(this.zzf);
        sb.append("\n\tNo entries retrieved: ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.zze, "\n");
    }

    public final void zzc() {
        this.zzf++;
    }

    public final void zzd() {
        this.zzb++;
        this.zza.zza = true;
    }

    public final void zze() {
        this.zze++;
    }

    public final void zzf() {
        this.zzd++;
    }

    public final void zzg() {
        this.zzc++;
        this.zza.zzb = true;
    }
}
