package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzesw implements zzeuc {
    private final Context zza;
    private final zzgdy zzb;
    private final zzfcw zzc;
    private final VersionInfoParcel zzd;

    public zzesw(Context context, zzgdy zzgdy, zzfcw zzfcw, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzgdy;
        this.zzc = zzfcw;
        this.zzd = versionInfoParcel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0043, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdo)).booleanValue() == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0057, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdq)).booleanValue() != false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0059, code lost:
        r1 = com.google.android.gms.internal.ads.zzfse.zzj(r0).zzh(((java.lang.Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdz)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00be, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdp)).booleanValue() == false) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d2, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdr)).booleanValue() != false) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00d4, code lost:
        r4 = com.google.android.gms.internal.ads.zzfsf.zzi(r0);
        r0 = com.google.android.gms.internal.ads.zzfsb.zza(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00f0, code lost:
        if (r9.zzd.clientJarVersion < ((java.lang.Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdv)).intValue()) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00f2, code lost:
        r2 = r4.zzh(((java.lang.Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzdA)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
        r3 = r0.zzd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0116, code lost:
        r6 = r0.zze();
        r4 = r2;
        r5 = r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.google.android.gms.internal.ads.zzesx zzc(com.google.android.gms.internal.ads.zzesw r9) {
        /*
            android.content.Context r0 = r9.zza     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfcw r1 = r9.zzc     // Catch:{ IOException -> 0x002e }
            boolean r7 = r1.zza()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfsa r1 = new com.google.android.gms.internal.ads.zzfsa     // Catch:{ IOException -> 0x002e }
            r1.<init>()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfsa r2 = new com.google.android.gms.internal.ads.zzfsa     // Catch:{ IOException -> 0x002e }
            r2.<init>()     // Catch:{ IOException -> 0x002e }
            r3 = 1
            if (r7 == 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzds     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 != 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzesx r0 = new com.google.android.gms.internal.ads.zzesx     // Catch:{ IOException -> 0x002e }
            r0.<init>(r3)     // Catch:{ IOException -> 0x002e }
            goto L_0x013d
        L_0x002e:
            r0 = move-exception
            goto L_0x0129
        L_0x0031:
            if (r7 != 0) goto L_0x0045
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdo     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 != 0) goto L_0x0059
        L_0x0045:
            if (r7 == 0) goto L_0x007d
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdq     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 == 0) goto L_0x007d
        L_0x0059:
            com.google.android.gms.internal.ads.zzfse r1 = com.google.android.gms.internal.ads.zzfse.zzj(r0)     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdz     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ IOException -> 0x002e }
            long r4 = r4.longValue()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbzs r6 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.ads.internal.util.zzg r6 = r6.zzi()     // Catch:{ IOException -> 0x002e }
            boolean r6 = r6.zzN()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfsa r1 = r1.zzh(r4, r6)     // Catch:{ IOException -> 0x002e }
        L_0x007d:
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdw     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 == 0) goto L_0x00ac
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r4 = r9.zzd     // Catch:{ IOException -> 0x002e }
            int r4 = r4.clientJarVersion     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zzdv     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r6 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r5 = r6.zzb(r5)     // Catch:{ IOException -> 0x002e }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ IOException -> 0x002e }
            int r5 = r5.intValue()     // Catch:{ IOException -> 0x002e }
            if (r4 >= r5) goto L_0x00ac
            com.google.android.gms.internal.ads.zzfsf r4 = com.google.android.gms.internal.ads.zzfsf.zzi(r0)     // Catch:{ IOException -> 0x002e }
            r4.zzj()     // Catch:{ IOException -> 0x002e }
        L_0x00ac:
            if (r7 != 0) goto L_0x00c0
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdp     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 != 0) goto L_0x00d4
        L_0x00c0:
            if (r7 == 0) goto L_0x011e
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzdr     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x002e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IOException -> 0x002e }
            boolean r4 = r4.booleanValue()     // Catch:{ IOException -> 0x002e }
            if (r4 == 0) goto L_0x011e
        L_0x00d4:
            com.google.android.gms.internal.ads.zzfsf r4 = com.google.android.gms.internal.ads.zzfsf.zzi(r0)     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfsb r0 = com.google.android.gms.internal.ads.zzfsb.zza(r0)     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r5 = r9.zzd     // Catch:{ IOException -> 0x002e }
            int r5 = r5.clientJarVersion     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbcv r6 = com.google.android.gms.internal.ads.zzbde.zzdv     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r8 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r6 = r8.zzb(r6)     // Catch:{ IOException -> 0x002e }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ IOException -> 0x002e }
            int r6 = r6.intValue()     // Catch:{ IOException -> 0x002e }
            if (r5 < r6) goto L_0x0116
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzdA     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbdc r3 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x002e }
            java.lang.Object r2 = r3.zzb(r2)     // Catch:{ IOException -> 0x002e }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ IOException -> 0x002e }
            long r2 = r2.longValue()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzbzs r5 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.ads.internal.util.zzg r5 = r5.zzi()     // Catch:{ IOException -> 0x002e }
            boolean r5 = r5.zzN()     // Catch:{ IOException -> 0x002e }
            com.google.android.gms.internal.ads.zzfsa r2 = r4.zzh(r2, r5)     // Catch:{ IOException -> 0x002e }
            boolean r3 = r0.zzd()     // Catch:{ IOException -> 0x002e }
        L_0x0116:
            boolean r0 = r0.zze()     // Catch:{ IOException -> 0x002e }
            r6 = r0
            r4 = r2
            r5 = r3
            goto L_0x0121
        L_0x011e:
            r4 = r2
            r5 = r3
            r6 = r5
        L_0x0121:
            com.google.android.gms.internal.ads.zzesx r0 = new com.google.android.gms.internal.ads.zzesx     // Catch:{ IOException -> 0x002e }
            r2 = r0
            r3 = r1
            r2.<init>(r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x002e }
            goto L_0x013d
        L_0x0129:
            java.lang.String r1 = "PerAppIdSignal"
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()
            r2.zzw(r0, r1)
            com.google.android.gms.internal.ads.zzfcw r9 = r9.zzc
            com.google.android.gms.internal.ads.zzesx r0 = new com.google.android.gms.internal.ads.zzesx
            boolean r9 = r9.zza()
            r0.<init>(r9)
        L_0x013d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzesw.zzc(com.google.android.gms.internal.ads.zzesw):com.google.android.gms.internal.ads.zzesx");
    }

    public final int zza() {
        return 53;
    }

    public final C5537OooOoOO zzb() {
        return this.zzb.zzb(new zzesv(this));
    }
}
