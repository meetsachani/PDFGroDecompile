package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;

public final class zzl {
    private final zzam zza;
    private final Context zzb;

    public zzl(Application application, zzam zzam) {
        this.zza = zzam;
        this.zzb = application.getApplicationContext();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(java.util.Map r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            com.google.android.gms.internal.consent_sdk.zzam r2 = r0.zza
            boolean r3 = r2.zzd()
            if (r3 != 0) goto L_0x000d
            return
        L_0x000d:
            android.content.Context r3 = r0.zzb
            r2.zzb(r3)
            java.lang.String r3 = "IABTCF_gdprApplies"
            java.lang.Object r4 = r1.get(r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Set r6 = r17.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0027:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0107
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r7.equals(r3)
            if (r8 != 0) goto L_0x0027
            int r8 = r7.hashCode()
            r9 = -1
            r10 = 3
            r11 = 2
            r12 = 1
            switch(r8) {
                case -1926457382: goto L_0x0063;
                case -142866440: goto L_0x0059;
                case 1068702385: goto L_0x004f;
                case 1479307131: goto L_0x0045;
                default: goto L_0x0044;
            }
        L_0x0044:
            goto L_0x006d
        L_0x0045:
            java.lang.String r8 = "UMP_CoMoAdUserDataPurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x006d
            r8 = r12
            goto L_0x006e
        L_0x004f:
            java.lang.String r8 = "UMP_CoMoAdStoragePurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x006d
            r8 = 0
            goto L_0x006e
        L_0x0059:
            java.lang.String r8 = "UMP_CoMoAnalyticsStoragePurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x006d
            r8 = r10
            goto L_0x006e
        L_0x0063:
            java.lang.String r8 = "UMP_CoMoAdPersonalizationPurposeConsentStatus"
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x006d
            r8 = r11
            goto L_0x006e
        L_0x006d:
            r8 = r9
        L_0x006e:
            java.lang.String r13 = "AD_USER_DATA"
            java.lang.String r14 = "AD_PERSONALIZATION"
            if (r8 == 0) goto L_0x0088
            if (r8 == r12) goto L_0x0084
            if (r8 == r11) goto L_0x0080
            if (r8 == r10) goto L_0x007b
            goto L_0x0027
        L_0x007b:
            java.lang.String r8 = "google_analytics_default_allow_analytics_storage"
            java.lang.String r10 = "ANALYTICS_STORAGE"
            goto L_0x008c
        L_0x0080:
            java.lang.String r8 = "google_analytics_default_allow_ad_personalization_signals"
            r10 = r14
            goto L_0x008c
        L_0x0084:
            java.lang.String r8 = "google_analytics_default_allow_ad_user_data"
            r10 = r13
            goto L_0x008c
        L_0x0088:
            java.lang.String r8 = "google_analytics_default_allow_ad_storage"
            java.lang.String r10 = "AD_STORAGE"
        L_0x008c:
            java.lang.Object r7 = r1.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            if (r7 == r9) goto L_0x0027
            java.lang.String r9 = "GRANTED"
            if (r7 == r12) goto L_0x0102
            java.lang.String r15 = "DENIED"
            if (r7 == r11) goto L_0x00fd
            r11 = 4
            if (r7 == r11) goto L_0x0027
            r11 = 5
            java.lang.String r12 = "UserMessagingPlatform"
            if (r7 == r11) goto L_0x00af
            java.lang.String r8 = "Invalid CoMo consent status: "
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOo0(r7, r8, r12)
            goto L_0x0027
        L_0x00af:
            java.lang.Object r7 = r2.zza(r8)
            if (r7 != 0) goto L_0x00bc
            java.lang.String r7 = "No default metadata"
            android.util.Log.w(r12, r7)
            goto L_0x0027
        L_0x00bc:
            boolean r8 = r7 instanceof java.lang.Boolean
            if (r8 == 0) goto L_0x00cf
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r8 = 1
            if (r8 == r7) goto L_0x00ca
            r9 = r15
        L_0x00ca:
            r5.put(r10, r9)
            goto L_0x0027
        L_0x00cf:
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto L_0x00f6
            java.lang.String r8 = "eu_consent_policy"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00f6
            boolean r7 = r10.equals(r14)
            if (r7 != 0) goto L_0x00e7
            boolean r7 = r10.equals(r13)
            if (r7 == 0) goto L_0x00f6
        L_0x00e7:
            if (r4 == 0) goto L_0x00f6
            int r7 = r4.intValue()
            r8 = 1
            if (r7 != r8) goto L_0x00f1
            r9 = r15
        L_0x00f1:
            r5.put(r10, r9)
            goto L_0x0027
        L_0x00f6:
            java.lang.String r7 = "Failed to get the default eu_consent_policy value."
            android.util.Log.w(r12, r7)
            goto L_0x0027
        L_0x00fd:
            r5.put(r10, r15)
            goto L_0x0027
        L_0x0102:
            r5.put(r10, r9)
            goto L_0x0027
        L_0x0107:
            r2.zzc(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.zzl.zza(java.util.Map):void");
    }
}
