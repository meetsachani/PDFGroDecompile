package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.mbridge.msdk.foundation.entity.b;

public final class zzdwl extends zzfrz {
    private final Context zza;
    private SensorManager zzb;
    private Sensor zzc;
    private long zzd;
    private int zze;
    private zzdwk zzf;
    private boolean zzg;

    public zzdwl(Context context) {
        super("ShakeDetector", b.JSON_KEY_ADS);
        this.zza = context;
    }

    public final void zza(SensorEvent sensorEvent) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjt)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = f / 9.80665f;
            float f3 = fArr[1] / 9.80665f;
            float f4 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((double) ((f4 * f4) + (f3 * f3) + (f2 * f2)))) >= ((Float) zzbd.zzc().zzb(zzbde.zzju)).floatValue()) {
                long currentTimeMillis = zzv.zzD().currentTimeMillis();
                if (this.zzd + ((long) ((Integer) zzbd.zzc().zzb(zzbde.zzjv)).intValue()) <= currentTimeMillis) {
                    if (this.zzd + ((long) ((Integer) zzbd.zzc().zzb(zzbde.zzjw)).intValue()) < currentTimeMillis) {
                        this.zze = 0;
                    }
                    zze.zza("Shake detected.");
                    this.zzd = currentTimeMillis;
                    int i = this.zze + 1;
                    this.zze = i;
                    zzdwk zzdwk = this.zzf;
                    if (zzdwk != null) {
                        if (i == ((Integer) zzbd.zzc().zzb(zzbde.zzjx)).intValue()) {
                            zzdvi zzdvi = (zzdvi) zzdwk;
                            zzdvi.zzh(new zzdvf(zzdvi), zzdvh.GESTURE);
                        }
                    }
                }
            }
        }
    }

    public final void zzb() {
        synchronized (this) {
            try {
                if (this.zzg) {
                    SensorManager sensorManager = this.zzb;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(this, this.zzc);
                        zze.zza("Stopped listening for shake gestures.");
                    }
                    this.zzg = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc() {
        /*
            r6 = this;
            monitor-enter(r6)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjt     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0017
            monitor-exit(r6)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r0 = move-exception
            goto L_0x006e
        L_0x0017:
            android.hardware.SensorManager r0 = r6.zzb     // Catch:{ all -> 0x0015 }
            r1 = 1
            if (r0 != 0) goto L_0x0039
            android.content.Context r0 = r6.zza     // Catch:{ all -> 0x0015 }
            java.lang.String r2 = "sensor"
            java.lang.Object r0 = r0.getSystemService(r2)     // Catch:{ all -> 0x0015 }
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0     // Catch:{ all -> 0x0015 }
            r6.zzb = r0     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0033
            java.lang.String r0 = "Shake detection failed to initialize. Failed to obtain accelerometer."
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0015 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x0015 }
            monitor-exit(r6)     // Catch:{ all -> 0x0015 }
            return
        L_0x0033:
            android.hardware.Sensor r0 = r0.getDefaultSensor(r1)     // Catch:{ all -> 0x0015 }
            r6.zzc = r0     // Catch:{ all -> 0x0015 }
        L_0x0039:
            boolean r0 = r6.zzg     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x006c
            android.hardware.SensorManager r0 = r6.zzb     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x006c
            android.hardware.Sensor r2 = r6.zzc     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x006c
            r3 = 2
            r0.registerListener(r6, r2, r3)     // Catch:{ all -> 0x0015 }
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ all -> 0x0015 }
            long r2 = r0.currentTimeMillis()     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjv     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r4.zzb(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0015 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0015 }
            long r4 = (long) r0     // Catch:{ all -> 0x0015 }
            long r2 = r2 - r4
            r6.zzd = r2     // Catch:{ all -> 0x0015 }
            r6.zzg = r1     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = "Listening for shake gestures."
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch:{ all -> 0x0015 }
        L_0x006c:
            monitor-exit(r6)     // Catch:{ all -> 0x0015 }
            return
        L_0x006e:
            monitor-exit(r6)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdwl.zzc():void");
    }

    public final void zzd(zzdwk zzdwk) {
        this.zzf = zzdwk;
    }
}
