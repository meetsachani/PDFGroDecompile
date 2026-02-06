package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzt;
import com.google.android.gms.ads.internal.util.client.zzu;
import com.google.android.gms.ads.internal.util.client.zzx;
import com.ironsource.d9;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfjp {
    private final zzx zza;
    private final zzu zzb;
    private final zzgdz zzc;
    @Nullable
    private final zzfjq zzd;

    public zzfjp(zzx zzx, zzu zzu, zzgdz zzgdz, @Nullable zzfjq zzfjq) {
        this.zza = zzx;
        this.zzb = zzu;
        this.zzc = zzgdz;
        this.zzd = zzfjq;
    }

    public static /* synthetic */ C5537OooOoOO zzc(zzfjp zzfjp, int i, long j, String str, zzt zzt) {
        if (zzt != zzt.RETRIABLE_FAILURE) {
            return zzgdn.zzh(zzt);
        }
        zzx zzx = zzfjp.zza;
        long zzb2 = (long) zzx.zzb();
        if (i != 1) {
            zzb2 = (long) (zzx.zza() * ((double) j));
        }
        return zzfjp.zze(str, zzb2, i + 1);
    }

    private final C5537OooOoOO zze(String str, long j, int i) {
        String str2;
        zzx zzx = this.zza;
        if (i > zzx.zzc()) {
            zzfjq zzfjq = this.zzd;
            if (zzfjq == null || !zzx.zzd()) {
                return zzgdn.zzh(zzt.RETRIABLE_FAILURE);
            }
            zzfjq.zza(str, "", 2);
            return zzgdn.zzh(zzt.BUFFERED);
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zziW)).booleanValue()) {
            Uri parse = Uri.parse(str);
            String encodedQuery = parse.getEncodedQuery();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            clearQuery.appendQueryParameter("pa", Integer.toString(i));
            str2 = C0810OooO0o.OooO0oo(String.valueOf(clearQuery.build()), d9.i.c, encodedQuery);
        } else {
            str2 = str;
        }
        zzfjo zzfjo = new zzfjo(this, i, j, str);
        if (j == 0) {
            zzgdz zzgdz = this.zzc;
            return zzgdn.zzn(zzgdz.zzb(new zzfjn(this, str2)), zzfjo, zzgdz);
        }
        zzgdz zzgdz2 = this.zzc;
        return zzgdn.zzn(zzgdz2.zzc(new zzfjm(this, str2), j, TimeUnit.MILLISECONDS), zzfjo, zzgdz2);
    }

    public final C5537OooOoOO zzd(String str) {
        try {
            return zze(str, 0, 1);
        } catch (NullPointerException | RejectedExecutionException unused) {
            return zzgdn.zzh(zzt.PERMANENT_FAILURE);
        }
    }
}
