package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

public final class zzawa {
    /* access modifiers changed from: private */
    public NetworkCapabilities zza;

    public zzawa(ConnectivityManager connectivityManager) {
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new zzavz(this));
            } catch (RuntimeException unused) {
                synchronized (zzawa.class) {
                    this.zza = null;
                }
            }
        }
    }

    public static zzawa zzc(Context context) {
        if (context != null) {
            return new zzawa((ConnectivityManager) context.getSystemService("connectivity"));
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002f, code lost:
        return -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long zza() {
        /*
            r3 = this;
            java.lang.Class<com.google.android.gms.internal.ads.zzawa> r0 = com.google.android.gms.internal.ads.zzawa.class
            monitor-enter(r0)
            android.net.NetworkCapabilities r1 = r3.zza     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x002e
            r2 = 4
            boolean r1 = r1.hasTransport(r2)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0014
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            r0 = 2
            return r0
        L_0x0012:
            r1 = move-exception
            goto L_0x0032
        L_0x0014:
            android.net.NetworkCapabilities r1 = r3.zza     // Catch:{ all -> 0x0012 }
            r2 = 1
            boolean r1 = r1.hasTransport(r2)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0021
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            r0 = 1
            return r0
        L_0x0021:
            android.net.NetworkCapabilities r1 = r3.zza     // Catch:{ all -> 0x0012 }
            r2 = 0
            boolean r1 = r1.hasTransport(r2)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x002e
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            r0 = 0
            return r0
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            r0 = -1
            return r0
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzawa.zza():long");
    }

    public final NetworkCapabilities zzb() {
        return this.zza;
    }
}
