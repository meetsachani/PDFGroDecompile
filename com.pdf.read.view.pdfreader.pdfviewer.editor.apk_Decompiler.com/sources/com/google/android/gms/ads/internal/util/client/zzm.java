package com.google.android.gms.ads.internal.util.client;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzm extends zzw {
    private final int zza;
    private final int zzb;
    private final boolean zzc;

    public zzm(int i, int i2, boolean z) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzw) {
            zzw zzw = (zzw) obj;
            return this.zza == zzw.zzb() && this.zzb == zzw.zza() && this.zzc == zzw.zzc();
        }
    }

    public final int hashCode() {
        return (true != this.zzc ? 1237 : 1231) ^ ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfflineAdConfig{impressionPrerequisite=");
        sb.append(this.zza);
        sb.append(", clickPrerequisite=");
        sb.append(this.zzb);
        sb.append(", notificationFlowEnabled=");
        return C2371HISPj7KHQ7.OooO0O0("}", sb, this.zzc);
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final boolean zzc() {
        return this.zzc;
    }
}
