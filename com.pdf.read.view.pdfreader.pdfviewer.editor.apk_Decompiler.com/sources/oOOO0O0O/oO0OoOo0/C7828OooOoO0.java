package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOoO0  reason: case insensitive filesystem */
public final class C7828OooOoO0 extends C7847OoooOO0 {
    private boolean alreadyLogged;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7828OooOoO0(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
    }

    public final boolean alreadyMetered$vungle_ads_release() {
        return (getValueFirst() == null || getValueSecond() == null) ? false : true;
    }

    public final boolean isLogged() {
        return this.alreadyLogged;
    }

    public void markEnd() {
        if (getValueSecond() == null) {
            super.markEnd();
        }
    }

    public final void markLogged() {
        this.alreadyLogged = true;
    }

    public void markStart() {
        if (getValueFirst() == null) {
            super.markStart();
        }
    }
}
