package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PlacementPerformance {
    private final int adClicks;
    private final int adFailures;
    private final int adLoads;
    private final int adRequests;
    private final int adShows;
    private final double averageLoadTime;
    private final double clickThroughRate;
    private final long lastUpdated;
    private final double loadSuccessRate;
    private final double opportunityRate;
    private final double overallSuccessRate;
    private final double performanceScore;
    @NotNull
    private final String placementId;
    @NotNull
    private final String recommendation;
    private final double revenuePerOpportunity;
    private final double revenuePerShow;
    private final double showSuccessRate;
    private final int totalOpportunities;
    @NotNull
    private final String trend;

    public PlacementPerformance(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, double d, long j, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, @NotNull String str2, @NotNull String str3) {
        String str4 = str2;
        String str5 = str3;
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str4, "trend");
        C8255OooO0o0.OooOOO0(str5, NotificationCompat.CATEGORY_RECOMMENDATION);
        this.placementId = str;
        this.totalOpportunities = i;
        this.adRequests = i2;
        this.adLoads = i3;
        this.adShows = i4;
        this.adClicks = i5;
        this.adFailures = i6;
        this.averageLoadTime = d;
        this.lastUpdated = j;
        this.opportunityRate = d2;
        this.loadSuccessRate = d3;
        this.showSuccessRate = d4;
        this.clickThroughRate = d5;
        this.overallSuccessRate = d6;
        this.revenuePerOpportunity = d7;
        this.revenuePerShow = d8;
        this.performanceScore = d9;
        this.trend = str4;
        this.recommendation = str5;
    }

    private final double calculatePerformanceScore(double d, double d2, double d3) {
        double d4 = ((double) 100) * d;
        double d5 = ((double) 10) * d2;
        double d6 = 100.0d;
        if (d5 > 100.0d) {
            d5 = 100.0d;
        }
        double d7 = 0.0d;
        if (d3 > 0.0d) {
            double d8 = ((double) 5000) / d3;
            if (d8 <= 100.0d) {
                d6 = d8;
            }
            d7 = d6;
        }
        return C6676OooO0o.Oooo0oo((d7 * 0.1d) + (d5 * 0.2d) + (d4 * 0.4d), 0.0d, 100.0d);
    }

    public static /* synthetic */ PlacementPerformance copy$default(PlacementPerformance placementPerformance, String str, int i, int i2, int i3, int i4, int i5, int i6, double d, long j, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, String str2, String str3, int i7, Object obj) {
        PlacementPerformance placementPerformance2 = placementPerformance;
        int i8 = i7;
        return placementPerformance.copy((i8 & 1) != 0 ? placementPerformance2.placementId : str, (i8 & 2) != 0 ? placementPerformance2.totalOpportunities : i, (i8 & 4) != 0 ? placementPerformance2.adRequests : i2, (i8 & 8) != 0 ? placementPerformance2.adLoads : i3, (i8 & 16) != 0 ? placementPerformance2.adShows : i4, (i8 & 32) != 0 ? placementPerformance2.adClicks : i5, (i8 & 64) != 0 ? placementPerformance2.adFailures : i6, (i8 & 128) != 0 ? placementPerformance2.averageLoadTime : d, (i8 & 256) != 0 ? placementPerformance2.lastUpdated : j, (i8 & 512) != 0 ? placementPerformance2.opportunityRate : d2, (i8 & 1024) != 0 ? placementPerformance2.loadSuccessRate : d3, (i8 & 2048) != 0 ? placementPerformance2.showSuccessRate : d4, (i8 & 4096) != 0 ? placementPerformance2.clickThroughRate : d5, (i8 & 8192) != 0 ? placementPerformance2.overallSuccessRate : d6, (i8 & 16384) != 0 ? placementPerformance2.revenuePerOpportunity : d7, (32768 & i8) != 0 ? placementPerformance2.revenuePerShow : d8, (65536 & i8) != 0 ? placementPerformance2.performanceScore : d9, (131072 & i8) != 0 ? placementPerformance2.trend : str2, (i8 & 262144) != 0 ? placementPerformance2.recommendation : str3);
    }

    private final String generateRecommendation(double d, double d2) {
        return (d < 80.0d || d2 < 0.7d) ? (d < 60.0d || d2 < 0.5d) ? d >= 40.0d ? "IMPROVE" : d2 < 0.2d ? "DECREASE" : "REVIEW" : "OPTIMIZE" : "MAINTAIN";
    }

    @NotNull
    public final PlacementPerformance calculateMetrics() {
        int i = this.totalOpportunities;
        double d = 0.0d;
        double d2 = i > 0 ? ((double) this.adRequests) / ((double) i) : 0.0d;
        int i2 = this.adRequests;
        double d3 = i2 > 0 ? ((double) this.adLoads) / ((double) i2) : 0.0d;
        int i3 = this.adLoads;
        double d4 = i3 > 0 ? ((double) this.adShows) / ((double) i3) : 0.0d;
        int i4 = this.adShows;
        double d5 = i4 > 0 ? ((double) this.adClicks) / ((double) i4) : 0.0d;
        if (i > 0) {
            d = ((double) i4) / ((double) i);
        }
        double d6 = d;
        double calculatePerformanceScore = calculatePerformanceScore(d6, d5, this.averageLoadTime);
        return copy$default(this, (String) null, 0, 0, 0, 0, 0, 0, 0.0d, System.currentTimeMillis(), d2, d3, d4, d5, d6, 0.0d, 0.0d, calculatePerformanceScore, (String) null, generateRecommendation(calculatePerformanceScore, d6), 180479, (Object) null);
    }

    @NotNull
    public final String component1() {
        return this.placementId;
    }

    public final double component10() {
        return this.opportunityRate;
    }

    public final double component11() {
        return this.loadSuccessRate;
    }

    public final double component12() {
        return this.showSuccessRate;
    }

    public final double component13() {
        return this.clickThroughRate;
    }

    public final double component14() {
        return this.overallSuccessRate;
    }

    public final double component15() {
        return this.revenuePerOpportunity;
    }

    public final double component16() {
        return this.revenuePerShow;
    }

    public final double component17() {
        return this.performanceScore;
    }

    @NotNull
    public final String component18() {
        return this.trend;
    }

    @NotNull
    public final String component19() {
        return this.recommendation;
    }

    public final int component2() {
        return this.totalOpportunities;
    }

    public final int component3() {
        return this.adRequests;
    }

    public final int component4() {
        return this.adLoads;
    }

    public final int component5() {
        return this.adShows;
    }

    public final int component6() {
        return this.adClicks;
    }

    public final int component7() {
        return this.adFailures;
    }

    public final double component8() {
        return this.averageLoadTime;
    }

    public final long component9() {
        return this.lastUpdated;
    }

    @NotNull
    public final PlacementPerformance copy(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, double d, long j, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, @NotNull String str2, @NotNull String str3) {
        String str4 = str;
        C8255OooO0o0.OooOOO0(str4, d9.j);
        C8255OooO0o0.OooOOO0(str2, "trend");
        C8255OooO0o0.OooOOO0(str3, NotificationCompat.CATEGORY_RECOMMENDATION);
        return new PlacementPerformance(str4, i, i2, i3, i4, i5, i6, d, j, d2, d3, d4, d5, d6, d7, d8, d9, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlacementPerformance)) {
            return false;
        }
        PlacementPerformance placementPerformance = (PlacementPerformance) obj;
        return C8255OooO0o0.OooO0o(this.placementId, placementPerformance.placementId) && this.totalOpportunities == placementPerformance.totalOpportunities && this.adRequests == placementPerformance.adRequests && this.adLoads == placementPerformance.adLoads && this.adShows == placementPerformance.adShows && this.adClicks == placementPerformance.adClicks && this.adFailures == placementPerformance.adFailures && Double.compare(this.averageLoadTime, placementPerformance.averageLoadTime) == 0 && this.lastUpdated == placementPerformance.lastUpdated && Double.compare(this.opportunityRate, placementPerformance.opportunityRate) == 0 && Double.compare(this.loadSuccessRate, placementPerformance.loadSuccessRate) == 0 && Double.compare(this.showSuccessRate, placementPerformance.showSuccessRate) == 0 && Double.compare(this.clickThroughRate, placementPerformance.clickThroughRate) == 0 && Double.compare(this.overallSuccessRate, placementPerformance.overallSuccessRate) == 0 && Double.compare(this.revenuePerOpportunity, placementPerformance.revenuePerOpportunity) == 0 && Double.compare(this.revenuePerShow, placementPerformance.revenuePerShow) == 0 && Double.compare(this.performanceScore, placementPerformance.performanceScore) == 0 && C8255OooO0o0.OooO0o(this.trend, placementPerformance.trend) && C8255OooO0o0.OooO0o(this.recommendation, placementPerformance.recommendation);
    }

    public final int getAdClicks() {
        return this.adClicks;
    }

    public final int getAdFailures() {
        return this.adFailures;
    }

    public final int getAdLoads() {
        return this.adLoads;
    }

    public final int getAdRequests() {
        return this.adRequests;
    }

    public final int getAdShows() {
        return this.adShows;
    }

    public final double getAverageLoadTime() {
        return this.averageLoadTime;
    }

    public final double getClickThroughRate() {
        return this.clickThroughRate;
    }

    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    public final double getLoadSuccessRate() {
        return this.loadSuccessRate;
    }

    public final double getOpportunityRate() {
        return this.opportunityRate;
    }

    public final double getOverallSuccessRate() {
        return this.overallSuccessRate;
    }

    public final double getPerformanceScore() {
        return this.performanceScore;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final String getRecommendation() {
        return this.recommendation;
    }

    public final double getRevenuePerOpportunity() {
        return this.revenuePerOpportunity;
    }

    public final double getRevenuePerShow() {
        return this.revenuePerShow;
    }

    public final double getShowSuccessRate() {
        return this.showSuccessRate;
    }

    public final int getTotalOpportunities() {
        return this.totalOpportunities;
    }

    @NotNull
    public final String getTrend() {
        return this.trend;
    }

    public int hashCode() {
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r((Double.hashCode(this.averageLoadTime) + C0810OooO0o.Wja3o2vx62(this.adFailures, C0810OooO0o.Wja3o2vx62(this.adClicks, C0810OooO0o.Wja3o2vx62(this.adShows, C0810OooO0o.Wja3o2vx62(this.adLoads, C0810OooO0o.Wja3o2vx62(this.adRequests, C0810OooO0o.Wja3o2vx62(this.totalOpportunities, this.placementId.hashCode() * 31, 31), 31), 31), 31), 31), 31)) * 31, 31, this.lastUpdated);
        int hashCode = Double.hashCode(this.loadSuccessRate);
        int hashCode2 = Double.hashCode(this.showSuccessRate);
        int hashCode3 = Double.hashCode(this.clickThroughRate);
        int hashCode4 = Double.hashCode(this.overallSuccessRate);
        int hashCode5 = Double.hashCode(this.revenuePerOpportunity);
        int hashCode6 = Double.hashCode(this.revenuePerShow);
        return this.recommendation.hashCode() + OooOOO0.HISPj7KHQ7((Double.hashCode(this.performanceScore) + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((Double.hashCode(this.opportunityRate) + DxDJysLV5r) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.trend);
    }

    @NotNull
    public String toString() {
        String str = this.placementId;
        int i = this.totalOpportunities;
        int i2 = this.adRequests;
        int i3 = this.adLoads;
        int i4 = this.adShows;
        int i5 = this.adClicks;
        int i6 = this.adFailures;
        double d = this.averageLoadTime;
        long j = this.lastUpdated;
        double d2 = this.opportunityRate;
        double d3 = this.loadSuccessRate;
        double d4 = this.showSuccessRate;
        double d5 = this.clickThroughRate;
        double d6 = this.overallSuccessRate;
        double d7 = this.revenuePerOpportunity;
        double d8 = this.revenuePerShow;
        double d9 = this.performanceScore;
        String str2 = this.trend;
        String str3 = this.recommendation;
        StringBuilder sb = new StringBuilder("PlacementPerformance(placementId=");
        sb.append(str);
        sb.append(", totalOpportunities=");
        sb.append(i);
        sb.append(", adRequests=");
        OooOOO0.OooOOOo(sb, i2, ", adLoads=", i3, ", adShows=");
        OooOOO0.OooOOOo(sb, i4, ", adClicks=", i5, ", adFailures=");
        sb.append(i6);
        sb.append(", averageLoadTime=");
        sb.append(d);
        OooOOO0.OooOOo(sb, ", lastUpdated=", j, ", opportunityRate=");
        sb.append(d2);
        sb.append(", loadSuccessRate=");
        sb.append(d3);
        sb.append(", showSuccessRate=");
        sb.append(d4);
        sb.append(", clickThroughRate=");
        sb.append(d5);
        sb.append(", overallSuccessRate=");
        sb.append(d6);
        sb.append(", revenuePerOpportunity=");
        sb.append(d7);
        sb.append(", revenuePerShow=");
        sb.append(d8);
        sb.append(", performanceScore=");
        sb.append(d9);
        sb.append(", trend=");
        return OooOOO0.OooO0Oo(sb, str2, ", recommendation=", str3, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PlacementPerformance(java.lang.String r30, int r31, int r32, int r33, int r34, int r35, int r36, double r37, long r39, double r41, double r43, double r45, double r47, double r49, double r51, double r53, double r55, java.lang.String r57, java.lang.String r58, int r59, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r60) {
        /*
            r29 = this;
            r0 = r59
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r31
        L_0x000b:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r32
        L_0x0013:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r33
        L_0x001b:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r34
        L_0x0023:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r35
        L_0x002b:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = r36
        L_0x0032:
            r7 = r0 & 128(0x80, float:1.794E-43)
            r8 = 0
            if (r7 == 0) goto L_0x003a
            r10 = r8
            goto L_0x003c
        L_0x003a:
            r10 = r37
        L_0x003c:
            r7 = r0 & 256(0x100, float:3.59E-43)
            if (r7 == 0) goto L_0x0045
            long r12 = java.lang.System.currentTimeMillis()
            goto L_0x0047
        L_0x0045:
            r12 = r39
        L_0x0047:
            r7 = r0 & 512(0x200, float:7.175E-43)
            if (r7 == 0) goto L_0x004d
            r14 = r8
            goto L_0x004f
        L_0x004d:
            r14 = r41
        L_0x004f:
            r7 = r0 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L_0x0056
            r16 = r8
            goto L_0x0058
        L_0x0056:
            r16 = r43
        L_0x0058:
            r7 = r0 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x005f
            r18 = r8
            goto L_0x0061
        L_0x005f:
            r18 = r45
        L_0x0061:
            r7 = r0 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L_0x0068
            r20 = r8
            goto L_0x006a
        L_0x0068:
            r20 = r47
        L_0x006a:
            r7 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r7 == 0) goto L_0x0071
            r22 = r8
            goto L_0x0073
        L_0x0071:
            r22 = r49
        L_0x0073:
            r7 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r7 == 0) goto L_0x007a
            r24 = r8
            goto L_0x007c
        L_0x007a:
            r24 = r51
        L_0x007c:
            r7 = 32768(0x8000, float:4.5918E-41)
            r7 = r7 & r0
            if (r7 == 0) goto L_0x0085
            r26 = r8
            goto L_0x0087
        L_0x0085:
            r26 = r53
        L_0x0087:
            r7 = 65536(0x10000, float:9.18355E-41)
            r7 = r7 & r0
            if (r7 == 0) goto L_0x008d
            goto L_0x008f
        L_0x008d:
            r8 = r55
        L_0x008f:
            r7 = 131072(0x20000, float:1.83671E-40)
            r7 = r7 & r0
            if (r7 == 0) goto L_0x0097
            java.lang.String r7 = "STABLE"
            goto L_0x0099
        L_0x0097:
            r7 = r57
        L_0x0099:
            r28 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r28
            if (r0 == 0) goto L_0x00a2
            java.lang.String r0 = "MAINTAIN"
            goto L_0x00a4
        L_0x00a2:
            r0 = r58
        L_0x00a4:
            r31 = r29
            r32 = r30
            r33 = r1
            r34 = r3
            r35 = r4
            r36 = r5
            r37 = r6
            r38 = r2
            r39 = r10
            r41 = r12
            r43 = r14
            r45 = r16
            r47 = r18
            r49 = r20
            r51 = r22
            r53 = r24
            r55 = r26
            r57 = r8
            r59 = r7
            r60 = r0
            r31.<init>(r32, r33, r34, r35, r36, r37, r38, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r60)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.PlacementPerformance.<init>(java.lang.String, int, int, int, int, int, int, double, long, double, double, double, double, double, double, double, double, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
