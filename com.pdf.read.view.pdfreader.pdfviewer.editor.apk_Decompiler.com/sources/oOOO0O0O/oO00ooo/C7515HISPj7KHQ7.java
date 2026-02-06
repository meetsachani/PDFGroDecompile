package oOOO0O0O.oO00oOO;

import com.vungle.ads.internal.protos.HISPj7KHQ7;
import com.vungle.ads.internal.protos.R7N8DF4OVS;
import com.vungle.ads.internal.protos.Sdk$MetricBatch;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;

/* renamed from: oOOO0O0O.oO00oOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7515HISPj7KHQ7 extends C6135Oooo0O0 implements C7516Wja3o2vx62 {
    public /* synthetic */ C7515HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        this();
    }

    public C7515HISPj7KHQ7 addAllMetrics(Iterable<? extends Sdk$SDKMetric> iterable) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).addAllMetrics(iterable);
        return this;
    }

    public C7515HISPj7KHQ7 addMetrics(Sdk$SDKMetric sdk$SDKMetric) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).addMetrics(sdk$SDKMetric);
        return this;
    }

    public C7515HISPj7KHQ7 clearMetrics() {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).clearMetrics();
        return this;
    }

    public Sdk$SDKMetric getMetrics(int i) {
        return ((Sdk$MetricBatch) this.instance).getMetrics(i);
    }

    public int getMetricsCount() {
        return ((Sdk$MetricBatch) this.instance).getMetricsCount();
    }

    public List<Sdk$SDKMetric> getMetricsList() {
        return Collections.unmodifiableList(((Sdk$MetricBatch) this.instance).getMetricsList());
    }

    public C7515HISPj7KHQ7 removeMetrics(int i) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).removeMetrics(i);
        return this;
    }

    public C7515HISPj7KHQ7 setMetrics(int i, Sdk$SDKMetric sdk$SDKMetric) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).setMetrics(i, sdk$SDKMetric);
        return this;
    }

    private C7515HISPj7KHQ7() {
        super(Sdk$MetricBatch.DEFAULT_INSTANCE);
    }

    public C7515HISPj7KHQ7 addMetrics(int i, Sdk$SDKMetric sdk$SDKMetric) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).addMetrics(i, sdk$SDKMetric);
        return this;
    }

    public C7515HISPj7KHQ7 setMetrics(int i, R7N8DF4OVS r7n8df4ovs) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).setMetrics(i, (Sdk$SDKMetric) r7n8df4ovs.build());
        return this;
    }

    public C7515HISPj7KHQ7 addMetrics(R7N8DF4OVS r7n8df4ovs) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).addMetrics((Sdk$SDKMetric) r7n8df4ovs.build());
        return this;
    }

    public C7515HISPj7KHQ7 addMetrics(int i, R7N8DF4OVS r7n8df4ovs) {
        copyOnWrite();
        ((Sdk$MetricBatch) this.instance).addMetrics(i, (Sdk$SDKMetric) r7n8df4ovs.build());
        return this;
    }
}
