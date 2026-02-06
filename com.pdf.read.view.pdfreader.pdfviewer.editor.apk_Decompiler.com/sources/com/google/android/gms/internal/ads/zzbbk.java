package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class zzbbk {
    private ScheduledFuture zza = null;
    private final Runnable zzb = new zzbbg(this);
    /* access modifiers changed from: private */
    public final Object zzc = new Object();
    /* access modifiers changed from: private */
    @Nullable
    public zzbbn zzd;
    @Nullable
    private Context zze;
    /* access modifiers changed from: private */
    @Nullable
    public zzbbq zzf;

    public static /* bridge */ /* synthetic */ void zzh(zzbbk zzbbk) {
        synchronized (zzbbk.zzc) {
            try {
                zzbbn zzbbn = zzbbk.zzd;
                if (zzbbn != null) {
                    if (zzbbn.isConnected() || zzbbk.zzd.isConnecting()) {
                        zzbbk.zzd.disconnect();
                    }
                    zzbbk.zzd = null;
                    zzbbk.zzf = null;
                    Binder.flushPendingCommands();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzl() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.zzc
            monitor-enter(r0)
            android.content.Context r1 = r3.zze     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x0023
            com.google.android.gms.internal.ads.zzbbn r1 = r3.zzd     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x000c
            goto L_0x0023
        L_0x000c:
            com.google.android.gms.internal.ads.zzbbi r1 = new com.google.android.gms.internal.ads.zzbbi     // Catch:{ all -> 0x0021 }
            r1.<init>(r3)     // Catch:{ all -> 0x0021 }
            com.google.android.gms.internal.ads.zzbbj r2 = new com.google.android.gms.internal.ads.zzbbj     // Catch:{ all -> 0x0021 }
            r2.<init>(r3)     // Catch:{ all -> 0x0021 }
            com.google.android.gms.internal.ads.zzbbn r1 = r3.zzd(r1, r2)     // Catch:{ all -> 0x0021 }
            r3.zzd = r1     // Catch:{ all -> 0x0021 }
            r1.checkAvailabilityAndConnect()     // Catch:{ all -> 0x0021 }
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            return
        L_0x0021:
            r1 = move-exception
            goto L_0x0025
        L_0x0023:
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            return
        L_0x0025:
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbbk.zzl():void");
    }

    public final long zza(zzbbo zzbbo) {
        synchronized (this.zzc) {
            try {
                if (this.zzf == null) {
                    return -2;
                }
                if (this.zzd.zzp()) {
                    long zze2 = this.zzf.zze(zzbbo);
                    return zze2;
                }
            } catch (RemoteException e) {
                int i = zze.zza;
                zzo.zzh("Unable to call into cache service.", e);
                return -2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzbbl zzb(zzbbo zzbbo) {
        synchronized (this.zzc) {
            if (this.zzf == null) {
                zzbbl zzbbl = new zzbbl();
                return zzbbl;
            }
            try {
                if (this.zzd.zzp()) {
                    zzbbl zzg = this.zzf.zzg(zzbbo);
                    return zzg;
                }
                zzbbl zzf2 = this.zzf.zzf(zzbbo);
                return zzf2;
            } catch (RemoteException e) {
                int i = zze.zza;
                zzo.zzh("Unable to call into cache service.", e);
                return new zzbbl();
            }
        }
    }

    public final synchronized zzbbn zzd(BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener) {
        return new zzbbn(this.zze, zzv.zzv().zzb(), baseConnectionCallbacks, baseOnConnectionFailedListener);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(android.content.Context r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Object r0 = r2.zzc
            monitor-enter(r0)
            android.content.Context r1 = r2.zze     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x000e
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return
        L_0x000c:
            r3 = move-exception
            goto L_0x004a
        L_0x000e:
            android.content.Context r3 = r3.getApplicationContext()     // Catch:{ all -> 0x000c }
            r2.zze = r3     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzez     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x000c }
            java.lang.Object r3 = r1.zzb(r3)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x000c }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x000c }
            if (r3 == 0) goto L_0x002a
            r2.zzl()     // Catch:{ all -> 0x000c }
            goto L_0x0048
        L_0x002a:
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzey     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x000c }
            java.lang.Object r3 = r1.zzb(r3)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x000c }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x000c }
            if (r3 == 0) goto L_0x0048
            com.google.android.gms.internal.ads.zzbbh r3 = new com.google.android.gms.internal.ads.zzbbh     // Catch:{ all -> 0x000c }
            r3.<init>(r2)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.zzazx r1 = com.google.android.gms.ads.internal.zzv.zzb()     // Catch:{ all -> 0x000c }
            r1.zzc(r3)     // Catch:{ all -> 0x000c }
        L_0x0048:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return
        L_0x004a:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbbk.zzi(android.content.Context):void");
    }

    public final void zzj() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzeA)).booleanValue()) {
            synchronized (this.zzc) {
                try {
                    zzl();
                    ScheduledFuture scheduledFuture = this.zza;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.zza = zzcaf.zzd.schedule(this.zzb, ((Long) zzbd.zzc().zzb(zzbde.zzeB)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
