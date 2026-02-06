package com.google.android.gms.internal.consent_sdk;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public final class zzcl {
    @Nullable
    public String zza;
    @Nullable
    public String zzb;
    @Nullable
    public String zzc;
    public List zzd = Collections.emptyList();
    public List zze = Collections.emptyList();
    public int zzf = 1;
    public int zzg = 1;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0161  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.consent_sdk.zzcl zza(android.util.JsonReader r12) throws java.io.IOException {
        /*
            com.google.android.gms.internal.consent_sdk.zzcl r0 = new com.google.android.gms.internal.consent_sdk.zzcl
            r0.<init>()
            r12.beginObject()
        L_0x0008:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0229
            java.lang.String r1 = r12.nextName()
            int r2 = r1.hashCode()
            r3 = 6
            r4 = 5
            r5 = 4
            r6 = -1
            r7 = 0
            r8 = 3
            r9 = 2
            r10 = 1
            switch(r2) {
                case -2001388947: goto L_0x005e;
                case -1938755376: goto L_0x0054;
                case -1851537225: goto L_0x004a;
                case -1324537865: goto L_0x0040;
                case -1161803523: goto L_0x0036;
                case -986806987: goto L_0x002c;
                case -790907624: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0068
        L_0x0022:
            java.lang.String r2 = "consent_form_payload"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r10
            goto L_0x0069
        L_0x002c:
            java.lang.String r2 = "request_info_keys"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r5
            goto L_0x0069
        L_0x0036:
            java.lang.String r2 = "actions"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r4
            goto L_0x0069
        L_0x0040:
            java.lang.String r2 = "privacy_options_required"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r3
            goto L_0x0069
        L_0x004a:
            java.lang.String r2 = "consent_form_base_url"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r9
            goto L_0x0069
        L_0x0054:
            java.lang.String r2 = "error_message"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r8
            goto L_0x0069
        L_0x005e:
            java.lang.String r2 = "consent_signal"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0068
            r1 = r7
            goto L_0x0069
        L_0x0068:
            r1 = r6
        L_0x0069:
            switch(r1) {
                case 0: goto L_0x01ac;
                case 1: goto L_0x01a4;
                case 2: goto L_0x019c;
                case 3: goto L_0x0194;
                case 4: goto L_0x0175;
                case 5: goto L_0x00bf;
                case 6: goto L_0x0070;
                default: goto L_0x006c;
            }
        L_0x006c:
            r12.skipValue()
            goto L_0x0008
        L_0x0070:
            java.lang.String r1 = r12.nextString()
            int r2 = r1.hashCode()
            r3 = -1888946261(0xffffffff8f68f7ab, float:-1.1486182E-29)
            if (r2 == r3) goto L_0x009c
            r3 = 389487519(0x17371b9f, float:5.916535E-25)
            if (r2 == r3) goto L_0x0092
            r3 = 433141802(0x19d1382a, float:2.1632778E-23)
            if (r2 == r3) goto L_0x0088
            goto L_0x00a5
        L_0x0088:
            java.lang.String r2 = "UNKNOWN"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x00a5
            r6 = r7
            goto L_0x00a5
        L_0x0092:
            java.lang.String r2 = "REQUIRED"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x00a5
            r6 = r10
            goto L_0x00a5
        L_0x009c:
            java.lang.String r2 = "NOT_REQUIRED"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x00a5
            r6 = r9
        L_0x00a5:
            if (r6 == 0) goto L_0x00ba
            if (r6 == r10) goto L_0x00b8
            if (r6 != r9) goto L_0x00ac
            goto L_0x00bb
        L_0x00ac:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: "
            java.lang.String r0 = r0.concat(r1)
            r12.<init>(r0)
            throw r12
        L_0x00b8:
            r8 = r9
            goto L_0x00bb
        L_0x00ba:
            r8 = r10
        L_0x00bb:
            r0.zzg = r8
            goto L_0x0008
        L_0x00bf:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.zze = r1
            r12.beginArray()
        L_0x00c9:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0170
            com.google.android.gms.internal.consent_sdk.zzck r1 = new com.google.android.gms.internal.consent_sdk.zzck
            r1.<init>()
            r12.beginObject()
        L_0x00d7:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0166
            java.lang.String r2 = r12.nextName()
            int r3 = r2.hashCode()
            r4 = -2105551094(0xffffffff827fd70a, float:-1.8796154E-37)
            if (r3 == r4) goto L_0x00fa
            r4 = 1583758243(0x5e663ba3, float:4.14750822E18)
            if (r3 == r4) goto L_0x00f0
            goto L_0x0104
        L_0x00f0:
            java.lang.String r3 = "action_type"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0104
            r2 = r7
            goto L_0x0105
        L_0x00fa:
            java.lang.String r3 = "args_json"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0104
            r2 = r10
            goto L_0x0105
        L_0x0104:
            r2 = r6
        L_0x0105:
            if (r2 == 0) goto L_0x0114
            if (r2 == r10) goto L_0x010d
            r12.skipValue()
            goto L_0x00d7
        L_0x010d:
            java.lang.String r2 = r12.nextString()
            r1.zza = r2
            goto L_0x00d7
        L_0x0114:
            java.lang.String r2 = r12.nextString()
            int r3 = r2.hashCode()
            r4 = 64208429(0x3d3be2d, float:1.2445128E-36)
            if (r3 == r4) goto L_0x0140
            r4 = 82862015(0x4f05fbf, float:5.6511658E-36)
            if (r3 == r4) goto L_0x0136
            r4 = 1856333582(0x6ea5670e, float:2.5594806E28)
            if (r3 == r4) goto L_0x012c
            goto L_0x014a
        L_0x012c:
            java.lang.String r3 = "UNKNOWN_ACTION_TYPE"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x014a
            r3 = r7
            goto L_0x014b
        L_0x0136:
            java.lang.String r3 = "WRITE"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x014a
            r3 = r10
            goto L_0x014b
        L_0x0140:
            java.lang.String r3 = "CLEAR"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x014a
            r3 = r9
            goto L_0x014b
        L_0x014a:
            r3 = r6
        L_0x014b:
            if (r3 == 0) goto L_0x0161
            if (r3 == r10) goto L_0x015f
            if (r3 != r9) goto L_0x0153
            r2 = r8
            goto L_0x0162
        L_0x0153:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: "
            java.lang.String r0 = r0.concat(r2)
            r12.<init>(r0)
            throw r12
        L_0x015f:
            r2 = r9
            goto L_0x0162
        L_0x0161:
            r2 = r10
        L_0x0162:
            r1.zzb = r2
            goto L_0x00d7
        L_0x0166:
            r12.endObject()
            java.util.List r2 = r0.zze
            r2.add(r1)
            goto L_0x00c9
        L_0x0170:
            r12.endArray()
            goto L_0x0008
        L_0x0175:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.zzd = r1
            r12.beginArray()
        L_0x017f:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x018f
            java.lang.String r1 = r12.nextString()
            java.util.List r2 = r0.zzd
            r2.add(r1)
            goto L_0x017f
        L_0x018f:
            r12.endArray()
            goto L_0x0008
        L_0x0194:
            java.lang.String r1 = r12.nextString()
            r0.zzc = r1
            goto L_0x0008
        L_0x019c:
            java.lang.String r1 = r12.nextString()
            r0.zzb = r1
            goto L_0x0008
        L_0x01a4:
            java.lang.String r1 = r12.nextString()
            r0.zza = r1
            goto L_0x0008
        L_0x01ac:
            java.lang.String r1 = r12.nextString()
            int r2 = r1.hashCode()
            r11 = 7
            switch(r2) {
                case -2058725357: goto L_0x01ff;
                case -1969035850: goto L_0x01f5;
                case -1263695752: goto L_0x01eb;
                case -954325659: goto L_0x01e1;
                case -918677260: goto L_0x01d7;
                case 429411856: goto L_0x01cd;
                case 467888915: goto L_0x01c3;
                case 1725474845: goto L_0x01b9;
                default: goto L_0x01b8;
            }
        L_0x01b8:
            goto L_0x0208
        L_0x01b9:
            java.lang.String r2 = "CONSENT_SIGNAL_NOT_REQUIRED"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r4
            goto L_0x0208
        L_0x01c3:
            java.lang.String r2 = "CONSENT_SIGNAL_PERSONALIZED_ADS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r10
            goto L_0x0208
        L_0x01cd:
            java.lang.String r2 = "CONSENT_SIGNAL_SUFFICIENT"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r8
            goto L_0x0208
        L_0x01d7:
            java.lang.String r2 = "CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r11
            goto L_0x0208
        L_0x01e1:
            java.lang.String r2 = "CONSENT_SIGNAL_NON_PERSONALIZED_ADS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r9
            goto L_0x0208
        L_0x01eb:
            java.lang.String r2 = "CONSENT_SIGNAL_UNKNOWN"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r7
            goto L_0x0208
        L_0x01f5:
            java.lang.String r2 = "CONSENT_SIGNAL_ERROR"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r3
            goto L_0x0208
        L_0x01ff:
            java.lang.String r2 = "CONSENT_SIGNAL_COLLECT_CONSENT"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0208
            r6 = r5
        L_0x0208:
            switch(r6) {
                case 0: goto L_0x0224;
                case 1: goto L_0x0222;
                case 2: goto L_0x0220;
                case 3: goto L_0x021e;
                case 4: goto L_0x021c;
                case 5: goto L_0x0225;
                case 6: goto L_0x021a;
                case 7: goto L_0x0217;
                default: goto L_0x020b;
            }
        L_0x020b:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: "
            java.lang.String r0 = r0.concat(r1)
            r12.<init>(r0)
            throw r12
        L_0x0217:
            r3 = 8
            goto L_0x0225
        L_0x021a:
            r3 = r11
            goto L_0x0225
        L_0x021c:
            r3 = r4
            goto L_0x0225
        L_0x021e:
            r3 = r5
            goto L_0x0225
        L_0x0220:
            r3 = r8
            goto L_0x0225
        L_0x0222:
            r3 = r9
            goto L_0x0225
        L_0x0224:
            r3 = r10
        L_0x0225:
            r0.zzf = r3
            goto L_0x0008
        L_0x0229:
            r12.endObject()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.zzcl.zza(android.util.JsonReader):com.google.android.gms.internal.consent_sdk.zzcl");
    }
}
