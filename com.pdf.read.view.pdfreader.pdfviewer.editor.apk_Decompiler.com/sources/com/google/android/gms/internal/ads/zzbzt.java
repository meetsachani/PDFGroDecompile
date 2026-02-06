package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzg;

public final class zzbzt {
    long zza = -1;
    long zzb = -1;
    int zzc = -1;
    int zzd = -1;
    long zze = 0;
    final String zzf;
    int zzg = 0;
    int zzh = 0;
    int zzi = 0;
    private final Object zzj = new Object();
    private final zzg zzk;

    public zzbzt(String str, zzg zzg2) {
        this.zzf = str;
        this.zzk = zzg2;
    }

    private final void zzi() {
        if (((Boolean) zzbfl.zza.zze()).booleanValue()) {
            synchronized (this.zzj) {
                this.zzc--;
                this.zzd--;
            }
        }
    }

    public final int zza() {
        int i;
        synchronized (this.zzj) {
            i = this.zzi;
        }
        return i;
    }

    public final Bundle zzb(Context context, String str) {
        Bundle bundle;
        boolean z;
        synchronized (this.zzj) {
            try {
                bundle = new Bundle();
                if (!this.zzk.zzN()) {
                    bundle.putString(SDKAnalyticsEvents.PARAMETER_SESSION_ID, this.zzf);
                }
                bundle.putLong("basets", this.zzb);
                bundle.putLong("currts", this.zza);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", this.zzc);
                bundle.putInt("preqs_in_session", this.zzd);
                bundle.putLong("time_in_session", this.zze);
                bundle.putInt("pclick", this.zzg);
                bundle.putInt("pimp", this.zzh);
                Context zza2 = zzbwa.zza(context);
                int identifier = zza2.getResources().getIdentifier("Theme.Translucent", "style", "android");
                z = false;
                if (identifier == 0) {
                    int i = zze.zza;
                    zzo.zzi("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                } else {
                    if (identifier == zza2.getPackageManager().getActivityInfo(new ComponentName(zza2.getPackageName(), AdActivity.CLASS_NAME), 0).theme) {
                        z = true;
                    } else {
                        int i2 = zze.zza;
                        zzo.zzi("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                int i3 = zze.zza;
                zzo.zzj("Fail to fetch AdActivity theme");
                zzo.zzi("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            } catch (Throwable th) {
                throw th;
            }
            bundle.putBoolean("support_transparent_background", z);
            bundle.putInt("consent_form_action_identifier", zza());
        }
        return bundle;
    }

    public final void zzc() {
        synchronized (this.zzj) {
            this.zzg++;
        }
    }

    public final void zzd() {
        synchronized (this.zzj) {
            this.zzh++;
        }
    }

    public final void zze() {
        zzi();
    }

    public final void zzf() {
        zzi();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0080, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzg(com.google.android.gms.ads.internal.client.zzm r11, long r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.zzj
            monitor-enter(r0)
            com.google.android.gms.ads.internal.util.zzg r1 = r10.zzk     // Catch:{ all -> 0x0033 }
            long r2 = r1.zzd()     // Catch:{ all -> 0x0033 }
            com.google.android.gms.common.util.Clock r4 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ all -> 0x0033 }
            long r4 = r4.currentTimeMillis()     // Catch:{ all -> 0x0033 }
            long r6 = r10.zzb     // Catch:{ all -> 0x0033 }
            r8 = -1
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x0040
            long r2 = r4 - r2
            com.google.android.gms.internal.ads.zzbcv r6 = com.google.android.gms.internal.ads.zzbde.zzbh     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbdc r7 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0033 }
            java.lang.Object r6 = r7.zzb(r6)     // Catch:{ all -> 0x0033 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0033 }
            long r6 = r6.longValue()     // Catch:{ all -> 0x0033 }
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x0035
            r2 = -1
            r10.zzd = r2     // Catch:{ all -> 0x0033 }
            goto L_0x003b
        L_0x0033:
            r11 = move-exception
            goto L_0x0081
        L_0x0035:
            int r2 = r1.zzc()     // Catch:{ all -> 0x0033 }
            r10.zzd = r2     // Catch:{ all -> 0x0033 }
        L_0x003b:
            r10.zzb = r12     // Catch:{ all -> 0x0033 }
            r10.zza = r12     // Catch:{ all -> 0x0033 }
            goto L_0x0042
        L_0x0040:
            r10.zza = r12     // Catch:{ all -> 0x0033 }
        L_0x0042:
            com.google.android.gms.internal.ads.zzbcv r12 = com.google.android.gms.internal.ads.zzbde.zzdS     // Catch:{ all -> 0x0033 }
            com.google.android.gms.internal.ads.zzbdc r13 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0033 }
            java.lang.Object r12 = r13.zzb(r12)     // Catch:{ all -> 0x0033 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0033 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0033 }
            r13 = 1
            if (r12 != 0) goto L_0x0064
            android.os.Bundle r11 = r11.zzc     // Catch:{ all -> 0x0033 }
            if (r11 == 0) goto L_0x0064
            java.lang.String r12 = "gw"
            r2 = 2
            int r11 = r11.getInt(r12, r2)     // Catch:{ all -> 0x0033 }
            if (r11 != r13) goto L_0x0064
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x0064:
            int r11 = r10.zzc     // Catch:{ all -> 0x0033 }
            int r11 = r11 + r13
            r10.zzc = r11     // Catch:{ all -> 0x0033 }
            int r11 = r10.zzd     // Catch:{ all -> 0x0033 }
            int r11 = r11 + r13
            r10.zzd = r11     // Catch:{ all -> 0x0033 }
            if (r11 != 0) goto L_0x0078
            r11 = 0
            r10.zze = r11     // Catch:{ all -> 0x0033 }
            r1.zzz(r4)     // Catch:{ all -> 0x0033 }
            goto L_0x007f
        L_0x0078:
            long r11 = r1.zze()     // Catch:{ all -> 0x0033 }
            long r4 = r4 - r11
            r10.zze = r4     // Catch:{ all -> 0x0033 }
        L_0x007f:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x0081:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbzt.zzg(com.google.android.gms.ads.internal.client.zzm, long):void");
    }

    public final void zzh() {
        synchronized (this.zzj) {
            this.zzi++;
        }
    }
}
