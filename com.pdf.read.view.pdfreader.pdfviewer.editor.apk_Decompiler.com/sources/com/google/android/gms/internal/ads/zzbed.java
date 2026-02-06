package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1662OooOO0o;

public final class zzbed extends C1651OooO {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    @Nullable
    private Context zzc;
    @Nullable
    private zzdsj zzd;
    @Nullable
    private C1662OooOO0o zze;
    @Nullable
    private C1653OooO0O0 zzf;

    public static /* synthetic */ void zzb(zzbed zzbed, int i) {
        zzdsj zzdsj = zzbed.zzd;
        if (zzdsj != null) {
            zzdsi zza2 = zzdsj.zza();
            zza2.zzb("action", "cct_nav");
            zza2.zzb("cct_navs", String.valueOf(i));
            zza2.zzj();
        }
    }

    /* access modifiers changed from: private */
    public final void zzf(@Nullable Context context) {
        String Wja3o2vx62;
        if (this.zzf == null && context != null && (Wja3o2vx62 = C1653OooO0O0.Wja3o2vx62(context, (List) null, false)) != null && !Wja3o2vx62.equals(context.getPackageName())) {
            C1653OooO0O0.HISPj7KHQ7(context, Wja3o2vx62, this);
        }
    }

    public final void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull C1653OooO0O0 oooO0O0) {
        this.zzf = oooO0O0;
        oooO0O0.DxDJysLV5r();
        this.zze = oooO0O0.eyd3OXAZgV(new zzbec(this));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    @Nullable
    public final C1662OooOO0o zza() {
        if (this.zze == null) {
            zzcaf.zza.execute(new zzbeb(this));
        }
        return this.zze;
    }

    public final void zzd(Context context, zzdsj zzdsj) {
        if (!this.zzb.getAndSet(true)) {
            this.zzc = context;
            this.zzd = zzdsj;
            zzf(context);
        }
    }

    public final void zze(int i) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzeS)).booleanValue() && this.zzd != null) {
            zzcaf.zza.execute(new zzbea(this, i));
        }
    }
}
