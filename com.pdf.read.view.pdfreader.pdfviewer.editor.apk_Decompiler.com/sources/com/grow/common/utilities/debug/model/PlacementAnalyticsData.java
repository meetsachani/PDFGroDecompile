package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PlacementAnalyticsData {
    private final int activePlacements;
    @NotNull
    private final String bestPerformingAdType;
    @NotNull
    private final String bestPerformingLocation;
    private final double currentShowRate;
    private final double optimizationPotential;
    @NotNull
    private final Map<String, Double> performanceByType;
    @NotNull
    private final Map<String, Integer> placementsByActivity;
    private final double theoreticalMaxRate;
    @NotNull
    private final String topPerformingPlacement;
    private final int totalOpportunities;
    private final int totalPlacements;
    @NotNull
    private final String worstPerformingPlacement;

    public PlacementAnalyticsData() {
        this(0, 0, 0, 0.0d, 0.0d, 0.0d, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, 4095, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ PlacementAnalyticsData copy$default(PlacementAnalyticsData placementAnalyticsData, int i, int i2, int i3, double d, double d2, double d3, String str, String str2, String str3, String str4, Map map, Map map2, int i4, Object obj) {
        PlacementAnalyticsData placementAnalyticsData2 = placementAnalyticsData;
        int i5 = i4;
        return placementAnalyticsData.copy((i5 & 1) != 0 ? placementAnalyticsData2.totalPlacements : i, (i5 & 2) != 0 ? placementAnalyticsData2.activePlacements : i2, (i5 & 4) != 0 ? placementAnalyticsData2.totalOpportunities : i3, (i5 & 8) != 0 ? placementAnalyticsData2.currentShowRate : d, (i5 & 16) != 0 ? placementAnalyticsData2.theoreticalMaxRate : d2, (i5 & 32) != 0 ? placementAnalyticsData2.optimizationPotential : d3, (i5 & 64) != 0 ? placementAnalyticsData2.topPerformingPlacement : str, (i5 & 128) != 0 ? placementAnalyticsData2.worstPerformingPlacement : str2, (i5 & 256) != 0 ? placementAnalyticsData2.bestPerformingAdType : str3, (i5 & 512) != 0 ? placementAnalyticsData2.bestPerformingLocation : str4, (i5 & 1024) != 0 ? placementAnalyticsData2.placementsByActivity : map, (i5 & 2048) != 0 ? placementAnalyticsData2.performanceByType : map2);
    }

    public final int component1() {
        return this.totalPlacements;
    }

    @NotNull
    public final String component10() {
        return this.bestPerformingLocation;
    }

    @NotNull
    public final Map<String, Integer> component11() {
        return this.placementsByActivity;
    }

    @NotNull
    public final Map<String, Double> component12() {
        return this.performanceByType;
    }

    public final int component2() {
        return this.activePlacements;
    }

    public final int component3() {
        return this.totalOpportunities;
    }

    public final double component4() {
        return this.currentShowRate;
    }

    public final double component5() {
        return this.theoreticalMaxRate;
    }

    public final double component6() {
        return this.optimizationPotential;
    }

    @NotNull
    public final String component7() {
        return this.topPerformingPlacement;
    }

    @NotNull
    public final String component8() {
        return this.worstPerformingPlacement;
    }

    @NotNull
    public final String component9() {
        return this.bestPerformingAdType;
    }

    @NotNull
    public final PlacementAnalyticsData copy(int i, int i2, int i3, double d, double d2, double d3, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map<String, Integer> map, @NotNull Map<String, Double> map2) {
        String str5 = str;
        C8255OooO0o0.OooOOO0(str5, "topPerformingPlacement");
        String str6 = str2;
        C8255OooO0o0.OooOOO0(str6, "worstPerformingPlacement");
        String str7 = str3;
        C8255OooO0o0.OooOOO0(str7, "bestPerformingAdType");
        String str8 = str4;
        C8255OooO0o0.OooOOO0(str8, "bestPerformingLocation");
        Map<String, Integer> map3 = map;
        C8255OooO0o0.OooOOO0(map3, "placementsByActivity");
        C8255OooO0o0.OooOOO0(map2, "performanceByType");
        return new PlacementAnalyticsData(i, i2, i3, d, d2, d3, str5, str6, str7, str8, map3, map2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlacementAnalyticsData)) {
            return false;
        }
        PlacementAnalyticsData placementAnalyticsData = (PlacementAnalyticsData) obj;
        return this.totalPlacements == placementAnalyticsData.totalPlacements && this.activePlacements == placementAnalyticsData.activePlacements && this.totalOpportunities == placementAnalyticsData.totalOpportunities && Double.compare(this.currentShowRate, placementAnalyticsData.currentShowRate) == 0 && Double.compare(this.theoreticalMaxRate, placementAnalyticsData.theoreticalMaxRate) == 0 && Double.compare(this.optimizationPotential, placementAnalyticsData.optimizationPotential) == 0 && C8255OooO0o0.OooO0o(this.topPerformingPlacement, placementAnalyticsData.topPerformingPlacement) && C8255OooO0o0.OooO0o(this.worstPerformingPlacement, placementAnalyticsData.worstPerformingPlacement) && C8255OooO0o0.OooO0o(this.bestPerformingAdType, placementAnalyticsData.bestPerformingAdType) && C8255OooO0o0.OooO0o(this.bestPerformingLocation, placementAnalyticsData.bestPerformingLocation) && C8255OooO0o0.OooO0o(this.placementsByActivity, placementAnalyticsData.placementsByActivity) && C8255OooO0o0.OooO0o(this.performanceByType, placementAnalyticsData.performanceByType);
    }

    public final int getActivePlacements() {
        return this.activePlacements;
    }

    @NotNull
    public final String getBestPerformingAdType() {
        return this.bestPerformingAdType;
    }

    @NotNull
    public final String getBestPerformingLocation() {
        return this.bestPerformingLocation;
    }

    public final double getCurrentShowRate() {
        return this.currentShowRate;
    }

    public final double getOptimizationPotential() {
        return this.optimizationPotential;
    }

    @NotNull
    public final Map<String, Double> getPerformanceByType() {
        return this.performanceByType;
    }

    @NotNull
    public final Map<String, Integer> getPlacementsByActivity() {
        return this.placementsByActivity;
    }

    public final double getTheoreticalMaxRate() {
        return this.theoreticalMaxRate;
    }

    @NotNull
    public final String getTopPerformingPlacement() {
        return this.topPerformingPlacement;
    }

    public final int getTotalOpportunities() {
        return this.totalOpportunities;
    }

    public final int getTotalPlacements() {
        return this.totalPlacements;
    }

    @NotNull
    public final String getWorstPerformingPlacement() {
        return this.worstPerformingPlacement;
    }

    public int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.totalOpportunities, C0810OooO0o.Wja3o2vx62(this.activePlacements, Integer.hashCode(this.totalPlacements) * 31, 31), 31);
        int hashCode = Double.hashCode(this.theoreticalMaxRate);
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7((Double.hashCode(this.optimizationPotential) + ((hashCode + ((Double.hashCode(this.currentShowRate) + Wja3o2vx62) * 31)) * 31)) * 31, 31, this.topPerformingPlacement), 31, this.worstPerformingPlacement), 31, this.bestPerformingAdType), 31, this.bestPerformingLocation);
        return this.performanceByType.hashCode() + ((this.placementsByActivity.hashCode() + HISPj7KHQ7) * 31);
    }

    @NotNull
    public String toString() {
        int i = this.totalPlacements;
        int i2 = this.activePlacements;
        int i3 = this.totalOpportunities;
        double d = this.currentShowRate;
        double d2 = this.theoreticalMaxRate;
        double d3 = this.optimizationPotential;
        String str = this.topPerformingPlacement;
        String str2 = this.worstPerformingPlacement;
        String str3 = this.bestPerformingAdType;
        String str4 = this.bestPerformingLocation;
        Map<String, Integer> map = this.placementsByActivity;
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "PlacementAnalyticsData(totalPlacements=", ", activePlacements=", ", totalOpportunities=");
        BsUTWEAMAI.append(i3);
        BsUTWEAMAI.append(", currentShowRate=");
        BsUTWEAMAI.append(d);
        BsUTWEAMAI.append(", theoreticalMaxRate=");
        BsUTWEAMAI.append(d2);
        BsUTWEAMAI.append(", optimizationPotential=");
        BsUTWEAMAI.append(d3);
        BsUTWEAMAI.append(", topPerformingPlacement=");
        BsUTWEAMAI.append(str);
        C0810OooO0o.OooOo00(BsUTWEAMAI, ", worstPerformingPlacement=", str2, ", bestPerformingAdType=", str3);
        BsUTWEAMAI.append(", bestPerformingLocation=");
        BsUTWEAMAI.append(str4);
        BsUTWEAMAI.append(", placementsByActivity=");
        BsUTWEAMAI.append(map);
        BsUTWEAMAI.append(", performanceByType=");
        BsUTWEAMAI.append(this.performanceByType);
        BsUTWEAMAI.append(")");
        return BsUTWEAMAI.toString();
    }

    public PlacementAnalyticsData(int i, int i2, int i3, double d, double d2, double d3, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map<String, Integer> map, @NotNull Map<String, Double> map2) {
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Map<String, Integer> map3 = map;
        Map<String, Double> map4 = map2;
        C8255OooO0o0.OooOOO0(str5, "topPerformingPlacement");
        C8255OooO0o0.OooOOO0(str6, "worstPerformingPlacement");
        C8255OooO0o0.OooOOO0(str7, "bestPerformingAdType");
        C8255OooO0o0.OooOOO0(str8, "bestPerformingLocation");
        C8255OooO0o0.OooOOO0(map3, "placementsByActivity");
        C8255OooO0o0.OooOOO0(map4, "performanceByType");
        this.totalPlacements = i;
        this.activePlacements = i2;
        this.totalOpportunities = i3;
        this.currentShowRate = d;
        this.theoreticalMaxRate = d2;
        this.optimizationPotential = d3;
        this.topPerformingPlacement = str5;
        this.worstPerformingPlacement = str6;
        this.bestPerformingAdType = str7;
        this.bestPerformingLocation = str8;
        this.placementsByActivity = map3;
        this.performanceByType = map4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PlacementAnalyticsData(int r16, int r17, int r18, double r19, double r21, double r23, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.util.Map r29, java.util.Map r30, int r31, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r32) {
        /*
            r15 = this;
            r0 = r31
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r16
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r17
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            r2 = r18
        L_0x001a:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L_0x0022
            r7 = r5
            goto L_0x0024
        L_0x0022:
            r7 = r19
        L_0x0024:
            r4 = r0 & 16
            if (r4 == 0) goto L_0x002a
            r9 = r5
            goto L_0x002c
        L_0x002a:
            r9 = r21
        L_0x002c:
            r4 = r0 & 32
            if (r4 == 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r5 = r23
        L_0x0033:
            r4 = r0 & 64
            java.lang.String r11 = ""
            if (r4 == 0) goto L_0x003b
            r4 = r11
            goto L_0x003d
        L_0x003b:
            r4 = r25
        L_0x003d:
            r12 = r0 & 128(0x80, float:1.794E-43)
            if (r12 == 0) goto L_0x0043
            r12 = r11
            goto L_0x0045
        L_0x0043:
            r12 = r26
        L_0x0045:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L_0x004b
            r13 = r11
            goto L_0x004d
        L_0x004b:
            r13 = r27
        L_0x004d:
            r14 = r0 & 512(0x200, float:7.175E-43)
            if (r14 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r11 = r28
        L_0x0054:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x005d
            java.util.Map r14 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
            goto L_0x005f
        L_0x005d:
            r14 = r29
        L_0x005f:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0068
            java.util.Map r0 = kotlin.collections.HISPj7KHQ7.BsUTWEAMAI()
            goto L_0x006a
        L_0x0068:
            r0 = r30
        L_0x006a:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r2
            r20 = r7
            r22 = r9
            r24 = r5
            r26 = r4
            r27 = r12
            r28 = r13
            r29 = r11
            r30 = r14
            r31 = r0
            r16.<init>(r17, r18, r19, r20, r22, r24, r26, r27, r28, r29, r30, r31)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.PlacementAnalyticsData.<init>(int, int, int, double, double, double, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.Map, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
