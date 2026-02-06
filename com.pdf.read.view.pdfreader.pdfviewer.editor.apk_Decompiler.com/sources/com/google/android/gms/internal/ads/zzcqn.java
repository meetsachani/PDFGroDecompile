package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

public final class zzcqn implements zzcxm, zzcws {
    private final Context zza;
    @Nullable
    private final zzcfg zzb;
    private final zzfca zzc;
    private final VersionInfoParcel zzd;
    @Nullable
    private zzedh zze;
    private boolean zzf;
    private final zzedf zzg;

    public zzcqn(Context context, @Nullable zzcfg zzcfg, zzfca zzfca, VersionInfoParcel versionInfoParcel, zzedf zzedf) {
        this.zza = context;
        this.zzb = zzcfg;
        this.zzc = zzfca;
        this.zzd = versionInfoParcel;
        this.zzg = zzedf;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.OoooOo0.OooOOo, java.util.Map] */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d1, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void zza() {
        /*
            r14 = this;
            monitor-enter(r14)
            com.google.android.gms.internal.ads.zzfca r0 = r14.zzc     // Catch:{ all -> 0x0047 }
            boolean r1 = r0.zzT     // Catch:{ all -> 0x0047 }
            if (r1 != 0) goto L_0x0009
            goto L_0x00d0
        L_0x0009:
            com.google.android.gms.internal.ads.zzcfg r1 = r14.zzb     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x00d0
            android.content.Context r2 = r14.zza     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedc r3 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            boolean r2 = r3.zzl(r2)     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x00d0
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r2 = r14.zzd     // Catch:{ all -> 0x0047 }
            int r3 = r2.buddyApkVersion     // Catch:{ all -> 0x0047 }
            int r2 = r2.clientJarVersion     // Catch:{ all -> 0x0047 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r4.<init>()     // Catch:{ all -> 0x0047 }
            r4.append(r3)     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = "."
            r4.append(r3)     // Catch:{ all -> 0x0047 }
            r4.append(r2)     // Catch:{ all -> 0x0047 }
            java.lang.String r6 = r4.toString()     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzfcz r2 = r0.zzV     // Catch:{ all -> 0x0047 }
            java.lang.String r10 = r2.zza()     // Catch:{ all -> 0x0047 }
            int r2 = r2.zzc()     // Catch:{ all -> 0x0047 }
            r3 = 1
            if (r2 != r3) goto L_0x004a
            com.google.android.gms.internal.ads.zzedd r2 = com.google.android.gms.internal.ads.zzedd.zzc     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzede r4 = com.google.android.gms.internal.ads.zzede.DEFINED_BY_JAVASCRIPT     // Catch:{ all -> 0x0047 }
            r12 = r2
            r11 = r4
            goto L_0x0058
        L_0x0047:
            r0 = move-exception
            goto L_0x00d2
        L_0x004a:
            int r2 = r0.zze     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedd r4 = com.google.android.gms.internal.ads.zzedd.HTML_DISPLAY     // Catch:{ all -> 0x0047 }
            if (r2 != r3) goto L_0x0055
            com.google.android.gms.internal.ads.zzede r2 = com.google.android.gms.internal.ads.zzede.ONE_PIXEL     // Catch:{ all -> 0x0047 }
        L_0x0052:
            r11 = r2
            r12 = r4
            goto L_0x0058
        L_0x0055:
            com.google.android.gms.internal.ads.zzede r2 = com.google.android.gms.internal.ads.zzede.BEGIN_TO_RENDER     // Catch:{ all -> 0x0047 }
            goto L_0x0052
        L_0x0058:
            java.lang.String r13 = r0.zzal     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedc r5 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            android.webkit.WebView r7 = r1.zzG()     // Catch:{ all -> 0x0047 }
            java.lang.String r8 = ""
            java.lang.String r9 = "javascript"
            com.google.android.gms.internal.ads.zzedh r0 = r5.zza(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0047 }
            r14.zze = r0     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x00d0
            com.google.android.gms.internal.ads.zzfll r0 = r0.zza()     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzfB     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0047 }
            java.lang.Object r2 = r4.zzb(r2)     // Catch:{ all -> 0x0047 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0047 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x00ab
            com.google.android.gms.internal.ads.zzedc r2 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            android.webkit.WebView r4 = r1.zzG()     // Catch:{ all -> 0x0047 }
            r2.zzj(r0, r4)     // Catch:{ all -> 0x0047 }
            java.util.List r2 = r1.zzV()     // Catch:{ all -> 0x0047 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0047 }
        L_0x0097:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0047 }
            if (r4 == 0) goto L_0x00b6
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0047 }
            android.view.View r4 = (android.view.View) r4     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedc r5 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            r5.zzg(r0, r4)     // Catch:{ all -> 0x0047 }
            goto L_0x0097
        L_0x00ab:
            android.view.View r2 = r1.zzF()     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedc r4 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            r4.zzj(r0, r2)     // Catch:{ all -> 0x0047 }
        L_0x00b6:
            com.google.android.gms.internal.ads.zzedh r2 = r14.zze     // Catch:{ all -> 0x0047 }
            r1.zzat(r2)     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzedc r2 = com.google.android.gms.ads.internal.zzv.zzC()     // Catch:{ all -> 0x0047 }
            r2.zzk(r0)     // Catch:{ all -> 0x0047 }
            r14.zzf = r3     // Catch:{ all -> 0x0047 }
            oOOO0O0O.OoooOo0.eyd3OXAZgV r0 = new oOOO0O0O.OoooOo0.eyd3OXAZgV     // Catch:{ all -> 0x0047 }
            r0.<init>()     // Catch:{ all -> 0x0047 }
            java.lang.String r2 = "onSdkLoaded"
            r1.zzd(r2, r0)     // Catch:{ all -> 0x0047 }
            monitor-exit(r14)
            return
        L_0x00d0:
            monitor-exit(r14)
            return
        L_0x00d2:
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcqn.zza():void");
    }

    private final boolean zzb() {
        return ((Boolean) zzbd.zzc().zzb(zzbde.zzfC)).booleanValue() && this.zzg.zzd();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.OoooOo0.OooOOo, java.util.Map] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0032, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzt() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.zzb()     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            com.google.android.gms.internal.ads.zzedf r0 = r3.zzg     // Catch:{ all -> 0x000e }
            r0.zzb()     // Catch:{ all -> 0x000e }
            monitor-exit(r3)
            return
        L_0x000e:
            r0 = move-exception
            goto L_0x0033
        L_0x0010:
            boolean r0 = r3.zzf     // Catch:{ all -> 0x000e }
            if (r0 != 0) goto L_0x0017
            r3.zza()     // Catch:{ all -> 0x000e }
        L_0x0017:
            com.google.android.gms.internal.ads.zzfca r0 = r3.zzc     // Catch:{ all -> 0x000e }
            boolean r0 = r0.zzT     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzedh r0 = r3.zze     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzcfg r0 = r3.zzb     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0031
            oOOO0O0O.OoooOo0.eyd3OXAZgV r1 = new oOOO0O0O.OoooOo0.eyd3OXAZgV     // Catch:{ all -> 0x000e }
            r1.<init>()     // Catch:{ all -> 0x000e }
            java.lang.String r2 = "onSdkImpression"
            r0.zzd(r2, r1)     // Catch:{ all -> 0x000e }
            monitor-exit(r3)
            return
        L_0x0031:
            monitor-exit(r3)
            return
        L_0x0033:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcqn.zzt():void");
    }

    public final synchronized void zzu() {
        if (zzb()) {
            this.zzg.zzc();
        } else if (!this.zzf) {
            zza();
        }
    }
}
