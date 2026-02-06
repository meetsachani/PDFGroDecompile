package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class zzcyv extends zzdbt {
    private final ScheduledExecutorService zzb;
    private final Clock zzc;
    private final zzdsj zzd;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private boolean zzi = false;
    @Nullable
    private ScheduledFuture zzj;
    @Nullable
    private ScheduledFuture zzk;

    public zzcyv(ScheduledExecutorService scheduledExecutorService, Clock clock, zzdsj zzdsj) {
        super(Collections.emptySet());
        this.zzb = scheduledExecutorService;
        this.zzc = clock;
        this.zzd = zzdsj;
    }

    private final synchronized void zzf(long j) {
        try {
            ScheduledFuture scheduledFuture = this.zzj;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.zzj.cancel(false);
            }
            this.zze = this.zzc.elapsedRealtime() + j;
            this.zzj = this.zzb.schedule(new zzcys(this, (zzcyu) null), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzg(long j) {
        try {
            ScheduledFuture scheduledFuture = this.zzk;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.zzk.cancel(false);
            }
            this.zzf = this.zzc.elapsedRealtime() + j;
            this.zzk = this.zzb.schedule(new zzcyt(this, (zzcyu) null), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zza() {
        this.zzi = false;
        zzf(0);
    }

    public final synchronized void zzb() {
        try {
            if (!this.zzi) {
                ScheduledFuture scheduledFuture = this.zzj;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    this.zzg = -1;
                } else {
                    this.zzj.cancel(false);
                    this.zzg = this.zze - this.zzc.elapsedRealtime();
                }
                ScheduledFuture scheduledFuture2 = this.zzk;
                if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                    this.zzh = -1;
                } else {
                    this.zzk.cancel(false);
                    this.zzh = this.zzf - this.zzc.elapsedRealtime();
                }
                this.zzi = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzc() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        try {
            if (this.zzi) {
                if (this.zzg > 0 && (scheduledFuture2 = this.zzj) != null && scheduledFuture2.isCancelled()) {
                    zzf(this.zzg);
                }
                if (this.zzh > 0 && (scheduledFuture = this.zzk) != null && scheduledFuture.isCancelled()) {
                    zzg(this.zzh);
                }
                this.zzi = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzd(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "In scheduleRefresh: "
            monitor-enter(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0033 }
            r1.<init>(r0)     // Catch:{ all -> 0x0033 }
            r1.append(r7)     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0033 }
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch:{ all -> 0x0033 }
            if (r7 > 0) goto L_0x0016
            goto L_0x008b
        L_0x0016:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0033 }
            long r1 = (long) r7     // Catch:{ all -> 0x0033 }
            long r0 = r0.toMillis(r1)     // Catch:{ all -> 0x0033 }
            boolean r7 = r6.zzi     // Catch:{ all -> 0x0033 }
            if (r7 == 0) goto L_0x0035
            long r2 = r6.zzg     // Catch:{ all -> 0x0033 }
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L_0x002e
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r0 = r2
        L_0x002f:
            r6.zzg = r0     // Catch:{ all -> 0x0033 }
            monitor-exit(r6)
            return
        L_0x0033:
            r7 = move-exception
            goto L_0x0092
        L_0x0035:
            com.google.android.gms.common.util.Clock r7 = r6.zzc     // Catch:{ all -> 0x0033 }
            long r2 = r7.elapsedRealtime()     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbcv r7 = com.google.android.gms.internal.ads.zzbde.zznE     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0033 }
            java.lang.Object r7 = r4.zzb(r7)     // Catch:{ all -> 0x0033 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0033 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0033 }
            if (r7 == 0) goto L_0x007f
            long r4 = r6.zze     // Catch:{ all -> 0x0033 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x0058
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x008b
        L_0x0058:
            r6.zzf(r0)     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbcv r7 = com.google.android.gms.internal.ads.zzbde.zznQ     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbdc r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0033 }
            java.lang.Object r7 = r0.zzb(r7)     // Catch:{ all -> 0x0033 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0033 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0033 }
            if (r7 == 0) goto L_0x008b
            com.google.android.gms.internal.ads.zzdsj r7 = r6.zzd     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzdsi r7 = r7.zza()     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = "action"
            java.lang.String r1 = "rtnc"
            r7.zzb(r0, r1)     // Catch:{ all -> 0x0033 }
            r7.zzi()     // Catch:{ all -> 0x0033 }
            monitor-exit(r6)
            return
        L_0x007f:
            long r4 = r6.zze     // Catch:{ all -> 0x0033 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x008d
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x008b
            goto L_0x008d
        L_0x008b:
            monitor-exit(r6)
            return
        L_0x008d:
            r6.zzf(r0)     // Catch:{ all -> 0x0033 }
            monitor-exit(r6)
            return
        L_0x0092:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcyv.zzd(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0074, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zze(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "In scheduleShowRefreshedAd: "
            monitor-enter(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r1.<init>(r0)     // Catch:{ all -> 0x0032 }
            r1.append(r7)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch:{ all -> 0x0032 }
            if (r7 > 0) goto L_0x0015
            goto L_0x0073
        L_0x0015:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0032 }
            long r1 = (long) r7     // Catch:{ all -> 0x0032 }
            long r0 = r0.toMillis(r1)     // Catch:{ all -> 0x0032 }
            boolean r7 = r6.zzi     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x0034
            long r2 = r6.zzh     // Catch:{ all -> 0x0032 }
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L_0x002d
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r0 = r2
        L_0x002e:
            r6.zzh = r0     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x0032:
            r7 = move-exception
            goto L_0x007a
        L_0x0034:
            com.google.android.gms.common.util.Clock r7 = r6.zzc     // Catch:{ all -> 0x0032 }
            long r2 = r7.elapsedRealtime()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.zzbcv r7 = com.google.android.gms.internal.ads.zzbde.zznE     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0032 }
            java.lang.Object r7 = r4.zzb(r7)     // Catch:{ all -> 0x0032 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0032 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x0067
            long r4 = r6.zzf     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L_0x0057
            java.lang.String r7 = "In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs"
            com.google.android.gms.ads.internal.util.zze.zza(r7)     // Catch:{ all -> 0x0032 }
        L_0x0057:
            long r4 = r6.zzf     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x0062
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x0073
        L_0x0062:
            r6.zzg(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x0067:
            long r4 = r6.zzf     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x0075
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x0073
            goto L_0x0075
        L_0x0073:
            monitor-exit(r6)
            return
        L_0x0075:
            r6.zzg(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x007a:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcyv.zze(int):void");
    }
}
