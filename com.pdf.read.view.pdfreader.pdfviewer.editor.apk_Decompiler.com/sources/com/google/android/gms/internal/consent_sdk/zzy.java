package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;

final class zzy {
    private final zzz zza;
    private final zzcl zzb;
    private int zzc = 0;
    private ConsentInformation.PrivacyOptionsRequirementStatus zzd = ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;

    public zzy(zzz zzz, zzcl zzcl) {
        this.zza = zzz;
        this.zzb = zzcl;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x008e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.consent_sdk.zzab zza() throws com.google.android.gms.internal.consent_sdk.zzg {
        /*
            r12 = this;
            r0 = 0
            com.google.android.gms.internal.consent_sdk.zzcl r1 = r12.zzb
            int r2 = r1.zzf
            r3 = 8
            r4 = 1
            if (r2 != r3) goto L_0x000c
            r3 = r4
            goto L_0x000d
        L_0x000c:
            r3 = r0
        L_0x000d:
            com.google.android.gms.internal.consent_sdk.zzz r5 = r12.zza
            com.google.android.gms.internal.consent_sdk.zzaq r6 = r5.zzc
            r6.zzh(r3)
            int r3 = r2 + -1
            r6 = 0
            if (r2 == 0) goto L_0x00cd
            r2 = 3
            java.lang.String r7 = "Invalid response from server."
            r8 = 2
            switch(r3) {
                case 1: goto L_0x0052;
                case 2: goto L_0x0052;
                case 3: goto L_0x0052;
                case 4: goto L_0x004f;
                case 5: goto L_0x004c;
                case 6: goto L_0x003a;
                case 7: goto L_0x0028;
                default: goto L_0x0022;
            }
        L_0x0022:
            com.google.android.gms.internal.consent_sdk.zzg r0 = new com.google.android.gms.internal.consent_sdk.zzg
            r0.<init>(r4, r7)
            throw r0
        L_0x0028:
            com.google.android.gms.internal.consent_sdk.zzg r0 = new com.google.android.gms.internal.consent_sdk.zzg
            java.lang.String r1 = r1.zzc
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "Publisher misconfiguration: "
            java.lang.String r1 = r3.concat(r1)
            r0.<init>(r2, r1)
            throw r0
        L_0x003a:
            com.google.android.gms.internal.consent_sdk.zzg r0 = new com.google.android.gms.internal.consent_sdk.zzg
            java.lang.String r1 = r1.zzc
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "Invalid response from server: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r4, r1)
            throw r0
        L_0x004c:
            r12.zzc = r4
            goto L_0x0054
        L_0x004f:
            r12.zzc = r8
            goto L_0x0054
        L_0x0052:
            r12.zzc = r2
        L_0x0054:
            int r2 = r1.zzg
            int r3 = r2 + -1
            if (r2 == 0) goto L_0x00cc
            if (r3 == r4) goto L_0x0069
            if (r3 != r8) goto L_0x0063
            com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus r2 = com.google.android.ump.ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED
            r12.zzd = r2
            goto L_0x006d
        L_0x0063:
            com.google.android.gms.internal.consent_sdk.zzg r0 = new com.google.android.gms.internal.consent_sdk.zzg
            r0.<init>(r4, r7)
            throw r0
        L_0x0069:
            com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus r2 = com.google.android.ump.ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
            r12.zzd = r2
        L_0x006d:
            java.lang.String r2 = r1.zza
            if (r2 != 0) goto L_0x0073
            r3 = r6
            goto L_0x007a
        L_0x0073:
            com.google.android.gms.internal.consent_sdk.zzbq r3 = new com.google.android.gms.internal.consent_sdk.zzbq
            java.lang.String r7 = r1.zzb
            r3.<init>(r7, r2)
        L_0x007a:
            com.google.android.gms.internal.consent_sdk.zzaq r2 = r5.zzc
            java.util.HashSet r7 = new java.util.HashSet
            java.util.List r9 = r1.zzd
            r7.<init>(r9)
            r2.zzj(r7)
            java.util.List r1 = r1.zze
            java.util.Iterator r1 = r1.iterator()
        L_0x008e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00c2
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.consent_sdk.zzck r2 = (com.google.android.gms.internal.consent_sdk.zzck) r2
            int r7 = r2.zzb
            int r9 = r7 + -1
            if (r7 == 0) goto L_0x00c1
            if (r9 == 0) goto L_0x00a6
            if (r9 == r4) goto L_0x00ab
            if (r9 == r8) goto L_0x00a8
        L_0x00a6:
            r7 = r6
            goto L_0x00ad
        L_0x00a8:
            java.lang.String r7 = "clear"
            goto L_0x00ad
        L_0x00ab:
            java.lang.String r7 = "write"
        L_0x00ad:
            if (r7 == 0) goto L_0x008e
            com.google.android.gms.internal.consent_sdk.zze r9 = r5.zza
            java.lang.String r2 = r2.zza
            com.google.android.gms.internal.consent_sdk.zzao r10 = r5.zzb
            com.google.android.gms.internal.consent_sdk.zzd[] r11 = new com.google.android.gms.internal.consent_sdk.zzd[r4]
            r11[r0] = r10
            r9.zzb(r7, r2, r11)
            goto L_0x008e
        L_0x00c1:
            throw r6
        L_0x00c2:
            com.google.android.gms.internal.consent_sdk.zzab r0 = new com.google.android.gms.internal.consent_sdk.zzab
            int r1 = r12.zzc
            com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus r2 = r12.zzd
            r0.<init>(r1, r2, r3, r6)
            return r0
        L_0x00cc:
            throw r6
        L_0x00cd:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.zzy.zza():com.google.android.gms.internal.consent_sdk.zzab");
    }
}
