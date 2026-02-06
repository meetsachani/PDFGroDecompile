package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzek;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzn;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbuh {
    private static zzbza zza;
    private final Context zzb;
    private final AdFormat zzc;
    @Nullable
    private final zzek zzd;
    @Nullable
    private final String zze;

    public zzbuh(Context context, AdFormat adFormat, @Nullable zzek zzek, @Nullable String str) {
        this.zzb = context;
        this.zzc = adFormat;
        this.zzd = zzek;
        this.zze = str;
    }

    @Nullable
    public static zzbza zza(Context context) {
        zzbza zzbza;
        synchronized (zzbuh.class) {
            try {
                if (zza == null) {
                    zza = zzbb.zza().zzt(context, new zzbpm());
                }
                zzbza = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbza;
    }

    public final void zzb(QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzm zza2;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = this.zzb;
        zzbza zza3 = zza(context);
        if (zza3 == null) {
            queryInfoGenerationCallback.onFailure("Internal Error, query info generator is null.");
            return;
        }
        IObjectWrapper wrap = ObjectWrapper.wrap(context);
        zzek zzek = this.zzd;
        if (zzek == null) {
            zzn zzn = new zzn();
            zzn.zzg(currentTimeMillis);
            zza2 = zzn.zza();
        } else {
            zzek.zzp(currentTimeMillis);
            zza2 = zzq.zza.zza(context, zzek);
        }
        try {
            zza3.zzf(wrap, new zzbze(this.zze, this.zzc.name(), (zzr) null, zza2, 0, (String) null), new zzbug(this, queryInfoGenerationCallback));
        } catch (RemoteException unused) {
            queryInfoGenerationCallback.onFailure("Internal Error.");
        }
    }
}
