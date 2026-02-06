package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbk;
import com.google.android.gms.ads.internal.client.zzbn;
import com.google.android.gms.ads.internal.client.zzbw;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zzco;
import com.google.android.gms.ads.internal.client.zzcs;
import com.google.android.gms.ads.internal.client.zzcv;
import com.google.android.gms.ads.internal.client.zzdt;
import com.google.android.gms.ads.internal.client.zzed;
import com.google.android.gms.ads.internal.client.zzeh;
import com.google.android.gms.ads.internal.client.zzgc;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.concurrent.ExecutionException;

public final class zzeke extends zzbw implements zzcyp {
    private final Context zza;
    private final zzeym zzb;
    private final String zzc;
    private final zzeky zzd;
    private zzr zze;
    private final zzfcu zzf;
    private final VersionInfoParcel zzg;
    private final zzdsj zzh;
    /* access modifiers changed from: private */
    @Nullable
    public zzcos zzi;

    public zzeke(Context context, zzr zzr, String str, zzeym zzeym, zzeky zzeky, VersionInfoParcel versionInfoParcel, zzdsj zzdsj) {
        this.zza = context;
        this.zzb = zzeym;
        this.zze = zzr;
        this.zzc = str;
        this.zzd = zzeky;
        this.zzf = zzeym.zzf();
        this.zzg = versionInfoParcel;
        this.zzh = zzdsj;
        zzeym.zzo(this);
    }

    private final synchronized void zzg(zzr zzr) {
        zzfcu zzfcu = this.zzf;
        zzfcu.zzt(zzr);
        zzfcu.zzz(this.zze.zzn);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0033, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean zzi(com.google.android.gms.ads.internal.client.zzm r5) throws android.os.RemoteException {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.zzn()     // Catch:{ all -> 0x000d }
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = "loadAd must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x000d }
            goto L_0x000f
        L_0x000d:
            r5 = move-exception
            goto L_0x0049
        L_0x000f:
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x000d }
            android.content.Context r0 = r4.zza     // Catch:{ all -> 0x000d }
            boolean r1 = com.google.android.gms.ads.internal.util.zzs.zzI(r0)     // Catch:{ all -> 0x000d }
            r2 = 0
            if (r1 == 0) goto L_0x0035
            com.google.android.gms.ads.internal.client.zzc r1 = r5.zzs     // Catch:{ all -> 0x000d }
            if (r1 != 0) goto L_0x0035
            int r5 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000d }
            java.lang.String r5 = "Failed to load the ad because app ID is missing."
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r5)     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.zzeky r5 = r4.zzd     // Catch:{ all -> 0x000d }
            if (r5 == 0) goto L_0x0032
            r0 = 4
            com.google.android.gms.ads.internal.client.zze r0 = com.google.android.gms.internal.ads.zzfdx.zzd(r0, r2, r2)     // Catch:{ all -> 0x000d }
            r5.zzdD(r0)     // Catch:{ all -> 0x000d }
        L_0x0032:
            monitor-exit(r4)
            r5 = 0
            return r5
        L_0x0035:
            boolean r1 = r5.zzf     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.zzfdt.zza(r0, r1)     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.zzeym r0 = r4.zzb     // Catch:{ all -> 0x000d }
            java.lang.String r1 = r4.zzc     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.zzekd r3 = new com.google.android.gms.internal.ads.zzekd     // Catch:{ all -> 0x000d }
            r3.<init>(r4)     // Catch:{ all -> 0x000d }
            boolean r5 = r0.zzb(r5, r1, r2, r3)     // Catch:{ all -> 0x000d }
            monitor-exit(r4)
            return r5
        L_0x0049:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzi(com.google.android.gms.ads.internal.client.zzm):boolean");
    }

    private final boolean zzn() {
        boolean z;
        if (((Boolean) zzbfc.zzf.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlE)).booleanValue()) {
                z = true;
                return this.zzg.clientJarVersion >= ((Integer) zzbd.zzc().zzb(zzbde.zzlF)).intValue() || !z;
            }
        }
        z = false;
        if (this.zzg.clientJarVersion >= ((Integer) zzbd.zzc().zzb(zzbde.zzlF)).intValue()) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043 A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzA() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfc.zzg     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzlC     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r0 = r3.zzg     // Catch:{ all -> 0x0038 }
            int r0 = r0.clientJarVersion     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzlG     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0038 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0038 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0038 }
            if (r0 >= r1) goto L_0x003f
            goto L_0x003a
        L_0x0038:
            r0 = move-exception
            goto L_0x004f
        L_0x003a:
            java.lang.String r0 = "pause must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x0038 }
        L_0x003f:
            com.google.android.gms.internal.ads.zzcos r0 = r3.zzi     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.zzcwx r0 = r0.zzn()     // Catch:{ all -> 0x0038 }
            r1 = 0
            r0.zzb(r1)     // Catch:{ all -> 0x0038 }
            monitor-exit(r3)
            return
        L_0x004d:
            monitor-exit(r3)
            return
        L_0x004f:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzA():void");
    }

    public final synchronized void zzB() {
        Preconditions.checkMainThread("recordManualImpression must be called on the main UI thread.");
        zzcos zzcos = this.zzi;
        if (zzcos != null) {
            zzcos.zzh();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043 A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzC() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfc.zzh     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzlA     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r0 = r3.zzg     // Catch:{ all -> 0x0038 }
            int r0 = r0.clientJarVersion     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzlG     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0038 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0038 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0038 }
            if (r0 >= r1) goto L_0x003f
            goto L_0x003a
        L_0x0038:
            r0 = move-exception
            goto L_0x004f
        L_0x003a:
            java.lang.String r0 = "resume must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x0038 }
        L_0x003f:
            com.google.android.gms.internal.ads.zzcos r0 = r3.zzi     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.zzcwx r0 = r0.zzn()     // Catch:{ all -> 0x0038 }
            r1 = 0
            r0.zzc(r1)     // Catch:{ all -> 0x0038 }
            monitor-exit(r3)
            return
        L_0x004d:
            monitor-exit(r3)
            return
        L_0x004f:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzC():void");
    }

    public final void zzD(zzbh zzbh) {
        if (zzn()) {
            Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
        }
        this.zzb.zzn(zzbh);
    }

    public final void zzE(zzbk zzbk) {
        if (zzn()) {
            Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
        }
        this.zzd.zzj(zzbk);
    }

    public final void zzF(zzcb zzcb) {
        Preconditions.checkMainThread("setAdMetadataListener must be called on the main UI thread.");
    }

    public final synchronized void zzG(zzr zzr) {
        Preconditions.checkMainThread("setAdSize must be called on the main UI thread.");
        this.zzf.zzt(zzr);
        this.zze = zzr;
        zzcos zzcos = this.zzi;
        if (zzcos != null) {
            zzcos.zzi(this.zzb.zzc(), zzr);
        }
    }

    public final void zzH(zzco zzco) {
        if (zzn()) {
            Preconditions.checkMainThread("setAppEventListener must be called on the main UI thread.");
        }
        this.zzd.zzm(zzco);
    }

    public final void zzI(zzbaz zzbaz) {
    }

    public final void zzJ(zzx zzx) {
    }

    public final void zzK(zzcv zzcv) {
    }

    public final void zzL(zzeh zzeh) {
    }

    public final void zzM(boolean z) {
    }

    public final void zzN(zzbtz zzbtz) {
    }

    public final synchronized void zzO(boolean z) {
        try {
            if (zzn()) {
                Preconditions.checkMainThread("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.zzf.zzC(z);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzP(zzbdz zzbdz) {
        Preconditions.checkMainThread("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.zzb.zzp(zzbdz);
    }

    public final void zzQ(zzdt zzdt) {
        if (zzn()) {
            Preconditions.checkMainThread("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!zzdt.zzf()) {
                this.zzh.zze();
            }
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzf("Error in making CSI ping for reporting paid event callback", e);
        }
        this.zzd.zzl(zzdt);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzR(long r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzfcu r0 = r2.zzf     // Catch:{ all -> 0x0019 }
            r0.zzH(r3)     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.zzcos r0 = r2.zzi     // Catch:{ all -> 0x0019 }
            if (r0 == 0) goto L_0x001b
            com.google.android.gms.internal.ads.zzcuu r1 = r0.zzl()     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x001b
            com.google.android.gms.internal.ads.zzcuu r0 = r0.zzl()     // Catch:{ all -> 0x0019 }
            r0.zzb(r3)     // Catch:{ all -> 0x0019 }
            monitor-exit(r2)
            return
        L_0x0019:
            r3 = move-exception
            goto L_0x001d
        L_0x001b:
            monitor-exit(r2)
            return
        L_0x001d:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzR(long):void");
    }

    public final void zzS(zzbuc zzbuc, String str) {
    }

    public final void zzT(String str) {
    }

    public final void zzU(zzbwi zzbwi) {
    }

    public final void zzV(String str) {
    }

    public final synchronized void zzW(zzgc zzgc) {
        try {
            if (zzn()) {
                Preconditions.checkMainThread("setVideoOptions must be called on the main UI thread.");
            }
            this.zzf.zzK(zzgc);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zzY(IObjectWrapper iObjectWrapper) {
    }

    public final void zzZ() {
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:4|(1:8)|11|12|13|14|15|16|17|18) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x003b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zza() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzeym r0 = r3.zzb     // Catch:{ all -> 0x002a }
            boolean r0 = r0.zzs()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x004a
            com.google.android.gms.internal.ads.zzfcu r0 = r3.zzf     // Catch:{ all -> 0x002a }
            com.google.android.gms.ads.internal.client.zzr r1 = r0.zzi()     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.zzcos r2 = r3.zzi     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x002c
            boolean r2 = r0.zzW()     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x002c
            android.content.Context r1 = r3.zza     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.zzcos r2 = r3.zzi     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.zzfcb r2 = r2.zzg()     // Catch:{ all -> 0x002a }
            java.util.List r2 = java.util.Collections.singletonList(r2)     // Catch:{ all -> 0x002a }
            com.google.android.gms.ads.internal.client.zzr r1 = com.google.android.gms.internal.ads.zzfdc.zza(r1, r2)     // Catch:{ all -> 0x002a }
            goto L_0x002c
        L_0x002a:
            r0 = move-exception
            goto L_0x0051
        L_0x002c:
            r3.zzg(r1)     // Catch:{ all -> 0x002a }
            r1 = 1
            r0.zzy(r1)     // Catch:{ all -> 0x002a }
            com.google.android.gms.ads.internal.client.zzm r0 = r0.zzg()     // Catch:{ RemoteException -> 0x003b }
            r3.zzi(r0)     // Catch:{ RemoteException -> 0x003b }
            goto L_0x0042
        L_0x003b:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x002a }
            java.lang.String r0 = "Failed to refresh the banner ad."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x002a }
        L_0x0042:
            com.google.android.gms.internal.ads.zzfcu r0 = r3.zzf     // Catch:{ all -> 0x002a }
            r1 = 0
            r0.zzy(r1)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)
            return
        L_0x004a:
            com.google.android.gms.internal.ads.zzeym r0 = r3.zzb     // Catch:{ all -> 0x002a }
            r0.zzl()     // Catch:{ all -> 0x002a }
            monitor-exit(r3)
            return
        L_0x0051:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zza():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean zzaa() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.zzcos r0 = r1.zzi     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.zzs()     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            monitor-exit(r1)
            r0 = 1
            return r0
        L_0x000e:
            r0 = move-exception
            goto L_0x0013
        L_0x0010:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0013:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzaa():boolean");
    }

    public final synchronized boolean zzab() {
        return this.zzb.zza();
    }

    public final boolean zzac() {
        return false;
    }

    public final synchronized boolean zzad(zzm zzm) throws RemoteException {
        zzg(this.zze);
        return zzi(zzm);
    }

    public final synchronized void zzae(zzcs zzcs) {
        Preconditions.checkMainThread("setCorrelationIdProvider must be called on the main UI thread");
        this.zzf.zzY(zzcs);
    }

    public final synchronized void zzb() throws ExecutionException, InterruptedException {
        zzeym zzeym = this.zzb;
        if (zzeym.zzs()) {
            zzeym.zzq();
        } else {
            zzeym.zzm();
        }
    }

    public final synchronized long zzc() {
        zzcos zzcos = this.zzi;
        if (zzcos == null || zzcos.zzl() == null) {
            return this.zzf.zzb();
        }
        return zzcos.zzl().zza();
    }

    public final Bundle zze() {
        Preconditions.checkMainThread("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    public final synchronized zzr zzh() {
        Preconditions.checkMainThread("getAdSize must be called on the main UI thread.");
        zzcos zzcos = this.zzi;
        if (zzcos != null) {
            return zzfdc.zza(this.zza, Collections.singletonList(zzcos.zzf()));
        }
        return this.zzf.zzi();
    }

    public final zzbk zzj() {
        return this.zzd.zzg();
    }

    public final zzco zzk() {
        return this.zzd.zzi();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.ads.internal.client.zzea zzl() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzgW     // Catch:{ all -> 0x001e }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x001e }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x001e }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x001e }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x001e }
            if (r0 != 0) goto L_0x0014
            goto L_0x0020
        L_0x0014:
            com.google.android.gms.internal.ads.zzcos r0 = r2.zzi     // Catch:{ all -> 0x001e }
            if (r0 == 0) goto L_0x0020
            com.google.android.gms.internal.ads.zzcvr r0 = r0.zzm()     // Catch:{ all -> 0x001e }
            monitor-exit(r2)
            return r0
        L_0x001e:
            r0 = move-exception
            goto L_0x0023
        L_0x0020:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0023:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzl():com.google.android.gms.ads.internal.client.zzea");
    }

    @Nullable
    public final synchronized zzed zzm() {
        Preconditions.checkMainThread("getVideoController must be called from the main thread.");
        zzcos zzcos = this.zzi;
        if (zzcos == null) {
            return null;
        }
        return zzcos.zze();
    }

    public final IObjectWrapper zzo() {
        if (zzn()) {
            Preconditions.checkMainThread("getAdFrame must be called on the main UI thread.");
        }
        return ObjectWrapper.wrap(this.zzb.zzc());
    }

    public final synchronized String zzs() {
        return this.zzc;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String zzt() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzcos r0 = r2.zzi     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0017
            com.google.android.gms.internal.ads.zzcvr r1 = r0.zzm()     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0017
            com.google.android.gms.internal.ads.zzcvr r0 = r0.zzm()     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = r0.zzg()     // Catch:{ all -> 0x0015 }
            monitor-exit(r2)
            return r0
        L_0x0015:
            r0 = move-exception
            goto L_0x001a
        L_0x0017:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x001a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzt():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String zzu() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzcos r0 = r2.zzi     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0017
            com.google.android.gms.internal.ads.zzcvr r1 = r0.zzm()     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0017
            com.google.android.gms.internal.ads.zzcvr r0 = r0.zzm()     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = r0.zzg()     // Catch:{ all -> 0x0015 }
            monitor-exit(r2)
            return r0
        L_0x0015:
            r0 = move-exception
            goto L_0x001a
        L_0x0017:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x001a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzu():java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043 A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0048 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzy() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfc.zze     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzlB     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r0 = r3.zzg     // Catch:{ all -> 0x0038 }
            int r0 = r0.clientJarVersion     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzlG     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0038 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0038 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0038 }
            if (r0 >= r1) goto L_0x003f
            goto L_0x003a
        L_0x0038:
            r0 = move-exception
            goto L_0x004a
        L_0x003a:
            java.lang.String r0 = "destroy must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x0038 }
        L_0x003f:
            com.google.android.gms.internal.ads.zzcos r0 = r3.zzi     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x0048
            r0.zzb()     // Catch:{ all -> 0x0038 }
            monitor-exit(r3)
            return
        L_0x0048:
            monitor-exit(r3)
            return
        L_0x004a:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeke.zzy():void");
    }

    public final void zzz(zzm zzm, zzbn zzbn) {
    }
}
