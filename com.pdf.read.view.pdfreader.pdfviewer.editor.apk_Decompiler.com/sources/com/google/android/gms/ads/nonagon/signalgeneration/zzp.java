package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbfj;
import com.google.android.gms.internal.ads.zzdsd;
import com.google.android.gms.internal.ads.zzdso;
import com.google.firebase.analytics.FirebaseAnalytics;

public final class zzp extends QueryInfoGenerationCallback {
    private final zzo zza;
    private final zzdso zzb;
    private final boolean zzc;
    private final int zzd;
    private final long zze = zzv.zzD().currentTimeMillis();
    @Nullable
    private final Boolean zzf;

    public zzp(zzo zzo, boolean z, int i, @Nullable Boolean bool, zzdso zzdso) {
        this.zza = zzo;
        this.zzc = z;
        this.zzd = i;
        this.zzf = bool;
        this.zzb = zzdso;
    }

    private static long zza() {
        return ((Long) zzbfj.zzh.zze()).longValue() + zzv.zzD().currentTimeMillis();
    }

    private final long zzb() {
        return zzv.zzD().currentTimeMillis() - this.zze;
    }

    public final void onFailure(String str) {
        Pair pair = new Pair("sgf_reason", str);
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair(FirebaseAnalytics.Param.AD_FORMAT, AdFormat.BANNER.name());
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        Pair pair6 = new Pair("lat_ms", Long.toString(zzb()));
        int i = this.zzd;
        Pair pair7 = new Pair("sgpc_rn", Integer.toString(i));
        Pair pair8 = new Pair("sgpc_lsu", String.valueOf(this.zzf));
        boolean z = this.zzc;
        zzaa.zzd(this.zzb, (zzdsd) null, "sgpcf", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tpc", true != z ? "0" : "1"));
        this.zza.zzf(z, new zzq((QueryInfo) null, str, zza(), i));
    }

    public final void onSuccess(QueryInfo queryInfo) {
        Pair pair = new Pair("se", "query_g");
        Pair pair2 = new Pair(FirebaseAnalytics.Param.AD_FORMAT, AdFormat.BANNER.name());
        Pair pair3 = new Pair("rtype", Integer.toString(6));
        Pair pair4 = new Pair("scar", "true");
        Pair pair5 = new Pair("lat_ms", Long.toString(zzb()));
        int i = this.zzd;
        Pair pair6 = new Pair("sgpc_rn", Integer.toString(i));
        Pair pair7 = new Pair("sgpc_lsu", String.valueOf(this.zzf));
        boolean z = this.zzc;
        zzaa.zzd(this.zzb, (zzdsd) null, "sgpcs", pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("tpc", true != z ? "0" : "1"));
        this.zza.zzf(z, new zzq(queryInfo, "", zza(), i));
    }
}
