package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooO  reason: case insensitive filesystem */
public final class C7843OoooO extends C7821OooOOo {
    @Nullable
    private Long value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7843OoooO(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
    }

    public final void addValue(long j) {
        Long l = this.value;
        this.value = Long.valueOf((l != null ? l.longValue() : 0) + j);
    }

    @Nullable
    /* renamed from: getValue  reason: collision with other method in class */
    public final Long m4421getValue() {
        return this.value;
    }

    public final void markTime() {
        this.value = Long.valueOf(System.currentTimeMillis());
    }

    public final void setValue(@Nullable Long l) {
        this.value = l;
    }

    public long getValue() {
        Long l = this.value;
        if (l != null) {
            return l.longValue();
        }
        return 0;
    }
}
