package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oOOooo.C6334DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PlacementOpportunity {
    @NotNull
    public static final String APP_FOREGROUND = "FOREGROUND";
    @NotNull
    public static final C6334DxDJysLV5r Companion = new Object();
    @NotNull
    public static final String ENGAGEMENT_MEDIUM = "MEDIUM";
    @NotNull
    public static final String MEMORY_HIGH = "HIGH";
    @NotNull
    public static final String MEMORY_LOW = "LOW";
    @NotNull
    public static final String MEMORY_NORMAL = "NORMAL";
    @NotNull
    public static final String NETWORK_MOBILE = "MOBILE";
    @NotNull
    public static final String NETWORK_WIFI = "WIFI";
    @NotNull
    private final String appState;
    @NotNull
    private final String memoryPressure;
    @NotNull
    private final String networkCondition;
    @NotNull
    private final String placementId;
    private final float screenVisibility;
    @NotNull
    private final String sessionId;
    @Nullable
    private final String skipReason;
    private final long timestamp;
    @NotNull
    private final String userEngagement;
    @Nullable
    private final String userInteractionBefore;
    private final boolean wasAdRequested;
    private final boolean wasAdShown;

    public PlacementOpportunity(@NotNull String str, long j, @NotNull String str2, @Nullable String str3, float f, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z, boolean z2, @Nullable String str8) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, "sessionId");
        C8255OooO0o0.OooOOO0(str4, "userEngagement");
        C8255OooO0o0.OooOOO0(str5, "networkCondition");
        C8255OooO0o0.OooOOO0(str6, "appState");
        C8255OooO0o0.OooOOO0(str7, "memoryPressure");
        this.placementId = str;
        this.timestamp = j;
        this.sessionId = str2;
        this.userInteractionBefore = str3;
        this.screenVisibility = f;
        this.userEngagement = str4;
        this.networkCondition = str5;
        this.appState = str6;
        this.memoryPressure = str7;
        this.wasAdRequested = z;
        this.wasAdShown = z2;
        this.skipReason = str8;
    }

    public static /* synthetic */ PlacementOpportunity copy$default(PlacementOpportunity placementOpportunity, String str, long j, String str2, String str3, float f, String str4, String str5, String str6, String str7, boolean z, boolean z2, String str8, int i, Object obj) {
        PlacementOpportunity placementOpportunity2 = placementOpportunity;
        int i2 = i;
        return placementOpportunity.copy((i2 & 1) != 0 ? placementOpportunity2.placementId : str, (i2 & 2) != 0 ? placementOpportunity2.timestamp : j, (i2 & 4) != 0 ? placementOpportunity2.sessionId : str2, (i2 & 8) != 0 ? placementOpportunity2.userInteractionBefore : str3, (i2 & 16) != 0 ? placementOpportunity2.screenVisibility : f, (i2 & 32) != 0 ? placementOpportunity2.userEngagement : str4, (i2 & 64) != 0 ? placementOpportunity2.networkCondition : str5, (i2 & 128) != 0 ? placementOpportunity2.appState : str6, (i2 & 256) != 0 ? placementOpportunity2.memoryPressure : str7, (i2 & 512) != 0 ? placementOpportunity2.wasAdRequested : z, (i2 & 1024) != 0 ? placementOpportunity2.wasAdShown : z2, (i2 & 2048) != 0 ? placementOpportunity2.skipReason : str8);
    }

    @NotNull
    public final String component1() {
        return this.placementId;
    }

    public final boolean component10() {
        return this.wasAdRequested;
    }

    public final boolean component11() {
        return this.wasAdShown;
    }

    @Nullable
    public final String component12() {
        return this.skipReason;
    }

    public final long component2() {
        return this.timestamp;
    }

    @NotNull
    public final String component3() {
        return this.sessionId;
    }

    @Nullable
    public final String component4() {
        return this.userInteractionBefore;
    }

    public final float component5() {
        return this.screenVisibility;
    }

    @NotNull
    public final String component6() {
        return this.userEngagement;
    }

    @NotNull
    public final String component7() {
        return this.networkCondition;
    }

    @NotNull
    public final String component8() {
        return this.appState;
    }

    @NotNull
    public final String component9() {
        return this.memoryPressure;
    }

    @NotNull
    public final PlacementOpportunity copy(@NotNull String str, long j, @NotNull String str2, @Nullable String str3, float f, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z, boolean z2, @Nullable String str8) {
        String str9 = str;
        C8255OooO0o0.OooOOO0(str9, d9.j);
        String str10 = str2;
        C8255OooO0o0.OooOOO0(str10, "sessionId");
        String str11 = str4;
        C8255OooO0o0.OooOOO0(str11, "userEngagement");
        String str12 = str5;
        C8255OooO0o0.OooOOO0(str12, "networkCondition");
        String str13 = str6;
        C8255OooO0o0.OooOOO0(str13, "appState");
        String str14 = str7;
        C8255OooO0o0.OooOOO0(str14, "memoryPressure");
        return new PlacementOpportunity(str9, j, str10, str3, f, str11, str12, str13, str14, z, z2, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlacementOpportunity)) {
            return false;
        }
        PlacementOpportunity placementOpportunity = (PlacementOpportunity) obj;
        return C8255OooO0o0.OooO0o(this.placementId, placementOpportunity.placementId) && this.timestamp == placementOpportunity.timestamp && C8255OooO0o0.OooO0o(this.sessionId, placementOpportunity.sessionId) && C8255OooO0o0.OooO0o(this.userInteractionBefore, placementOpportunity.userInteractionBefore) && Float.compare(this.screenVisibility, placementOpportunity.screenVisibility) == 0 && C8255OooO0o0.OooO0o(this.userEngagement, placementOpportunity.userEngagement) && C8255OooO0o0.OooO0o(this.networkCondition, placementOpportunity.networkCondition) && C8255OooO0o0.OooO0o(this.appState, placementOpportunity.appState) && C8255OooO0o0.OooO0o(this.memoryPressure, placementOpportunity.memoryPressure) && this.wasAdRequested == placementOpportunity.wasAdRequested && this.wasAdShown == placementOpportunity.wasAdShown && C8255OooO0o0.OooO0o(this.skipReason, placementOpportunity.skipReason);
    }

    @NotNull
    public final String getAppState() {
        return this.appState;
    }

    @NotNull
    public final String getMemoryPressure() {
        return this.memoryPressure;
    }

    @NotNull
    public final String getNetworkCondition() {
        return this.networkCondition;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public final float getScreenVisibility() {
        return this.screenVisibility;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getSkipReason() {
        return this.skipReason;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getUserEngagement() {
        return this.userEngagement;
    }

    @Nullable
    public final String getUserInteractionBefore() {
        return this.userInteractionBefore;
    }

    public final boolean getWasAdRequested() {
        return this.wasAdRequested;
    }

    public final boolean getWasAdShown() {
        return this.wasAdShown;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(this.placementId.hashCode() * 31, 31, this.timestamp), 31, this.sessionId);
        String str = this.userInteractionBefore;
        int i = 0;
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.HISPj7KHQ7(this.screenVisibility, (HISPj7KHQ7 + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.userEngagement), 31, this.networkCondition), 31, this.appState), 31, this.memoryPressure), 31, this.wasAdRequested), 31, this.wasAdShown);
        String str2 = this.skipReason;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return R7N8DF4OVS + i;
    }

    @NotNull
    public String toString() {
        String str = this.placementId;
        long j = this.timestamp;
        String str2 = this.sessionId;
        String str3 = this.userInteractionBefore;
        float f = this.screenVisibility;
        String str4 = this.userEngagement;
        String str5 = this.networkCondition;
        String str6 = this.appState;
        String str7 = this.memoryPressure;
        boolean z = this.wasAdRequested;
        boolean z2 = this.wasAdShown;
        String str8 = this.skipReason;
        StringBuilder sb = new StringBuilder("PlacementOpportunity(placementId=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(j);
        C0810OooO0o.OooOo00(sb, ", sessionId=", str2, ", userInteractionBefore=", str3);
        sb.append(", screenVisibility=");
        sb.append(f);
        sb.append(", userEngagement=");
        sb.append(str4);
        C0810OooO0o.OooOo00(sb, ", networkCondition=", str5, ", appState=", str6);
        sb.append(", memoryPressure=");
        sb.append(str7);
        sb.append(", wasAdRequested=");
        sb.append(z);
        sb.append(", wasAdShown=");
        sb.append(z2);
        sb.append(", skipReason=");
        sb.append(str8);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PlacementOpportunity(java.lang.String r18, long r19, java.lang.String r21, java.lang.String r22, float r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, boolean r28, boolean r29, java.lang.String r30, int r31, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r32) {
        /*
            r17 = this;
            r0 = r31
            r1 = r0 & 2
            if (r1 == 0) goto L_0x000c
            long r1 = java.lang.System.currentTimeMillis()
            r5 = r1
            goto L_0x000e
        L_0x000c:
            r5 = r19
        L_0x000e:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0015
            r8 = r2
            goto L_0x0017
        L_0x0015:
            r8 = r22
        L_0x0017:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001f
            r1 = 1065353216(0x3f800000, float:1.0)
            r9 = r1
            goto L_0x0021
        L_0x001f:
            r9 = r23
        L_0x0021:
            r1 = r0 & 32
            java.lang.String r3 = "UNKNOWN"
            if (r1 == 0) goto L_0x0029
            r10 = r3
            goto L_0x002b
        L_0x0029:
            r10 = r24
        L_0x002b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0031
            r11 = r3
            goto L_0x0033
        L_0x0031:
            r11 = r25
        L_0x0033:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x003b
            java.lang.String r1 = "FOREGROUND"
            r12 = r1
            goto L_0x003d
        L_0x003b:
            r12 = r26
        L_0x003d:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0045
            java.lang.String r1 = "NORMAL"
            r13 = r1
            goto L_0x0047
        L_0x0045:
            r13 = r27
        L_0x0047:
            r1 = r0 & 512(0x200, float:7.175E-43)
            r3 = 0
            if (r1 == 0) goto L_0x004e
            r14 = r3
            goto L_0x0050
        L_0x004e:
            r14 = r28
        L_0x0050:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0056
            r15 = r3
            goto L_0x0058
        L_0x0056:
            r15 = r29
        L_0x0058:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005f
            r16 = r2
            goto L_0x0061
        L_0x005f:
            r16 = r30
        L_0x0061:
            r3 = r17
            r4 = r18
            r7 = r21
            r3.<init>(r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.PlacementOpportunity.<init>(java.lang.String, long, java.lang.String, java.lang.String, float, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
