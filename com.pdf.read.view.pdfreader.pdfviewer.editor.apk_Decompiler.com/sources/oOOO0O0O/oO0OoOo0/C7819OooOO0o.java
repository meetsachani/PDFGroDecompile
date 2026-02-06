package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOO0o  reason: case insensitive filesystem */
public abstract class C7819OooOO0o extends C7821OooOOo {
    @Nullable
    private Long valueFirst;
    @Nullable
    private Long valueSecond;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7819OooOO0o(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
    }

    @Nullable
    public final Long getValueFirst() {
        return this.valueFirst;
    }

    @Nullable
    public final Long getValueSecond() {
        return this.valueSecond;
    }

    public final void setValueFirst(@Nullable Long l) {
        this.valueFirst = l;
    }

    public final void setValueSecond(@Nullable Long l) {
        this.valueSecond = l;
    }
}
