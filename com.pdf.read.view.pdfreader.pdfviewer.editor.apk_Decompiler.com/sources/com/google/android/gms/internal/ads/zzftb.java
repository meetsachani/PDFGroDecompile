package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzftb extends zzfud {
    @Nullable
    private final String zza;
    @Nullable
    private final String zzb;

    public /* synthetic */ zzftb(String str, String str2, zzfta zzfta) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfud) {
            zzfud zzfud = (zzfud) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzfud.zzb()) : zzfud.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzfud.zza()) : zzfud.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int i = 0;
        int hashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode ^ 1000003) * 1000003) ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayUpdateRequest{sessionToken=");
        sb.append(this.zza);
        sb.append(", appId=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.zzb, "}");
    }

    @Nullable
    public final String zza() {
        return this.zzb;
    }

    @Nullable
    public final String zzb() {
        return this.zza;
    }
}
