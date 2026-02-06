package com.moloco.sdk.acm;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class OyIbF7L6XB {
    @Nullable
    private final String postAnalyticsUrl;
    @Nullable
    private final Long requestPeriodSeconds;

    public OyIbF7L6XB(String str, Long l) {
        this.postAnalyticsUrl = str;
        this.requestPeriodSeconds = l;
    }

    public final String HISPj7KHQ7() {
        return this.postAnalyticsUrl;
    }

    public final Long Wja3o2vx62() {
        return this.requestPeriodSeconds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.postAnalyticsUrl, oyIbF7L6XB.postAnalyticsUrl) && C8255OooO0o0.OooO0o(this.requestPeriodSeconds, oyIbF7L6XB.requestPeriodSeconds);
    }

    public final int hashCode() {
        String str = this.postAnalyticsUrl;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.requestPeriodSeconds;
        if (l != null) {
            i = l.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "UpdateConfig(postAnalyticsUrl=" + this.postAnalyticsUrl + ", requestPeriodSeconds=" + this.requestPeriodSeconds + ')';
    }
}
