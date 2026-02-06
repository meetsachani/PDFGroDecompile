package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class zzavm implements zzavp {
    @Nullable
    private static zzavm zzb;
    volatile long zza = 0;
    private final Context zzc;
    private final zzfpv zzd;
    private final zzfqc zze;
    private final zzfqe zzf;
    private final zzawr zzg;
    /* access modifiers changed from: private */
    public final zzfoi zzh;
    private final Executor zzi;
    private final zzfqb zzj;
    private final CountDownLatch zzk;
    private final zzaxg zzl;
    @Nullable
    private final zzawy zzm;
    @Nullable
    private final zzawp zzn;
    /* access modifiers changed from: private */
    public final Object zzo = new Object();
    /* access modifiers changed from: private */
    public volatile boolean zzp;
    private volatile boolean zzq = false;
    private final int zzr;

    public zzavm(@NonNull Context context, @NonNull zzfoi zzfoi, @NonNull zzfpv zzfpv, @NonNull zzfqc zzfqc, @NonNull zzfqe zzfqe, @NonNull zzawr zzawr, @NonNull Executor executor, @NonNull zzfod zzfod, int i, @Nullable zzaxg zzaxg, @Nullable zzawy zzawy, @Nullable zzawp zzawp) {
        this.zzc = context;
        this.zzh = zzfoi;
        this.zzd = zzfpv;
        this.zze = zzfqc;
        this.zzf = zzfqe;
        this.zzg = zzawr;
        this.zzi = executor;
        this.zzr = i;
        this.zzl = zzaxg;
        this.zzm = zzawy;
        this.zzn = zzawp;
        this.zzq = false;
        this.zzk = new CountDownLatch(1);
        this.zzj = new zzavk(this, zzfod);
    }

    public static synchronized zzavm zza(@NonNull Context context, @NonNull zzarx zzarx, boolean z) {
        zzavm zzs;
        synchronized (zzavm.class) {
            zzfoj zzc2 = zzfok.zzc();
            zzc2.zza(zzarx.zzf());
            zzc2.zzg(zzarx.zzi());
            zzs = zzs(context, Executors.newCachedThreadPool(), zzc2.zzh(), z);
        }
        return zzs;
    }

    public static /* bridge */ /* synthetic */ void zzj(zzavm zzavm) {
        String str;
        String str2;
        int length;
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        zzfpu zzu = zzavm.zzu(1);
        if (zzu != null) {
            String zzk2 = zzu.zza().zzk();
            str = zzu.zza().zzj();
            str2 = zzk2;
        } else {
            str2 = null;
            str = null;
        }
        try {
            Context context = zzavm.zzc;
            int i = zzavm.zzr;
            zzfoi zzfoi = zzavm.zzh;
            zzfpz zza2 = zzfos.zza(context, 1, i, str2, str, "1", zzfoi);
            byte[] bArr = zza2.zzb;
            if (bArr == null || (length = bArr.length) == 0) {
                zzfoi.zzd(IronSourceConstants.errorCode_adClosed, System.currentTimeMillis() - currentTimeMillis);
                zzavm.zzk.countDown();
            }
            try {
                zzayp zzb2 = zzayp.zzb(zzgxz.zzv(bArr, 0, length), zzgyr.zza());
                if (!zzb2.zzc().zzk().isEmpty() && !zzb2.zzc().zzj().isEmpty()) {
                    if (zzb2.zzd().zzA().length != 0) {
                        zzfpu zzu2 = zzavm.zzu(1);
                        if (zzu2 != null) {
                            zzays zza3 = zzu2.zza();
                            if (zzb2.zzc().zzk().equals(zza3.zzk())) {
                                if (!zzb2.zzc().zzj().equals(zza3.zzj())) {
                                }
                            }
                        }
                        zzfqb zzfqb = zzavm.zzj;
                        int i2 = zza2.zzc;
                        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzcD)).booleanValue()) {
                            z = zzavm.zzd.zza(zzb2, zzfqb);
                        } else if (i2 == 3) {
                            z = zzavm.zze.zza(zzb2);
                        } else {
                            if (i2 == 4) {
                                z = zzavm.zze.zzb(zzb2, zzfqb);
                            }
                            zzavm.zzh.zzd(4009, System.currentTimeMillis() - currentTimeMillis);
                            zzavm.zzk.countDown();
                        }
                        if (z) {
                            zzfpu zzu3 = zzavm.zzu(1);
                            if (zzu3 != null) {
                                if (zzavm.zzf.zzc(zzu3)) {
                                    zzavm.zzq = true;
                                }
                                zzavm.zza = System.currentTimeMillis() / 1000;
                            }
                            zzavm.zzk.countDown();
                        }
                        zzavm.zzh.zzd(4009, System.currentTimeMillis() - currentTimeMillis);
                        zzavm.zzk.countDown();
                    }
                }
                zzavm.zzh.zzd(IronSourceConstants.errorCode_destroy, System.currentTimeMillis() - currentTimeMillis);
            } catch (NullPointerException unused) {
                zzavm.zzh.zzd(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, System.currentTimeMillis() - currentTimeMillis);
            }
            zzavm.zzk.countDown();
        } catch (zzgzw e) {
            zzavm.zzh.zzc(4002, System.currentTimeMillis() - currentTimeMillis, e);
        } catch (Throwable th) {
            zzavm.zzk.countDown();
            throw th;
        }
    }

    private static synchronized zzavm zzs(@NonNull Context context, @NonNull Executor executor, zzfok zzfok, boolean z) {
        zzavm zzavm;
        zzawp zzawp;
        zzfok zzfok2;
        Context context2 = context;
        Executor executor2 = executor;
        synchronized (zzavm.class) {
            try {
                if (zzb == null) {
                    zzfoi zza2 = zzfoi.zza(context2, executor2, z);
                    zzawa zzc2 = ((Boolean) zzbd.zzc().zzb(zzbde.zzdG)).booleanValue() ? zzawa.zzc(context) : null;
                    zzaxg zzd2 = ((Boolean) zzbd.zzc().zzb(zzbde.zzdH)).booleanValue() ? zzaxg.zzd(context, executor) : null;
                    zzawy zzawy = ((Boolean) zzbd.zzc().zzb(zzbde.zzcV)).booleanValue() ? new zzawy() : null;
                    if (((Boolean) zzbd.zzc().zzb(zzbde.zzdd)).booleanValue()) {
                        zzawp = new zzawp();
                        zzfok2 = zzfok;
                    } else {
                        zzfok2 = zzfok;
                        zzawp = null;
                    }
                    zzfoz zzc3 = zzfoz.zzc(context2, executor2, zza2, zzfok2);
                    zzawq zzawq = new zzawq(context2);
                    zzawr zzawr = new zzawr(zzfok, zzc3, new zzaxe(context2, zzawq), zzawq, zzc2, zzd2, zzawy, zzawp);
                    int zzb2 = zzfpi.zzb(context2, zza2);
                    zzfod zzfod = new zzfod();
                    zzavm zzavm2 = new zzavm(context, zza2, new zzfpv(context2, zzb2), new zzfqc(context2, zzb2, new zzavj(zza2), ((Boolean) zzbd.zzc().zzb(zzbde.zzcF)).booleanValue()), new zzfqe(context, zzawr, zza2, zzfod, false), zzawr, executor, zzfod, zzb2, zzd2, zzawy, zzawp);
                    zzb = zzavm2;
                    zzavm2.zzm();
                    zzb.zzp();
                }
                zzavm = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzavm;
    }

    private final void zzt() {
        zzaxg zzaxg = this.zzl;
        if (zzaxg != null) {
            zzaxg.zzh();
        }
    }

    private final zzfpu zzu(int i) {
        if (!zzfpi.zza(this.zzr)) {
            return null;
        }
        return ((Boolean) zzbd.zzc().zzb(zzbde.zzcD)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
    }

    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zze(context, str, view, (Activity) null);
    }

    public final String zze(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfol zza2 = this.zzf.zza();
        if (zza2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zza3 = zza2.zza(context, (String) null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - currentTimeMillis, zza3, (Map) null);
        return zza3;
    }

    public final String zzf(Context context) {
        zzt();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfol zza2 = this.zzf.zza();
        if (zza2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzc2 = zza2.zzc(context, (String) null);
        this.zzh.zzf(5001, System.currentTimeMillis() - currentTimeMillis, zzc2, (Map) null);
        return zzc2;
    }

    public final String zzg(Context context) {
        return "19";
    }

    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcV)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfol zza2 = this.zzf.zza();
        if (zza2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzb2 = zza2.zzb(context, (String) null, view, activity);
        this.zzh.zzf(5002, System.currentTimeMillis() - currentTimeMillis, zzb2, (Map) null);
        return zzb2;
    }

    public final void zzk(@Nullable MotionEvent motionEvent) {
        zzfol zza2 = this.zzf.zza();
        if (zza2 != null) {
            try {
                zza2.zzd((String) null, motionEvent);
            } catch (zzfqd e) {
                this.zzh.zzc(e.zza(), -1, e);
            }
        }
    }

    public final void zzl(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzmt)).booleanValue() && (displayMetrics = this.zzc.getResources().getDisplayMetrics()) != null) {
            float f = (float) i;
            float f2 = displayMetrics.density;
            float f3 = (float) i2;
            float f4 = f3;
            MotionEvent obtain = MotionEvent.obtain(0, 0, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain);
            obtain.recycle();
            float f5 = displayMetrics.density;
            MotionEvent obtain2 = MotionEvent.obtain(0, 0, 2, f * f5, f4 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain2);
            obtain2.recycle();
            float f6 = displayMetrics.density;
            MotionEvent obtain3 = MotionEvent.obtain(0, (long) i3, 1, f * f6, f4 * f6, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain3);
            obtain3.recycle();
        }
    }

    public final synchronized void zzm() {
        long currentTimeMillis = System.currentTimeMillis();
        zzfpu zzu = zzu(1);
        if (zzu == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - currentTimeMillis);
        } else if (this.zzf.zzc(zzu)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzawp zzawp = this.zzn;
        if (zzawp != null) {
            zzawp.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    public final void zzo(@Nullable View view) {
        this.zzg.zzd(view);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzp() {
        /*
            r5 = this;
            boolean r0 = r5.zzp
            if (r0 != 0) goto L_0x0043
            java.lang.Object r0 = r5.zzo
            monitor-enter(r0)
            boolean r1 = r5.zzp     // Catch:{ all -> 0x001d }
            if (r1 != 0) goto L_0x003f
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001d }
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            long r3 = r5.zza     // Catch:{ all -> 0x001d }
            long r1 = r1 - r3
            r3 = 3600(0xe10, double:1.7786E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x001f
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x001d:
            r1 = move-exception
            goto L_0x0041
        L_0x001f:
            com.google.android.gms.internal.ads.zzfqe r1 = r5.zzf     // Catch:{ all -> 0x001d }
            com.google.android.gms.internal.ads.zzfpu r1 = r1.zzb()     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x002d
            boolean r1 = r1.zzd(r3)     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x003f
        L_0x002d:
            int r1 = r5.zzr     // Catch:{ all -> 0x001d }
            boolean r1 = com.google.android.gms.internal.ads.zzfpi.zza(r1)     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x003f
            java.util.concurrent.Executor r1 = r5.zzi     // Catch:{ all -> 0x001d }
            com.google.android.gms.internal.ads.zzavl r2 = new com.google.android.gms.internal.ads.zzavl     // Catch:{ all -> 0x001d }
            r2.<init>(r5)     // Catch:{ all -> 0x001d }
            r1.execute(r2)     // Catch:{ all -> 0x001d }
        L_0x003f:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x0041:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r1
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzavm.zzp():void");
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }
}
