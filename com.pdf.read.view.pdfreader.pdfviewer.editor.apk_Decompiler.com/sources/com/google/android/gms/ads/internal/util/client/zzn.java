package com.google.android.gms.ads.internal.util.client;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzn extends zzx {
    private final int zza;
    private final int zzb;
    private final double zzc;
    private final boolean zzd;

    public zzn(int i, int i2, double d, boolean z) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = d;
        this.zzd = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzx) {
            zzx zzx = (zzx) obj;
            return this.zza == zzx.zzc() && this.zzb == zzx.zzb() && Double.doubleToLongBits(this.zzc) == Double.doubleToLongBits(zzx.zza()) && this.zzd == zzx.zzd();
        }
    }

    public final int hashCode() {
        double d = this.zzc;
        return ((((int) (Double.doubleToLongBits(d) ^ (Double.doubleToLongBits(d) >>> 32))) ^ ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003)) * 1000003) ^ (true != this.zzd ? 1237 : 1231);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PingStrategy{maxAttempts=");
        sb.append(this.zza);
        sb.append(", initialBackoffMs=");
        sb.append(this.zzb);
        sb.append(", backoffMultiplier=");
        sb.append(this.zzc);
        sb.append(", bufferAfterMaxAttempts=");
        return C2371HISPj7KHQ7.OooO0O0("}", sb, this.zzd);
    }

    public final double zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzd;
    }
}
