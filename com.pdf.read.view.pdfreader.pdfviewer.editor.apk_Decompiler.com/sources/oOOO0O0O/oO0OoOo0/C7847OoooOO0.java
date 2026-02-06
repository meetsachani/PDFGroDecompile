package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooOO0  reason: case insensitive filesystem */
public class C7847OoooOO0 extends C7819OooOO0o {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7847OoooOO0(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
    }

    private final long calculateIntervalDuration() {
        long currentTime = getCurrentTime();
        Long valueSecond = getValueSecond();
        long longValue = valueSecond != null ? valueSecond.longValue() : currentTime;
        Long valueFirst = getValueFirst();
        if (valueFirst != null) {
            currentTime = valueFirst.longValue();
        }
        return (longValue - currentTime) / ((long) 1000000);
    }

    private final long getCurrentTime() {
        return System.nanoTime();
    }

    public long getValue() {
        return calculateIntervalDuration();
    }

    public void markEnd() {
        setValueSecond(Long.valueOf(getCurrentTime()));
    }

    public void markStart() {
        setValueFirst(Long.valueOf(getCurrentTime()));
    }
}
