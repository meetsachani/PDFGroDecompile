package com.google.android.gms.internal.ads;

import android.graphics.Color;
import androidx.annotation.Nullable;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzalm {
    public final String zza;
    public final int zzb;
    @Nullable
    public final Integer zzc;
    @Nullable
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzalm(String str, int i, @Nullable Integer num, @Nullable Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = num;
        this.zzd = num2;
        this.zze = f;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = z3;
        this.zzi = z4;
        this.zzj = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0110, code lost:
        if (r4 != 3) goto L_0x0112;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b9 A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bb A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00cc A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cf A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e1 A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e4 A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f6 A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f9 A[Catch:{ RuntimeException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ff A[Catch:{ RuntimeException -> 0x005b }] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzalm zzb(java.lang.String r20, com.google.android.gms.internal.ads.zzalk r21) {
        /*
            r1 = r20
            r2 = r21
            java.lang.String r3 = "Failed to parse font size: '"
            java.lang.String r0 = "Style:"
            boolean r0 = r1.startsWith(r0)
            com.google.android.gms.internal.ads.zzdd.zzd(r0)
            r0 = 6
            java.lang.String r0 = r1.substring(r0)
            java.lang.String r4 = ","
            java.lang.String[] r4 = android.text.TextUtils.split(r0, r4)
            int r0 = r4.length
            int r5 = r2.zzk
            java.lang.String r6 = "'"
            r7 = 0
            java.lang.String r8 = "SsaStyle"
            if (r0 == r5) goto L_0x0040
            java.lang.String r2 = com.google.android.gms.internal.ads.zzex.zza
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r2 = "Skipping malformed 'Style:' line (expected "
            java.lang.String r3 = " values, found "
            java.lang.String r4 = "): '"
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r5, r0, r2, r3, r4)
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r8, r0)
            return r7
        L_0x0040:
            com.google.android.gms.internal.ads.zzalm r5 = new com.google.android.gms.internal.ads.zzalm     // Catch:{ RuntimeException -> 0x005b }
            int r0 = r2.zza     // Catch:{ RuntimeException -> 0x005b }
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r10 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            int r0 = r2.zzb     // Catch:{ RuntimeException -> 0x005b }
            r9 = -1
            if (r0 == r9) goto L_0x005e
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            int r0 = zzd(r0)     // Catch:{ RuntimeException -> 0x005b }
            r11 = r0
            goto L_0x005f
        L_0x005b:
            r0 = move-exception
            goto L_0x012e
        L_0x005e:
            r11 = r9
        L_0x005f:
            int r0 = r2.zzc     // Catch:{ RuntimeException -> 0x005b }
            if (r0 == r9) goto L_0x006f
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            java.lang.Integer r0 = zzc(r0)     // Catch:{ RuntimeException -> 0x005b }
            r12 = r0
            goto L_0x0070
        L_0x006f:
            r12 = r7
        L_0x0070:
            int r0 = r2.zzd     // Catch:{ RuntimeException -> 0x005b }
            if (r0 == r9) goto L_0x0080
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            java.lang.Integer r0 = zzc(r0)     // Catch:{ RuntimeException -> 0x005b }
            r13 = r0
            goto L_0x0081
        L_0x0080:
            r13 = r7
        L_0x0081:
            int r0 = r2.zze     // Catch:{ RuntimeException -> 0x005b }
            if (r0 == r9) goto L_0x00a5
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r15 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            float r0 = java.lang.Float.parseFloat(r15)     // Catch:{ NumberFormatException -> 0x0091 }
            r14 = r0
            goto L_0x00a8
        L_0x0091:
            r0 = move-exception
            r14 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x005b }
            r0.<init>(r3)     // Catch:{ RuntimeException -> 0x005b }
            r0.append(r15)     // Catch:{ RuntimeException -> 0x005b }
            r0.append(r6)     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r0 = r0.toString()     // Catch:{ RuntimeException -> 0x005b }
            com.google.android.gms.internal.ads.zzea.zzg(r8, r0, r14)     // Catch:{ RuntimeException -> 0x005b }
        L_0x00a5:
            r14 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x00a8:
            int r0 = r2.zzf     // Catch:{ RuntimeException -> 0x005b }
            r3 = 1
            if (r0 == r9) goto L_0x00bb
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x005b }
            boolean r0 = zze(r0)     // Catch:{ RuntimeException -> 0x005b }
            if (r0 == 0) goto L_0x00bb
            r0 = r3
            goto L_0x00bc
        L_0x00bb:
            r0 = 0
        L_0x00bc:
            int r15 = r2.zzg     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == r9) goto L_0x00cf
            r15 = r4[r15]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r15 = r15.trim()     // Catch:{ RuntimeException -> 0x005b }
            boolean r15 = zze(r15)     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == 0) goto L_0x00cf
            r17 = r3
            goto L_0x00d1
        L_0x00cf:
            r17 = 0
        L_0x00d1:
            int r15 = r2.zzh     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == r9) goto L_0x00e4
            r15 = r4[r15]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r15 = r15.trim()     // Catch:{ RuntimeException -> 0x005b }
            boolean r15 = zze(r15)     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == 0) goto L_0x00e4
            r18 = r3
            goto L_0x00e6
        L_0x00e4:
            r18 = 0
        L_0x00e6:
            int r15 = r2.zzi     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == r9) goto L_0x00f9
            r15 = r4[r15]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r15 = r15.trim()     // Catch:{ RuntimeException -> 0x005b }
            boolean r15 = zze(r15)     // Catch:{ RuntimeException -> 0x005b }
            if (r15 == 0) goto L_0x00f9
            r19 = r3
            goto L_0x00fb
        L_0x00f9:
            r19 = 0
        L_0x00fb:
            int r2 = r2.zzj     // Catch:{ RuntimeException -> 0x005b }
            if (r2 == r9) goto L_0x011f
            r2 = r4[r2]     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r2 = r2.trim()     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r4 = r2.trim()     // Catch:{ NumberFormatException -> 0x0112 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x0112 }
            if (r4 == r3) goto L_0x0120
            r3 = 3
            if (r4 == r3) goto L_0x0120
        L_0x0112:
            java.lang.String r3 = "Ignoring unknown BorderStyle: "
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ RuntimeException -> 0x005b }
            java.lang.String r2 = r3.concat(r2)     // Catch:{ RuntimeException -> 0x005b }
            com.google.android.gms.internal.ads.zzea.zzf(r8, r2)     // Catch:{ RuntimeException -> 0x005b }
        L_0x011f:
            r4 = r9
        L_0x0120:
            r9 = r5
            r15 = r0
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ RuntimeException -> 0x005b }
            return r5
        L_0x012e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Skipping malformed 'Style:' line: '"
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r6)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.zzea.zzg(r8, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalm.zzb(java.lang.String, com.google.android.gms.internal.ads.zzalk):com.google.android.gms.internal.ads.zzalm");
    }

    @Nullable
    public static Integer zzc(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzdd.zzd(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(zzgbt.zzb(((parseLong >> 24) & 255) ^ 255), zzgbt.zzb(parseLong & 255), zzgbt.zzb((parseLong >> 8) & 255), zzgbt.zzb((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            zzea.zzg("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static int zzd(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        C3038OoooO.OooOOoo(str, "Ignoring unknown alignment: ", "SsaStyle");
        return -1;
    }

    private static boolean zze(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            zzea.zzg("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }
}
