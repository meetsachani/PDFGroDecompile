package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzfbx extends zzbwe {
    private final zzfbn zza;
    private final zzfbd zzb;
    /* access modifiers changed from: private */
    public final zzfco zzc;
    /* access modifiers changed from: private */
    @Nullable
    public zzdon zzd;
    private boolean zze = false;

    public zzfbx(zzfbn zzfbn, zzfbd zzfbd, zzfco zzfco) {
        this.zza = zzfbn;
        this.zzb = zzfbd;
        this.zzc = zzfco;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean zzy() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.zzdon r0 = r1.zzd     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.zze()     // Catch:{ all -> 0x000e }
            if (r0 != 0) goto L_0x0010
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzy():boolean");
    }

    public final Bundle zzb() {
        Preconditions.checkMainThread("getAdMetadata can only be called from the UI thread.");
        zzdon zzdon = this.zzd;
        return zzdon != null ? zzdon.zza() : new Bundle();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.ads.internal.client.zzea zzc() throws android.os.RemoteException {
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
            com.google.android.gms.internal.ads.zzdon r0 = r2.zzd     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzc():com.google.android.gms.ads.internal.client.zzea");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String zzd() throws android.os.RemoteException {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzdon r0 = r2.zzd     // Catch:{ all -> 0x0015 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzd():java.lang.String");
    }

    public final void zze() throws RemoteException {
        zzf((IObjectWrapper) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: android.content.Context} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzf(com.google.android.gms.dynamic.IObjectWrapper r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "destroy must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.zzfbd r0 = r2.zzb     // Catch:{ all -> 0x0025 }
            r1 = 0
            r0.zzg(r1)     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.zzdon r0 = r2.zzd     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0027
            if (r3 != 0) goto L_0x0013
            goto L_0x001a
        L_0x0013:
            java.lang.Object r3 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r3)     // Catch:{ all -> 0x0025 }
            r1 = r3
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x0025 }
        L_0x001a:
            com.google.android.gms.internal.ads.zzdon r3 = r2.zzd     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.zzcwx r3 = r3.zzn()     // Catch:{ all -> 0x0025 }
            r3.zza(r1)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return
        L_0x0025:
            r3 = move-exception
            goto L_0x0029
        L_0x0027:
            monitor-exit(r2)
            return
        L_0x0029:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzf(com.google.android.gms.dynamic.IObjectWrapper):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzfN)).booleanValue() == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0045, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (java.util.regex.Pattern.matches(r1, r0) != false) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzg(com.google.android.gms.internal.ads.zzbwj r5) throws android.os.RemoteException {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "loadAd must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x0020 }
            java.lang.String r0 = r5.zzb     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzfL     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0020 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0020 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0020 }
            if (r1 == 0) goto L_0x002c
            if (r0 != 0) goto L_0x0019
            goto L_0x002c
        L_0x0019:
            boolean r0 = java.util.regex.Pattern.matches(r1, r0)     // Catch:{ RuntimeException -> 0x0022 }
            if (r0 == 0) goto L_0x002c
            goto L_0x0044
        L_0x0020:
            r5 = move-exception
            goto L_0x0062
        L_0x0022:
            r0 = move-exception
            java.lang.String r1 = "NonagonUtil.isPatternMatched"
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ all -> 0x0020 }
            r2.zzw(r0, r1)     // Catch:{ all -> 0x0020 }
        L_0x002c:
            boolean r0 = r4.zzy()     // Catch:{ all -> 0x0020 }
            if (r0 == 0) goto L_0x0046
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzfN     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0020 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0020 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0020 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0020 }
            if (r0 != 0) goto L_0x0046
        L_0x0044:
            monitor-exit(r4)
            return
        L_0x0046:
            com.google.android.gms.internal.ads.zzfbf r0 = new com.google.android.gms.internal.ads.zzfbf     // Catch:{ all -> 0x0020 }
            r1 = 0
            r0.<init>(r1)     // Catch:{ all -> 0x0020 }
            r4.zzd = r1     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.zzfbn r1 = r4.zza     // Catch:{ all -> 0x0020 }
            r2 = 1
            r1.zzj(r2)     // Catch:{ all -> 0x0020 }
            com.google.android.gms.ads.internal.client.zzm r2 = r5.zza     // Catch:{ all -> 0x0020 }
            java.lang.String r5 = r5.zzb     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.zzfbv r3 = new com.google.android.gms.internal.ads.zzfbv     // Catch:{ all -> 0x0020 }
            r3.<init>(r4)     // Catch:{ all -> 0x0020 }
            r1.zzb(r2, r5, r0, r3)     // Catch:{ all -> 0x0020 }
            monitor-exit(r4)
            return
        L_0x0062:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzg(com.google.android.gms.internal.ads.zzbwj):void");
    }

    public final void zzh() {
        zzi((IObjectWrapper) null);
    }

    public final synchronized void zzi(IObjectWrapper iObjectWrapper) {
        Preconditions.checkMainThread("pause must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzn().zzb(iObjectWrapper == null ? null : (Context) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    public final void zzj() {
        zzk((IObjectWrapper) null);
    }

    public final synchronized void zzk(IObjectWrapper iObjectWrapper) {
        Preconditions.checkMainThread("resume must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzn().zzc(iObjectWrapper == null ? null : (Context) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    public final void zzl(zzcb zzcb) {
        Preconditions.checkMainThread("setAdMetadataListener can only be called from the UI thread.");
        if (zzcb == null) {
            this.zzb.zzg((OnAdMetadataChangedListener) null);
        } else {
            this.zzb.zzg(new zzfbw(this, zzcb));
        }
    }

    public final synchronized void zzm(String str) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setCustomData");
        this.zzc.zzb = str;
    }

    public final synchronized void zzn(boolean z) {
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");
        this.zze = z;
    }

    public final void zzo(zzbwi zzbwi) throws RemoteException {
        Preconditions.checkMainThread("setRewardedVideoAdListener can only be called from the UI thread.");
        this.zzb.zzm(zzbwi);
    }

    public final synchronized void zzp(String str) throws RemoteException {
        Preconditions.checkMainThread("setUserId must be called on the main UI thread.");
        this.zzc.zza = str;
    }

    public final synchronized void zzq() throws RemoteException {
        zzr((IObjectWrapper) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzr(@androidx.annotation.Nullable com.google.android.gms.dynamic.IObjectWrapper r3) throws android.os.RemoteException {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "showAd must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch:{ all -> 0x001a }
            com.google.android.gms.internal.ads.zzdon r0 = r2.zzd     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0025
            r0 = 0
            if (r3 != 0) goto L_0x000e
            goto L_0x001c
        L_0x000e:
            java.lang.Object r3 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r3)     // Catch:{ all -> 0x001a }
            boolean r1 = r3 instanceof android.app.Activity     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x001c
            r0 = r3
            android.app.Activity r0 = (android.app.Activity) r0     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r3 = move-exception
            goto L_0x0027
        L_0x001c:
            com.google.android.gms.internal.ads.zzdon r3 = r2.zzd     // Catch:{ all -> 0x001a }
            boolean r1 = r2.zze     // Catch:{ all -> 0x001a }
            r3.zzh(r1, r0)     // Catch:{ all -> 0x001a }
            monitor-exit(r2)
            return
        L_0x0025:
            monitor-exit(r2)
            return
        L_0x0027:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbx.zzr(com.google.android.gms.dynamic.IObjectWrapper):void");
    }

    public final boolean zzs() throws RemoteException {
        Preconditions.checkMainThread("isLoaded must be called on the main UI thread.");
        return zzy();
    }

    public final boolean zzt() {
        zzdon zzdon = this.zzd;
        return zzdon != null && zzdon.zzg();
    }

    public final void zzu(zzbwd zzbwd) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.zzb.zzn(zzbwd);
    }
}
