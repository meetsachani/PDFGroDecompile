package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class zzel {
    @Nullable
    private static zzel zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    private final CopyOnWriteArrayList zzc = new CopyOnWriteArrayList();
    private final Object zzd = new Object();
    private int zze = 0;
    private boolean zzf;

    private zzel(Context context) {
        Executor zza2 = zzde.zza();
        this.zzb = zza2;
        zza2.execute(new zzee(this, context));
    }

    public static synchronized zzel zzb(Context context) {
        zzel zzel;
        synchronized (zzel.class) {
            try {
                if (zza == null) {
                    zza = new zzel(context);
                }
                zzel = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzel;
    }

    public static /* synthetic */ void zzd(zzel zzel, Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (!(type == 4 || type == 5)) {
                                if (type != 6) {
                                    i = type != 9 ? 8 : 7;
                                }
                                i = 5;
                            }
                        }
                        i = 2;
                    }
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            i = 3;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i = 4;
                            break;
                        case 13:
                            break;
                        case 18:
                            break;
                        case 20:
                            if (Build.VERSION.SDK_INT >= 29) {
                                i = 9;
                                break;
                            }
                            break;
                        default:
                            i = 6;
                            break;
                    }
                } else {
                    i = 1;
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i != 5) {
            zzel.zzh(i);
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            zzef zzef = new zzef(zzel);
            telephonyManager.registerTelephonyCallback(zzel.zzb, zzef);
            telephonyManager.unregisterTelephonyCallback(zzef);
        } catch (RuntimeException unused2) {
            zzel.zzh(5);
        }
    }

    private final void zzg() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzc;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzeh zzeh = (zzeh) it2.next();
            if (zzeh.zzc()) {
                copyOnWriteArrayList.remove(zzeh);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        if (r3.hasNext() == false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0024, code lost:
        ((com.google.android.gms.internal.ads.zzeh) r3.next()).zzb();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(int r3) {
        /*
            r2 = this;
            r2.zzg()
            java.lang.Object r0 = r2.zzd
            monitor-enter(r0)
            boolean r1 = r2.zzf     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0012
            int r1 = r2.zze     // Catch:{ all -> 0x0010 }
            if (r1 != r3) goto L_0x0012
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x002f
        L_0x0012:
            r1 = 1
            r2.zzf = r1     // Catch:{ all -> 0x0010 }
            r2.zze = r3     // Catch:{ all -> 0x0010 }
            java.util.concurrent.CopyOnWriteArrayList r3 = r2.zzc     // Catch:{ all -> 0x0010 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
        L_0x001e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x002e
            java.lang.Object r0 = r3.next()
            com.google.android.gms.internal.ads.zzeh r0 = (com.google.android.gms.internal.ads.zzeh) r0
            r0.zzb()
            goto L_0x001e
        L_0x002e:
            return
        L_0x002f:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzel.zzh(int):void");
    }

    public final int zza() {
        int i;
        synchronized (this.zzd) {
            i = this.zze;
        }
        return i;
    }

    public final void zzf(zzzn zzzn, Executor executor) {
        boolean z;
        zzg();
        zzeh zzeh = new zzeh(this, zzzn, executor);
        synchronized (this.zzd) {
            this.zzc.add(zzeh);
            z = this.zzf;
        }
        if (z) {
            zzeh.zzb();
        }
    }
}
