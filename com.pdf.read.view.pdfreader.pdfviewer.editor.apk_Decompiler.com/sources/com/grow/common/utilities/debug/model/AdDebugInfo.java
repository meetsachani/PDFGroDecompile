package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oOOooo.C6335HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdDebugInfo {
    @NotNull
    public static final C6335HISPj7KHQ7 Companion = new Object();
    @NotNull
    public static final String STATUS_CLICKED = "Clicked";
    @NotNull
    public static final String STATUS_FAILED = "Failed";
    @NotNull
    public static final String STATUS_LOADED = "Loaded";
    @NotNull
    public static final String STATUS_SHOWN = "Shown";
    @NotNull
    public static final String TYPE_APP_OPEN = "App Open";
    @NotNull
    public static final String TYPE_INTERSTITIAL = "Interstitial";
    @NotNull
    public static final String TYPE_NATIVE = "Native";
    @NotNull
    public static final String TYPE_REWARDED = "Rewarded";
    @NotNull
    private final String activityName;
    @Nullable
    private final String adNetwork;
    private final int adPosition;
    @Nullable
    private final String adSize;
    @NotNull
    private final String adType;
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String adUnitName;
    @Nullable
    private final String errorCode;
    @Nullable
    private final String errorMessage;
    @Nullable
    private final String impressionId;
    @Nullable
    private final InternetConnectivity internetConnectivity;
    private final boolean isPreloaded;
    private final long loadingTime;
    @Nullable
    private final String opportunityMissReason;
    private final int retryAttempt;
    @NotNull
    private final String sessionId;
    @NotNull
    private final String status;
    private final long timestamp;
    @Nullable
    private final String userSegment;

    public AdDebugInfo() {
        this((String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, false, 0, (String) null, (String) null, (InternetConnectivity) null, (String) null, 524287, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ AdDebugInfo copy$default(AdDebugInfo adDebugInfo, String str, String str2, String str3, String str4, long j, long j2, String str5, int i, String str6, String str7, String str8, String str9, String str10, boolean z, int i2, String str11, String str12, InternetConnectivity internetConnectivity2, String str13, int i3, Object obj) {
        AdDebugInfo adDebugInfo2 = adDebugInfo;
        int i4 = i3;
        return adDebugInfo.copy((i4 & 1) != 0 ? adDebugInfo2.adType : str, (i4 & 2) != 0 ? adDebugInfo2.adUnitId : str2, (i4 & 4) != 0 ? adDebugInfo2.adUnitName : str3, (i4 & 8) != 0 ? adDebugInfo2.status : str4, (i4 & 16) != 0 ? adDebugInfo2.loadingTime : j, (i4 & 32) != 0 ? adDebugInfo2.timestamp : j2, (i4 & 64) != 0 ? adDebugInfo2.activityName : str5, (i4 & 128) != 0 ? adDebugInfo2.adPosition : i, (i4 & 256) != 0 ? adDebugInfo2.errorMessage : str6, (i4 & 512) != 0 ? adDebugInfo2.errorCode : str7, (i4 & 1024) != 0 ? adDebugInfo2.adNetwork : str8, (i4 & 2048) != 0 ? adDebugInfo2.impressionId : str9, (i4 & 4096) != 0 ? adDebugInfo2.adSize : str10, (i4 & 8192) != 0 ? adDebugInfo2.isPreloaded : z, (i4 & 16384) != 0 ? adDebugInfo2.retryAttempt : i2, (i4 & 32768) != 0 ? adDebugInfo2.sessionId : str11, (i4 & 65536) != 0 ? adDebugInfo2.userSegment : str12, (i4 & 131072) != 0 ? adDebugInfo2.internetConnectivity : internetConnectivity2, (i4 & 262144) != 0 ? adDebugInfo2.opportunityMissReason : str13);
    }

    @NotNull
    public final String component1() {
        return this.adType;
    }

    @Nullable
    public final String component10() {
        return this.errorCode;
    }

    @Nullable
    public final String component11() {
        return this.adNetwork;
    }

    @Nullable
    public final String component12() {
        return this.impressionId;
    }

    @Nullable
    public final String component13() {
        return this.adSize;
    }

    public final boolean component14() {
        return this.isPreloaded;
    }

    public final int component15() {
        return this.retryAttempt;
    }

    @NotNull
    public final String component16() {
        return this.sessionId;
    }

    @Nullable
    public final String component17() {
        return this.userSegment;
    }

    @Nullable
    public final InternetConnectivity component18() {
        return this.internetConnectivity;
    }

    @Nullable
    public final String component19() {
        return this.opportunityMissReason;
    }

    @NotNull
    public final String component2() {
        return this.adUnitId;
    }

    @NotNull
    public final String component3() {
        return this.adUnitName;
    }

    @NotNull
    public final String component4() {
        return this.status;
    }

    public final long component5() {
        return this.loadingTime;
    }

    public final long component6() {
        return this.timestamp;
    }

    @NotNull
    public final String component7() {
        return this.activityName;
    }

    public final int component8() {
        return this.adPosition;
    }

    @Nullable
    public final String component9() {
        return this.errorMessage;
    }

    @NotNull
    public final AdDebugInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, int i, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, boolean z, int i2, @NotNull String str11, @Nullable String str12, @Nullable InternetConnectivity internetConnectivity2, @Nullable String str13) {
        String str14 = str;
        C8255OooO0o0.OooOOO0(str14, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str4, "status");
        C8255OooO0o0.OooOOO0(str5, "activityName");
        C8255OooO0o0.OooOOO0(str11, "sessionId");
        return new AdDebugInfo(str14, str2, str3, str4, j, j2, str5, i, str6, str7, str8, str9, str10, z, i2, str11, str12, internetConnectivity2, str13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdDebugInfo)) {
            return false;
        }
        AdDebugInfo adDebugInfo = (AdDebugInfo) obj;
        return C8255OooO0o0.OooO0o(this.adType, adDebugInfo.adType) && C8255OooO0o0.OooO0o(this.adUnitId, adDebugInfo.adUnitId) && C8255OooO0o0.OooO0o(this.adUnitName, adDebugInfo.adUnitName) && C8255OooO0o0.OooO0o(this.status, adDebugInfo.status) && this.loadingTime == adDebugInfo.loadingTime && this.timestamp == adDebugInfo.timestamp && C8255OooO0o0.OooO0o(this.activityName, adDebugInfo.activityName) && this.adPosition == adDebugInfo.adPosition && C8255OooO0o0.OooO0o(this.errorMessage, adDebugInfo.errorMessage) && C8255OooO0o0.OooO0o(this.errorCode, adDebugInfo.errorCode) && C8255OooO0o0.OooO0o(this.adNetwork, adDebugInfo.adNetwork) && C8255OooO0o0.OooO0o(this.impressionId, adDebugInfo.impressionId) && C8255OooO0o0.OooO0o(this.adSize, adDebugInfo.adSize) && this.isPreloaded == adDebugInfo.isPreloaded && this.retryAttempt == adDebugInfo.retryAttempt && C8255OooO0o0.OooO0o(this.sessionId, adDebugInfo.sessionId) && C8255OooO0o0.OooO0o(this.userSegment, adDebugInfo.userSegment) && C8255OooO0o0.OooO0o(this.internetConnectivity, adDebugInfo.internetConnectivity) && C8255OooO0o0.OooO0o(this.opportunityMissReason, adDebugInfo.opportunityMissReason);
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    @Nullable
    public final String getAdNetwork() {
        return this.adNetwork;
    }

    public final int getAdPosition() {
        return this.adPosition;
    }

    @Nullable
    public final String getAdSize() {
        return this.adSize;
    }

    @NotNull
    public final String getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getAdUnitName() {
        return this.adUnitName;
    }

    @Nullable
    public final String getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getImpressionId() {
        return this.impressionId;
    }

    @Nullable
    public final InternetConnectivity getInternetConnectivity() {
        return this.internetConnectivity;
    }

    public final long getLoadingTime() {
        return this.loadingTime;
    }

    @Nullable
    public final String getOpportunityMissReason() {
        return this.opportunityMissReason;
    }

    public final int getRetryAttempt() {
        return this.retryAttempt;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final String getUserSegment() {
        return this.userSegment;
    }

    public int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.adPosition, OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.adType.hashCode() * 31, 31, this.adUnitId), 31, this.adUnitName), 31, this.status), 31, this.loadingTime), 31, this.timestamp), 31, this.activityName), 31);
        String str = this.errorMessage;
        int i = 0;
        int hashCode = (Wja3o2vx62 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorCode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adNetwork;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.impressionId;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.adSize;
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.retryAttempt, C0810OooO0o.R7N8DF4OVS((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isPreloaded), 31), 31, this.sessionId);
        String str6 = this.userSegment;
        int hashCode5 = (HISPj7KHQ7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        InternetConnectivity internetConnectivity2 = this.internetConnectivity;
        int hashCode6 = (hashCode5 + (internetConnectivity2 == null ? 0 : internetConnectivity2.hashCode())) * 31;
        String str7 = this.opportunityMissReason;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode6 + i;
    }

    public final boolean isPreloaded() {
        return this.isPreloaded;
    }

    @NotNull
    public String toString() {
        String str = this.adType;
        String str2 = this.adUnitId;
        String str3 = this.adUnitName;
        String str4 = this.status;
        long j = this.loadingTime;
        long j2 = this.timestamp;
        String str5 = this.activityName;
        int i = this.adPosition;
        String str6 = this.errorMessage;
        String str7 = this.errorCode;
        String str8 = this.adNetwork;
        String str9 = this.impressionId;
        String str10 = this.adSize;
        boolean z = this.isPreloaded;
        int i2 = this.retryAttempt;
        String str11 = this.sessionId;
        String str12 = this.userSegment;
        InternetConnectivity internetConnectivity2 = this.internetConnectivity;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("AdDebugInfo(adType=", str, ", adUnitId=", str2, ", adUnitName=");
        C0810OooO0o.OooOo00(OooO0oo, str3, ", status=", str4, ", loadingTime=");
        OooO0oo.append(j);
        OooOOO0.OooOOo(OooO0oo, ", timestamp=", j2, ", activityName=");
        OooO0oo.append(str5);
        OooO0oo.append(", adPosition=");
        OooO0oo.append(i);
        OooO0oo.append(", errorMessage=");
        C0810OooO0o.OooOo00(OooO0oo, str6, ", errorCode=", str7, ", adNetwork=");
        C0810OooO0o.OooOo00(OooO0oo, str8, ", impressionId=", str9, ", adSize=");
        OooO0oo.append(str10);
        OooO0oo.append(", isPreloaded=");
        OooO0oo.append(z);
        OooO0oo.append(", retryAttempt=");
        OooOOO0.OooOOo0(OooO0oo, i2, ", sessionId=", str11, ", userSegment=");
        OooO0oo.append(str12);
        OooO0oo.append(", internetConnectivity=");
        OooO0oo.append(internetConnectivity2);
        OooO0oo.append(", opportunityMissReason=");
        return C2371HISPj7KHQ7.OooO0oO(OooO0oo, this.opportunityMissReason, ")");
    }

    public AdDebugInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, int i, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, boolean z, int i2, @NotNull String str11, @Nullable String str12, @Nullable InternetConnectivity internetConnectivity2, @Nullable String str13) {
        String str14 = str5;
        String str15 = str11;
        C8255OooO0o0.OooOOO0(str, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str4, "status");
        C8255OooO0o0.OooOOO0(str14, "activityName");
        C8255OooO0o0.OooOOO0(str15, "sessionId");
        this.adType = str;
        this.adUnitId = str2;
        this.adUnitName = str3;
        this.status = str4;
        this.loadingTime = j;
        this.timestamp = j2;
        this.activityName = str14;
        this.adPosition = i;
        this.errorMessage = str6;
        this.errorCode = str7;
        this.adNetwork = str8;
        this.impressionId = str9;
        this.adSize = str10;
        this.isPreloaded = z;
        this.retryAttempt = i2;
        this.sessionId = str15;
        this.userSegment = str12;
        this.internetConnectivity = internetConnectivity2;
        this.opportunityMissReason = str13;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdDebugInfo(java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, long r27, long r29, java.lang.String r31, int r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, boolean r38, int r39, java.lang.String r40, java.lang.String r41, com.grow.common.utilities.debug.model.InternetConnectivity r42, java.lang.String r43, int r44, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r45) {
        /*
            r22 = this;
            r0 = r44
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r23
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r24
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001a
            r4 = r2
            goto L_0x001c
        L_0x001a:
            r4 = r25
        L_0x001c:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0022
            r5 = r2
            goto L_0x0024
        L_0x0022:
            r5 = r26
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002b
            r6 = 0
            goto L_0x002d
        L_0x002b:
            r6 = r27
        L_0x002d:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0036
            long r8 = java.lang.System.currentTimeMillis()
            goto L_0x0038
        L_0x0036:
            r8 = r29
        L_0x0038:
            r10 = r0 & 64
            if (r10 == 0) goto L_0x003e
            r10 = r2
            goto L_0x0040
        L_0x003e:
            r10 = r31
        L_0x0040:
            r11 = r0 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L_0x0046
            r11 = -1
            goto L_0x0048
        L_0x0046:
            r11 = r32
        L_0x0048:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x004e
            r12 = 0
            goto L_0x0050
        L_0x004e:
            r12 = r33
        L_0x0050:
            r14 = r0 & 512(0x200, float:7.175E-43)
            if (r14 == 0) goto L_0x0056
            r14 = 0
            goto L_0x0058
        L_0x0056:
            r14 = r34
        L_0x0058:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L_0x005e
            r15 = 0
            goto L_0x0060
        L_0x005e:
            r15 = r35
        L_0x0060:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0066
            r13 = 0
            goto L_0x0068
        L_0x0066:
            r13 = r36
        L_0x0068:
            r45 = r2
            r2 = r0 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L_0x0070
            r2 = 0
            goto L_0x0072
        L_0x0070:
            r2 = r37
        L_0x0072:
            r16 = r2
            r2 = r0 & 8192(0x2000, float:1.14794E-41)
            r17 = 0
            if (r2 == 0) goto L_0x007d
            r2 = r17
            goto L_0x007f
        L_0x007d:
            r2 = r38
        L_0x007f:
            r18 = r2
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            r17 = r39
        L_0x0088:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x0091
            r2 = r45
            goto L_0x0093
        L_0x0091:
            r2 = r40
        L_0x0093:
            r19 = 65536(0x10000, float:9.18355E-41)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x009c
            r19 = 0
            goto L_0x009e
        L_0x009c:
            r19 = r41
        L_0x009e:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00a7
            r20 = 0
            goto L_0x00a9
        L_0x00a7:
            r20 = r42
        L_0x00a9:
            r21 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r21
            if (r0 == 0) goto L_0x00b1
            r0 = 0
            goto L_0x00b3
        L_0x00b1:
            r0 = r43
        L_0x00b3:
            r23 = r22
            r24 = r1
            r25 = r3
            r26 = r4
            r27 = r5
            r28 = r6
            r30 = r8
            r32 = r10
            r33 = r11
            r34 = r12
            r35 = r14
            r36 = r15
            r37 = r13
            r38 = r16
            r39 = r18
            r40 = r17
            r41 = r2
            r42 = r19
            r43 = r20
            r44 = r0
            r23.<init>(r24, r25, r26, r27, r28, r30, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.AdDebugInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, int, java.lang.String, java.lang.String, com.grow.common.utilities.debug.model.InternetConnectivity, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
