package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.mbridge.msdk.foundation.entity.b;

public final class zzduu extends zzfrz {
    private final SensorManager zza;
    private final Sensor zzb;
    private float zzc = 0.0f;
    private Float zzd = Float.valueOf(0.0f);
    private long zze = zzv.zzD().currentTimeMillis();
    private int zzf = 0;
    private boolean zzg = false;
    private boolean zzh = false;
    private zzdut zzi = null;
    private boolean zzj = false;

    public zzduu(Context context) {
        super("FlickDetector", b.JSON_KEY_ADS);
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.zza = sensorManager;
        if (sensorManager != null) {
            this.zzb = sensorManager.getDefaultSensor(4);
        } else {
            this.zzb = null;
        }
    }

    public final void zza(SensorEvent sensorEvent) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjy)).booleanValue()) {
            long currentTimeMillis = zzv.zzD().currentTimeMillis();
            if (this.zze + ((long) ((Integer) zzbd.zzc().zzb(zzbde.zzjA)).intValue()) < currentTimeMillis) {
                this.zzf = 0;
                this.zze = currentTimeMillis;
                this.zzg = false;
                this.zzh = false;
                this.zzc = this.zzd.floatValue();
            }
            Float valueOf = Float.valueOf(this.zzd.floatValue() + (sensorEvent.values[1] * 4.0f));
            this.zzd = valueOf;
            float floatValue = valueOf.floatValue();
            float f = this.zzc;
            zzbcv zzbcv = zzbde.zzjz;
            if (floatValue > ((Float) zzbd.zzc().zzb(zzbcv)).floatValue() + f) {
                this.zzc = this.zzd.floatValue();
                this.zzh = true;
            } else if (this.zzd.floatValue() < this.zzc - ((Float) zzbd.zzc().zzb(zzbcv)).floatValue()) {
                this.zzc = this.zzd.floatValue();
                this.zzg = true;
            }
            if (this.zzd.isInfinite()) {
                this.zzd = Float.valueOf(0.0f);
                this.zzc = 0.0f;
            }
            if (this.zzg && this.zzh) {
                zze.zza("Flick detected.");
                this.zze = currentTimeMillis;
                int i = this.zzf + 1;
                this.zzf = i;
                this.zzg = false;
                this.zzh = false;
                zzdut zzdut = this.zzi;
                if (zzdut != null) {
                    if (i == ((Integer) zzbd.zzc().zzb(zzbde.zzjB)).intValue()) {
                        zzdvi zzdvi = (zzdvi) zzdut;
                        zzdvi.zzh(new zzdvg(zzdvi), zzdvh.GESTURE);
                    }
                }
            }
        }
    }

    public final void zzb() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (!(!this.zzj || (sensorManager = this.zza) == null || (sensor = this.zzb) == null)) {
                    sensorManager.unregisterListener(this, sensor);
                    this.zzj = false;
                    zze.zza("Stopped listening for flick gestures.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r3.zza == null) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (r3.zzb != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0039, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        r0 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Flick detection failed to initialize. Failed to obtain gyroscope.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0041, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjy     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0017
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r0 = move-exception
            goto L_0x0042
        L_0x0017:
            boolean r0 = r3.zzj     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x002f
            android.hardware.SensorManager r0 = r3.zza     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x002f
            android.hardware.Sensor r1 = r3.zzb     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x002f
            r2 = 2
            r0.registerListener(r3, r1, r2)     // Catch:{ all -> 0x0015 }
            r0 = 1
            r3.zzj = r0     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = "Listening for flick gestures."
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch:{ all -> 0x0015 }
        L_0x002f:
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            android.hardware.SensorManager r0 = r3.zza
            if (r0 == 0) goto L_0x003a
            android.hardware.Sensor r0 = r3.zzb
            if (r0 != 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            return
        L_0x003a:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r0 = "Flick detection failed to initialize. Failed to obtain gyroscope."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)
            return
        L_0x0042:
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzduu.zzc():void");
    }

    public final void zzd(zzdut zzdut) {
        this.zzi = zzdut;
    }
}
