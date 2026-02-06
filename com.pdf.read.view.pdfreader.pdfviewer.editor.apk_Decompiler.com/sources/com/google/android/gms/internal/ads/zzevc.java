package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzevc implements zzeuc {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzbzj zzg;

    public zzevc(zzbzj zzbzj, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i, boolean z, boolean z2) {
        this.zzg = zzbzj;
        this.zza = context;
        this.zzb = scheduledExecutorService;
        this.zzc = executor;
        this.zzd = i;
        this.zze = z;
        this.zzf = z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdt)).booleanValue() == false) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdu)).booleanValue() == false) goto L_0x006b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.google.android.gms.internal.ads.zzevd zzc(com.google.android.gms.internal.ads.zzevc r7, com.google.android.gms.ads.identifier.AdvertisingIdClient.Info r8) {
        /*
            com.google.android.gms.internal.ads.zzfsa r0 = new com.google.android.gms.internal.ads.zzfsa
            r0.<init>()
            boolean r1 = r7.zze
            if (r1 != 0) goto L_0x001c
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzdt
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x002f
            goto L_0x006b
        L_0x001c:
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzdu
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x002f
            goto L_0x006b
        L_0x002f:
            android.content.Context r0 = r7.zza     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            com.google.android.gms.internal.ads.zzfse r1 = com.google.android.gms.internal.ads.zzfse.zzj(r0)     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.util.Objects.requireNonNull(r8)     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.lang.String r2 = r8.getId()     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.util.Objects.requireNonNull(r2)     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.lang.String r3 = r0.getPackageName()     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzdz     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.lang.Object r0 = r4.zzb(r0)     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            long r4 = r0.longValue()     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            boolean r6 = r7.zzf     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            com.google.android.gms.internal.ads.zzfsa r0 = r1.zzi(r2, r3, r4, r6)     // Catch:{ IOException -> 0x005c, IllegalArgumentException -> 0x005a }
            goto L_0x006b
        L_0x005a:
            r7 = move-exception
            goto L_0x005d
        L_0x005c:
            r7 = move-exception
        L_0x005d:
            java.lang.String r0 = "AdIdInfoSignalSource.getPaidV1"
            com.google.android.gms.internal.ads.zzbzs r1 = com.google.android.gms.ads.internal.zzv.zzp()
            r1.zzw(r7, r0)
            com.google.android.gms.internal.ads.zzfsa r0 = new com.google.android.gms.internal.ads.zzfsa
            r0.<init>()
        L_0x006b:
            com.google.android.gms.internal.ads.zzevd r7 = new com.google.android.gms.internal.ads.zzevd
            r1 = 0
            r7.<init>(r8, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzevc.zzc(com.google.android.gms.internal.ads.zzevc, com.google.android.gms.ads.identifier.AdvertisingIdClient$Info):com.google.android.gms.internal.ads.zzevd");
    }

    public static /* synthetic */ zzevd zzd(zzevc zzevc, Throwable th) {
        zzbb.zzb();
        ContentResolver contentResolver = zzevc.zza.getContentResolver();
        return new zzevd((AdvertisingIdClient.Info) null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new zzfsa());
    }

    public final int zza() {
        return 40;
    }

    public final C5537OooOoOO zzb() {
        zzgde zzw = zzgde.zzw(this.zzg.zza(this.zza, this.zzd));
        zzeva zzeva = new zzeva(this);
        Executor executor = this.zzc;
        return (zzgde) zzgdn.zze((zzgde) zzgdn.zzo((zzgde) zzgdn.zzm(zzw, zzeva, executor), ((Long) zzbd.zzc().zzb(zzbde.zzbi)).longValue(), TimeUnit.MILLISECONDS, this.zzb), Throwable.class, new zzevb(this), executor);
    }
}
