package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;

public abstract class zzup extends zzug {
    private final HashMap zza = new HashMap();
    @Nullable
    private Handler zzb;
    @Nullable
    private zzhj zzc;

    public abstract void zzA(Object obj, zzvj zzvj, zzbl zzbl);

    public final void zzB(Object obj, zzvj zzvj) {
        HashMap hashMap = this.zza;
        zzdd.zzd(!hashMap.containsKey(obj));
        zzum zzum = new zzum(this, obj);
        zzun zzun = new zzun(this, obj);
        hashMap.put(obj, new zzuo(zzvj, zzum, zzun));
        Handler handler = this.zzb;
        handler.getClass();
        zzvj.zzh(handler, zzun);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzvj.zzg(handler2, zzun);
        zzvj.zzm(zzum, this.zzc, zzb());
        if (!zzu()) {
            zzvj.zzi(zzum);
        }
    }

    public final void zzj() {
        for (zzuo zzuo : this.zza.values()) {
            zzuo.zza.zzi(zzuo.zzb);
        }
    }

    public final void zzl() {
        for (zzuo zzuo : this.zza.values()) {
            zzuo.zza.zzk(zzuo.zzb);
        }
    }

    public void zzn(@Nullable zzhj zzhj) {
        this.zzc = zzhj;
        this.zzb = zzex.zzy((Handler.Callback) null);
    }

    public void zzq() {
        HashMap hashMap = this.zza;
        for (zzuo zzuo : hashMap.values()) {
            zzvj zzvj = zzuo.zza;
            zzvj.zzp(zzuo.zzb);
            zzun zzun = zzuo.zzc;
            zzvj.zzs(zzun);
            zzvj.zzr(zzun);
        }
        hashMap.clear();
    }

    public int zzw(Object obj, int i) {
        return 0;
    }

    public long zzx(Object obj, long j, @Nullable zzvh zzvh) {
        return j;
    }

    @Nullable
    public zzvh zzy(Object obj, zzvh zzvh) {
        throw null;
    }

    public void zzz() throws IOException {
        for (zzuo zzuo : this.zza.values()) {
            zzuo.zza.zzz();
        }
    }
}
