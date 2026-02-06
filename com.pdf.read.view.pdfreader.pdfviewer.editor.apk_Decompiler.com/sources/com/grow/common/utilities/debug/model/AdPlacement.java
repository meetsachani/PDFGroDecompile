package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import com.ironsource.d9;
import com.ironsource.uq;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdPlacement {
    @NotNull
    private final String activityName;
    @NotNull
    private final String adType;
    @NotNull
    private final Map<String, String> context;
    private final long createdAt;
    private final boolean isActive;
    @NotNull
    private final String placementId;
    @NotNull
    private final String placementName;
    @NotNull
    private final String placementType;
    private final int position;
    private final int priority;
    @NotNull
    private final String screenLocation;

    public AdPlacement(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull Map<String, String> map, int i2, boolean z, long j) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, uq.d);
        C8255OooO0o0.OooOOO0(str3, "activityName");
        C8255OooO0o0.OooOOO0(str4, "placementType");
        C8255OooO0o0.OooOOO0(str5, "adType");
        C8255OooO0o0.OooOOO0(str6, "screenLocation");
        C8255OooO0o0.OooOOO0(map, "context");
        this.placementId = str;
        this.placementName = str2;
        this.activityName = str3;
        this.placementType = str4;
        this.adType = str5;
        this.position = i;
        this.screenLocation = str6;
        this.context = map;
        this.priority = i2;
        this.isActive = z;
        this.createdAt = j;
    }

    public static /* synthetic */ AdPlacement copy$default(AdPlacement adPlacement, String str, String str2, String str3, String str4, String str5, int i, String str6, Map map, int i2, boolean z, long j, int i3, Object obj) {
        AdPlacement adPlacement2 = adPlacement;
        int i4 = i3;
        return adPlacement.copy((i4 & 1) != 0 ? adPlacement2.placementId : str, (i4 & 2) != 0 ? adPlacement2.placementName : str2, (i4 & 4) != 0 ? adPlacement2.activityName : str3, (i4 & 8) != 0 ? adPlacement2.placementType : str4, (i4 & 16) != 0 ? adPlacement2.adType : str5, (i4 & 32) != 0 ? adPlacement2.position : i, (i4 & 64) != 0 ? adPlacement2.screenLocation : str6, (i4 & 128) != 0 ? adPlacement2.context : map, (i4 & 256) != 0 ? adPlacement2.priority : i2, (i4 & 512) != 0 ? adPlacement2.isActive : z, (i4 & 1024) != 0 ? adPlacement2.createdAt : j);
    }

    @NotNull
    public final String component1() {
        return this.placementId;
    }

    public final boolean component10() {
        return this.isActive;
    }

    public final long component11() {
        return this.createdAt;
    }

    @NotNull
    public final String component2() {
        return this.placementName;
    }

    @NotNull
    public final String component3() {
        return this.activityName;
    }

    @NotNull
    public final String component4() {
        return this.placementType;
    }

    @NotNull
    public final String component5() {
        return this.adType;
    }

    public final int component6() {
        return this.position;
    }

    @NotNull
    public final String component7() {
        return this.screenLocation;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.context;
    }

    public final int component9() {
        return this.priority;
    }

    @NotNull
    public final AdPlacement copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull Map<String, String> map, int i2, boolean z, long j) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        String str7 = str2;
        C8255OooO0o0.OooOOO0(str7, uq.d);
        String str8 = str3;
        C8255OooO0o0.OooOOO0(str8, "activityName");
        String str9 = str4;
        C8255OooO0o0.OooOOO0(str9, "placementType");
        String str10 = str5;
        C8255OooO0o0.OooOOO0(str10, "adType");
        String str11 = str6;
        C8255OooO0o0.OooOOO0(str11, "screenLocation");
        Map<String, String> map2 = map;
        C8255OooO0o0.OooOOO0(map2, "context");
        return new AdPlacement(str, str7, str8, str9, str10, i, str11, map2, i2, z, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPlacement)) {
            return false;
        }
        AdPlacement adPlacement = (AdPlacement) obj;
        return C8255OooO0o0.OooO0o(this.placementId, adPlacement.placementId) && C8255OooO0o0.OooO0o(this.placementName, adPlacement.placementName) && C8255OooO0o0.OooO0o(this.activityName, adPlacement.activityName) && C8255OooO0o0.OooO0o(this.placementType, adPlacement.placementType) && C8255OooO0o0.OooO0o(this.adType, adPlacement.adType) && this.position == adPlacement.position && C8255OooO0o0.OooO0o(this.screenLocation, adPlacement.screenLocation) && C8255OooO0o0.OooO0o(this.context, adPlacement.context) && this.priority == adPlacement.priority && this.isActive == adPlacement.isActive && this.createdAt == adPlacement.createdAt;
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    @NotNull
    public final String getAdType() {
        return this.adType;
    }

    @NotNull
    public final Map<String, String> getContext() {
        return this.context;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final String getPlacementName() {
        return this.placementName;
    }

    @NotNull
    public final String getPlacementType() {
        return this.placementType;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getScreenLocation() {
        return this.screenLocation;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.position, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.placementId.hashCode() * 31, 31, this.placementName), 31, this.activityName), 31, this.placementType), 31, this.adType), 31), 31, this.screenLocation);
        return Long.hashCode(this.createdAt) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.Wja3o2vx62(this.priority, (this.context.hashCode() + HISPj7KHQ7) * 31, 31), 31, this.isActive);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    @NotNull
    public String toString() {
        String str = this.placementId;
        String str2 = this.placementName;
        String str3 = this.activityName;
        String str4 = this.placementType;
        String str5 = this.adType;
        int i = this.position;
        String str6 = this.screenLocation;
        Map<String, String> map = this.context;
        int i2 = this.priority;
        boolean z = this.isActive;
        long j = this.createdAt;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("AdPlacement(placementId=", str, ", placementName=", str2, ", activityName=");
        C0810OooO0o.OooOo00(OooO0oo, str3, ", placementType=", str4, ", adType=");
        OooO0oo.append(str5);
        OooO0oo.append(", position=");
        OooO0oo.append(i);
        OooO0oo.append(", screenLocation=");
        OooO0oo.append(str6);
        OooO0oo.append(", context=");
        OooO0oo.append(map);
        OooO0oo.append(", priority=");
        OooO0oo.append(i2);
        OooO0oo.append(", isActive=");
        OooO0oo.append(z);
        OooO0oo.append(", createdAt=");
        return C2371HISPj7KHQ7.OooO0o(OooO0oo, j, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdPlacement(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, java.lang.String r22, java.util.Map r23, int r24, boolean r25, long r26, int r28, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0009
            r1 = -1
            r8 = r1
            goto L_0x000b
        L_0x0009:
            r8 = r21
        L_0x000b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0013
            java.lang.String r1 = ""
            r9 = r1
            goto L_0x0015
        L_0x0013:
            r9 = r22
        L_0x0015:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x001f
            java.util.Map r1 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
            r10 = r1
            goto L_0x0021
        L_0x001f:
            r10 = r23
        L_0x0021:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0028
            r1 = 0
            r11 = r1
            goto L_0x002a
        L_0x0028:
            r11 = r24
        L_0x002a:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0031
            r1 = 1
            r12 = r1
            goto L_0x0033
        L_0x0031:
            r12 = r25
        L_0x0033:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x003d
            long r0 = java.lang.System.currentTimeMillis()
            r13 = r0
            goto L_0x003f
        L_0x003d:
            r13 = r26
        L_0x003f:
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.AdPlacement.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.util.Map, int, boolean, long, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
