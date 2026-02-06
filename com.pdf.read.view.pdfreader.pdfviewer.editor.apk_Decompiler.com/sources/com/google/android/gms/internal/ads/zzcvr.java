package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzdz;
import com.google.android.gms.ads.internal.zzv;
import java.util.List;
import org.json.JSONException;

public final class zzcvr extends zzdz {
    private final String zza;
    @Nullable
    private final String zzb;
    private final String zzc;
    @Nullable
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;
    @Nullable
    private final zzedr zzh;
    private final Bundle zzi;
    private final double zzj;

    public zzcvr(@Nullable zzfca zzfca, String str, zzedr zzedr, @Nullable zzfcd zzfcd, String str2) {
        String str3 = null;
        this.zzb = zzfca == null ? null : zzfca.zzab;
        this.zzc = str2;
        this.zzd = zzfcd == null ? null : zzfcd.zzb;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzfca != null) {
            try {
                str3 = zzfca.zzv.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = str3 != null ? str3 : str;
        this.zze = zzedr.zzc();
        this.zzh = zzedr;
        this.zzj = zzfca == null ? 0.0d : zzfca.zzaz;
        this.zzf = zzv.zzD().currentTimeMillis() / 1000;
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzgY)).booleanValue() || zzfcd == null) {
            this.zzi = new Bundle();
        } else {
            this.zzi = zzfcd.zzk;
        }
        this.zzg = (!((Boolean) zzbd.zzc().zzb(zzbde.zzjG)).booleanValue() || zzfcd == null || TextUtils.isEmpty(zzfcd.zzi)) ? "" : zzfcd.zzi;
    }

    public final double zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzf;
    }

    public final Bundle zze() {
        return this.zzi;
    }

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzv zzf() {
        zzedr zzedr = this.zzh;
        if (zzedr != null) {
            return zzedr.zza();
        }
        return null;
    }

    public final String zzg() {
        return this.zza;
    }

    public final String zzh() {
        return this.zzc;
    }

    @Nullable
    public final String zzi() {
        return this.zzb;
    }

    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzg;
    }

    @Nullable
    public final String zzl() {
        return this.zzd;
    }
}
