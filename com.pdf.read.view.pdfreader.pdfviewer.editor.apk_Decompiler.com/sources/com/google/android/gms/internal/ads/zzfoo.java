package com.google.android.gms.internal.ads;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzfoo extends zzfok {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private final long zze;

    public /* synthetic */ zzfoo(String str, boolean z, boolean z2, boolean z3, long j, boolean z4, long j2, zzfon zzfon) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = j;
        this.zze = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfok) {
            zzfok zzfok = (zzfok) obj;
            if (this.zza.equals(zzfok.zzd()) && this.zzb == zzfok.zzh() && this.zzc == zzfok.zzg()) {
                zzfok.zzf();
                if (this.zzd == zzfok.zzb()) {
                    zzfok.zze();
                    if (this.zze == zzfok.zza()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1231;
        int hashCode = (((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003;
        if (true != this.zzc) {
            i = 1237;
        }
        return ((((((((hashCode ^ i) * 1000003) ^ 1237) * 1000003) ^ ((int) this.zzd)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.zze);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdShield2Options{clientVersion=");
        sb.append(this.zza);
        sb.append(", shouldGetAdvertisingId=");
        sb.append(this.zzb);
        sb.append(", isGooglePlayServicesAvailable=");
        sb.append(this.zzc);
        sb.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb.append(this.zzd);
        sb.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.zze, "}");
    }

    public final long zza() {
        return this.zze;
    }

    public final long zzb() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return false;
    }

    public final boolean zzf() {
        return false;
    }

    public final boolean zzg() {
        return this.zzc;
    }

    public final boolean zzh() {
        return this.zzb;
    }
}
