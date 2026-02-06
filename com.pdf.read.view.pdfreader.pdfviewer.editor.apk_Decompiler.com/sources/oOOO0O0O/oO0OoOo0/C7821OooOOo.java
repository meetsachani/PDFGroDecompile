package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOOo  reason: case insensitive filesystem */
public abstract class C7821OooOOo {
    @Nullable
    private String meta;
    @NotNull
    private Sdk$SDKMetric.SDKMetricType metricType;

    public C7821OooOOo(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
        this.metricType = sDKMetricType;
    }

    @Nullable
    public final String getMeta() {
        return this.meta;
    }

    @NotNull
    public final Sdk$SDKMetric.SDKMetricType getMetricType() {
        return this.metricType;
    }

    public abstract long getValue();

    public final void setMeta(@Nullable String str) {
        this.meta = str;
    }

    public final void setMetricType(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        C8255OooO0o0.OooOOO0(sDKMetricType, "<set-?>");
        this.metricType = sDKMetricType;
    }
}
