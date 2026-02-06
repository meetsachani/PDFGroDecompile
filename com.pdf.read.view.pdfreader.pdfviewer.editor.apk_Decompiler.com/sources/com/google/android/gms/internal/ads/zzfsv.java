package com.google.android.gms.internal.ads;

import android.os.IBinder;
import androidx.annotation.Nullable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzfsv extends zzfty {
    private final IBinder zza;
    @Nullable
    private final String zzb;
    private final int zzc;
    private final float zzd;
    private final int zze;
    @Nullable
    private final String zzf;

    public /* synthetic */ zzfsv(IBinder iBinder, String str, int i, float f, int i2, int i3, String str2, int i4, String str3, String str4, String str5, zzfsu zzfsu) {
        this.zza = iBinder;
        this.zzb = str;
        this.zzc = i;
        this.zzd = f;
        this.zze = i4;
        this.zzf = str4;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfty) {
            zzfty zzfty = (zzfty) obj;
            if (this.zza.equals(zzfty.zzf()) && ((str = this.zzb) != null ? str.equals(zzfty.zzh()) : zzfty.zzh() == null) && this.zzc == zzfty.zzc() && Float.floatToIntBits(this.zzd) == Float.floatToIntBits(zzfty.zza())) {
                zzfty.zzb();
                zzfty.zzd();
                zzfty.zzj();
                if (this.zze == zzfty.zze()) {
                    zzfty.zzi();
                    String str2 = this.zzf;
                    if (str2 != null ? str2.equals(zzfty.zzg()) : zzfty.zzg() == null) {
                        zzfty.zzk();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        int i = 0;
        int hashCode2 = (((((hashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.zzc) * 1000003) ^ Float.floatToIntBits(this.zzd);
        int i2 = this.zze;
        String str2 = this.zzf;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((hashCode2 * 1525764945) ^ i2) * -721379959) ^ i) * 1000003;
    }

    public final String toString() {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("OverlayDisplayShowRequest{windowToken=", this.zza.toString(), ", appId=");
        OooOOO0.append(this.zzb);
        OooOOO0.append(", layoutGravity=");
        OooOOO0.append(this.zzc);
        OooOOO0.append(", layoutVerticalMargin=");
        OooOOO0.append(this.zzd);
        OooOOO0.append(", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=");
        OooOOO0.append(this.zze);
        OooOOO0.append(", deeplinkUrl=null, adFieldEnifd=");
        return C2371HISPj7KHQ7.OooO0oO(OooOOO0, this.zzf, ", thirdPartyAuthCallerId=null}");
    }

    public final float zza() {
        return this.zzd;
    }

    public final int zzb() {
        return 0;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return 0;
    }

    public final int zze() {
        return this.zze;
    }

    public final IBinder zzf() {
        return this.zza;
    }

    @Nullable
    public final String zzg() {
        return this.zzf;
    }

    @Nullable
    public final String zzh() {
        return this.zzb;
    }

    @Nullable
    public final String zzi() {
        return null;
    }

    @Nullable
    public final String zzj() {
        return null;
    }

    @Nullable
    public final String zzk() {
        return null;
    }
}
