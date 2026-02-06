package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class DebugReport {
    @NotNull
    private final List<AdDebugInfo> adEvents;
    @NotNull
    private final List<String> additionalLogs;
    @NotNull
    private final DeviceInfo deviceInfo;
    private final long generatedAt;
    @Nullable
    private final PlacementAnalyticsData placementAnalytics;
    @NotNull
    private final SessionInfo sessionInfo;

    public DebugReport(long j, @NotNull DeviceInfo deviceInfo2, @NotNull List<AdDebugInfo> list, @NotNull SessionInfo sessionInfo2, @NotNull List<String> list2, @Nullable PlacementAnalyticsData placementAnalyticsData) {
        C8255OooO0o0.OooOOO0(deviceInfo2, "deviceInfo");
        C8255OooO0o0.OooOOO0(list, "adEvents");
        C8255OooO0o0.OooOOO0(sessionInfo2, "sessionInfo");
        C8255OooO0o0.OooOOO0(list2, "additionalLogs");
        this.generatedAt = j;
        this.deviceInfo = deviceInfo2;
        this.adEvents = list;
        this.sessionInfo = sessionInfo2;
        this.additionalLogs = list2;
        this.placementAnalytics = placementAnalyticsData;
    }

    public static /* synthetic */ DebugReport copy$default(DebugReport debugReport, long j, DeviceInfo deviceInfo2, List list, SessionInfo sessionInfo2, List list2, PlacementAnalyticsData placementAnalyticsData, int i, Object obj) {
        DebugReport debugReport2 = debugReport;
        return debugReport.copy((i & 1) != 0 ? debugReport2.generatedAt : j, (i & 2) != 0 ? debugReport2.deviceInfo : deviceInfo2, (i & 4) != 0 ? debugReport2.adEvents : list, (i & 8) != 0 ? debugReport2.sessionInfo : sessionInfo2, (i & 16) != 0 ? debugReport2.additionalLogs : list2, (i & 32) != 0 ? debugReport2.placementAnalytics : placementAnalyticsData);
    }

    public final long component1() {
        return this.generatedAt;
    }

    @NotNull
    public final DeviceInfo component2() {
        return this.deviceInfo;
    }

    @NotNull
    public final List<AdDebugInfo> component3() {
        return this.adEvents;
    }

    @NotNull
    public final SessionInfo component4() {
        return this.sessionInfo;
    }

    @NotNull
    public final List<String> component5() {
        return this.additionalLogs;
    }

    @Nullable
    public final PlacementAnalyticsData component6() {
        return this.placementAnalytics;
    }

    @NotNull
    public final DebugReport copy(long j, @NotNull DeviceInfo deviceInfo2, @NotNull List<AdDebugInfo> list, @NotNull SessionInfo sessionInfo2, @NotNull List<String> list2, @Nullable PlacementAnalyticsData placementAnalyticsData) {
        C8255OooO0o0.OooOOO0(deviceInfo2, "deviceInfo");
        C8255OooO0o0.OooOOO0(list, "adEvents");
        C8255OooO0o0.OooOOO0(sessionInfo2, "sessionInfo");
        C8255OooO0o0.OooOOO0(list2, "additionalLogs");
        return new DebugReport(j, deviceInfo2, list, sessionInfo2, list2, placementAnalyticsData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugReport)) {
            return false;
        }
        DebugReport debugReport = (DebugReport) obj;
        return this.generatedAt == debugReport.generatedAt && C8255OooO0o0.OooO0o(this.deviceInfo, debugReport.deviceInfo) && C8255OooO0o0.OooO0o(this.adEvents, debugReport.adEvents) && C8255OooO0o0.OooO0o(this.sessionInfo, debugReport.sessionInfo) && C8255OooO0o0.OooO0o(this.additionalLogs, debugReport.additionalLogs) && C8255OooO0o0.OooO0o(this.placementAnalytics, debugReport.placementAnalytics);
    }

    @NotNull
    public final List<AdDebugInfo> getAdEvents() {
        return this.adEvents;
    }

    @NotNull
    public final List<String> getAdditionalLogs() {
        return this.additionalLogs;
    }

    @NotNull
    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final long getGeneratedAt() {
        return this.generatedAt;
    }

    @Nullable
    public final PlacementAnalyticsData getPlacementAnalytics() {
        return this.placementAnalytics;
    }

    @NotNull
    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public int hashCode() {
        int BsUTWEAMAI = C0810OooO0o.BsUTWEAMAI((this.sessionInfo.hashCode() + C0810OooO0o.BsUTWEAMAI((this.deviceInfo.hashCode() + (Long.hashCode(this.generatedAt) * 31)) * 31, 31, this.adEvents)) * 31, 31, this.additionalLogs);
        PlacementAnalyticsData placementAnalyticsData = this.placementAnalytics;
        return BsUTWEAMAI + (placementAnalyticsData == null ? 0 : placementAnalyticsData.hashCode());
    }

    @NotNull
    public String toString() {
        long j = this.generatedAt;
        DeviceInfo deviceInfo2 = this.deviceInfo;
        List<AdDebugInfo> list = this.adEvents;
        SessionInfo sessionInfo2 = this.sessionInfo;
        List<String> list2 = this.additionalLogs;
        PlacementAnalyticsData placementAnalyticsData = this.placementAnalytics;
        return "DebugReport(generatedAt=" + j + ", deviceInfo=" + deviceInfo2 + ", adEvents=" + list + ", sessionInfo=" + sessionInfo2 + ", additionalLogs=" + list2 + ", placementAnalytics=" + placementAnalyticsData + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DebugReport(long j, DeviceInfo deviceInfo2, List list, SessionInfo sessionInfo2, List list2, PlacementAnalyticsData placementAnalyticsData, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? System.currentTimeMillis() : j, deviceInfo2, (i & 4) != 0 ? EmptyList.INSTANCE : list, sessionInfo2, (i & 16) != 0 ? EmptyList.INSTANCE : list2, (i & 32) != 0 ? null : placementAnalyticsData);
    }
}
