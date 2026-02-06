package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzcev extends zzcbh {
    private final zzccc zzc;
    @Nullable
    private zzcew zzd;
    private Uri zze;
    private zzcbg zzf;
    private boolean zzg = false;
    private int zzh = 1;

    public zzcev(Context context, zzccc zzccc) {
        super(context);
        this.zzc = zzccc;
        zzccc.zza(this);
    }

    public static /* synthetic */ void zzi(zzcev zzcev) {
        zzcbg zzcbg = zzcev.zzf;
        if (zzcbg != null) {
            if (!zzcev.zzg) {
                zzcbg.zzg();
                zzcev.zzg = true;
            }
            zzcev.zzf.zze();
        }
    }

    public static /* synthetic */ void zzk(zzcev zzcev) {
        zzcbg zzcbg = zzcev.zzf;
        if (zzcbg != null) {
            zzcbg.zzd();
        }
    }

    public static /* synthetic */ void zzl(zzcev zzcev) {
        zzcbg zzcbg = zzcev.zzf;
        if (zzcbg != null) {
            zzcbg.zzf();
        }
    }

    private final boolean zzm() {
        int i = this.zzh;
        return (i == 1 || i == 2 || this.zzd == null) ? false : true;
    }

    private final void zzv(int i) {
        if (i == 4) {
            this.zzc.zzc();
            this.zzb.zzb();
        } else if (this.zzh == 4) {
            this.zzc.zze();
            this.zzb.zzc();
        }
        this.zzh = i;
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(zzcev.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    public final int zza() {
        return 0;
    }

    public final int zzb() {
        return zzm() ? 0 : -1;
    }

    public final int zzc() {
        return zzm() ? 0 : -1;
    }

    public final int zzd() {
        return 0;
    }

    public final int zze() {
        return 0;
    }

    public final long zzf() {
        return 0;
    }

    public final long zzg() {
        return 0;
    }

    public final long zzh() {
        return 0;
    }

    public final String zzj() {
        return "ImmersivePlayer";
    }

    public final void zzn() {
        if (this.zzd != null) {
            this.zzb.zza();
        }
    }

    public final void zzo() {
        zze.zza("AdImmersivePlayerView pause");
        if (zzm() && this.zzd.zzd()) {
            this.zzd.zza();
            zzv(5);
            zzs.zza.post(new zzceu(this));
        }
    }

    public final void zzp() {
        zze.zza("AdImmersivePlayerView play");
        if (zzm()) {
            this.zzd.zzb();
            zzv(4);
            this.zza.zzb();
            zzs.zza.post(new zzcet(this));
        }
    }

    public final void zzq(int i) {
        zze.zza("AdImmersivePlayerView seek " + i);
    }

    public final void zzr(zzcbg zzcbg) {
        this.zzf = zzcbg;
    }

    public final void zzs(@Nullable String str) {
        if (str != null) {
            Uri parse = Uri.parse(str);
            this.zze = parse;
            this.zzd = new zzcew(parse.toString());
            zzv(3);
            zzs.zza.post(new zzces(this));
        }
    }

    public final void zzt() {
        zze.zza("AdImmersivePlayerView stop");
        zzcew zzcew = this.zzd;
        if (zzcew != null) {
            zzcew.zzc();
            this.zzd = null;
            zzv(1);
        }
        this.zzc.zzd();
    }

    public final void zzu(float f, float f2) {
    }
}
