package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class zzfsd {
    static final String zza = new UUID(0, 0).toString();
    final zzfsc zzb;
    final zzfsb zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;

    public zzfsd(Context context, String str, String str2, String str3) {
        this.zzb = zzfsc.zzb(context);
        this.zzc = zzfsb.zza(context);
        this.zzd = str;
        this.zze = str.concat("_3p");
        this.zzf = str2;
        this.zzg = str2.concat("_3p");
        this.zzh = str3;
    }

    private final String zzh(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes(C0810OooO0o.OooO0oo(str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(this.zzh, ": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        String str4 = "not null";
        OooOO0o.append(str2 == null ? "null" : str4);
        OooOO0o.append(", hashKey is ");
        if (str3 == null) {
            str4 = "null";
        }
        OooOO0o.append(str4);
        throw new IllegalArgumentException(OooOO0o.toString());
    }

    public final long zza(boolean z) {
        return this.zzb.zza(z ? this.zzg : this.zzf, -1);
    }

    public final zzfsa zzb(@Nullable String str, @Nullable String str2, long j, boolean z) throws IOException {
        boolean z2 = true;
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(zza)) {
                    String zze2 = zze(true);
                    String zzc2 = this.zzb.zzc("paid_3p_hash_key", (String) null);
                    if (!(zze2 == null || zzc2 == null || zze2.equals(zzh(str, str2, zzc2)))) {
                        return zzc(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new zzfsa();
        }
        if (str == null) {
            z2 = false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= 0) {
            long zza2 = zza(z2);
            if (zza2 != -1) {
                if (currentTimeMillis < zza2) {
                    this.zzb.zzd(z2 ? this.zzg : this.zzf, Long.valueOf(currentTimeMillis));
                } else if (currentTimeMillis >= zza2 + j) {
                    return zzc(str, str2);
                }
            }
            String zze3 = zze(z2);
            return (zze3 != null || z) ? new zzfsa(zze3, zza(z2)) : zzc(str, str2);
        }
        throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
    }

    public final zzfsa zzc(String str, String str2) throws IOException {
        if (str == null) {
            return zzd(UUID.randomUUID().toString(), false);
        }
        String uuid = UUID.randomUUID().toString();
        this.zzb.zzd("paid_3p_hash_key", uuid);
        return zzd(zzh(str, str2, uuid), true);
    }

    public final zzfsa zzd(String str, boolean z) throws IOException {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= 0) {
            zzfsc zzfsc = this.zzb;
            zzfsc.zzd(z ? this.zzg : this.zzf, Long.valueOf(currentTimeMillis));
            zzfsc.zzd(z ? this.zze : this.zzd, str);
            return new zzfsa(str, currentTimeMillis);
        }
        throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
    }

    public final String zze(boolean z) {
        return this.zzb.zzc(z ? this.zze : this.zzd, (String) null);
    }

    public final void zzf(boolean z) throws IOException {
        String str = z ? this.zzg : this.zzf;
        zzfsc zzfsc = this.zzb;
        zzfsc.zze(str);
        zzfsc.zze(z ? this.zze : this.zzd);
    }

    public final boolean zzg(boolean z) {
        return this.zzb.zzg(this.zzd);
    }
}
