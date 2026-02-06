package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zzfou implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    private final zzfpn zza;
    private final zzfph zzb;
    private final Object zzc = new Object();
    private boolean zzd = false;
    private boolean zze = false;

    public zzfou(@NonNull Context context, @NonNull Looper looper, @NonNull zzfph zzfph) {
        this.zzb = zzfph;
        this.zza = new zzfpn(context, looper, this, this, 12800000);
    }

    private final void zzb() {
        synchronized (this.zzc) {
            try {
                zzfpn zzfpn = this.zza;
                if (!zzfpn.isConnected()) {
                    if (zzfpn.isConnecting()) {
                    }
                    Binder.flushPendingCommands();
                }
                zzfpn.disconnect();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0022 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onConnected(@androidx.annotation.Nullable android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.Object r4 = r3.zzc
            monitor-enter(r4)
            boolean r0 = r3.zze     // Catch:{ all -> 0x0009 }
            if (r0 == 0) goto L_0x000b
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r0 = move-exception
            goto L_0x002d
        L_0x000b:
            r0 = 1
            r3.zze = r0     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzfpn r0 = r3.zza     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            com.google.android.gms.internal.ads.zzfps r0 = r0.zzp()     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            com.google.android.gms.internal.ads.zzfpl r1 = new com.google.android.gms.internal.ads.zzfpl     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            com.google.android.gms.internal.ads.zzfph r2 = r3.zzb     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            byte[] r2 = r2.zzaV()     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
            r0.zzg(r1)     // Catch:{ Exception -> 0x0022, all -> 0x0026 }
        L_0x0022:
            r3.zzb()     // Catch:{ all -> 0x0009 }
            goto L_0x002b
        L_0x0026:
            r0 = move-exception
            r3.zzb()     // Catch:{ all -> 0x0009 }
            throw r0     // Catch:{ all -> 0x0009 }
        L_0x002b:
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            return
        L_0x002d:
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfou.onConnected(android.os.Bundle):void");
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
    }

    public final void onConnectionSuspended(int i) {
    }

    public final void zza() {
        synchronized (this.zzc) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    this.zza.checkAvailabilityAndConnect();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
