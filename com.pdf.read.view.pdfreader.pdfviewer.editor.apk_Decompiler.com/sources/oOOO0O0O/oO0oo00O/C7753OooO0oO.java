package oOOO0O0O.oO0OO00O;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO00O.OooO0oO  reason: case insensitive filesystem */
public final class C7753OooO0oO {
    @Nullable
    private String adSource;
    @Nullable
    private String creativeId;
    @Nullable
    private String eventId;
    @Nullable
    private String mediationName;
    @Nullable
    private String placementRefId;
    @Nullable
    private String vmVersion;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7753OooO0oO.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.vungle.ads.internal.util.LogEntry");
        C7753OooO0oO oooO0oO = (C7753OooO0oO) obj;
        return C8255OooO0o0.OooO0o(this.placementRefId, oooO0oO.placementRefId) && C8255OooO0o0.OooO0o(this.creativeId, oooO0oO.creativeId) && C8255OooO0o0.OooO0o(this.eventId, oooO0oO.eventId) && C8255OooO0o0.OooO0o(this.adSource, oooO0oO.adSource) && C8255OooO0o0.OooO0o(this.mediationName, oooO0oO.mediationName) && C8255OooO0o0.OooO0o(this.vmVersion, oooO0oO.vmVersion);
    }

    @Nullable
    public final String getAdSource$vungle_ads_release() {
        return this.adSource;
    }

    @Nullable
    public final String getCreativeId$vungle_ads_release() {
        return this.creativeId;
    }

    @Nullable
    public final String getEventId$vungle_ads_release() {
        return this.eventId;
    }

    @Nullable
    public final String getMediationName$vungle_ads_release() {
        return this.mediationName;
    }

    @Nullable
    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    @Nullable
    public final String getVmVersion$vungle_ads_release() {
        return this.vmVersion;
    }

    public int hashCode() {
        String str = this.placementRefId;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.creativeId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.eventId;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.adSource;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.mediationName;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.vmVersion;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setAdSource$vungle_ads_release(@Nullable String str) {
        this.adSource = str;
    }

    public final void setCreativeId$vungle_ads_release(@Nullable String str) {
        this.creativeId = str;
    }

    public final void setEventId$vungle_ads_release(@Nullable String str) {
        this.eventId = str;
    }

    public final void setMediationName$vungle_ads_release(@Nullable String str) {
        this.mediationName = str;
    }

    public final void setPlacementRefId$vungle_ads_release(@Nullable String str) {
        this.placementRefId = str;
    }

    public final void setVmVersion$vungle_ads_release(@Nullable String str) {
        this.vmVersion = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LogEntry(placementRefId=");
        sb.append(this.placementRefId);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", eventId=");
        sb.append(this.eventId);
        sb.append(", adSource=");
        sb.append(this.adSource);
        sb.append(", mediationName=");
        sb.append(this.mediationName);
        sb.append(", vmVersion=");
        return OooOOO0.OooO0OO(sb, this.vmVersion, ')');
    }
}
