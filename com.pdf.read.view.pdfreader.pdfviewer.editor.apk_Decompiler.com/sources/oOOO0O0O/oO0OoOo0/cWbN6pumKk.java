package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.R7N8DF4OVS;
import java.util.concurrent.BlockingQueue;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;

public final class cWbN6pumKk implements BsUTWEAMAI {
    final /* synthetic */ BlockingQueue<R7N8DF4OVS> $currentSendingMetrics;

    public cWbN6pumKk(BlockingQueue<R7N8DF4OVS> blockingQueue) {
        this.$currentSendingMetrics = blockingQueue;
    }

    public void onFailure() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d("AnalyticsClient", "Failed to send " + this.$currentSendingMetrics.size() + " metrics");
        SJowARcXwM.INSTANCE.getMetrics$vungle_ads_release().addAll(this.$currentSendingMetrics);
    }

    public void onSuccess() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d("AnalyticsClient", "Sent " + this.$currentSendingMetrics.size() + " metrics");
    }
}
