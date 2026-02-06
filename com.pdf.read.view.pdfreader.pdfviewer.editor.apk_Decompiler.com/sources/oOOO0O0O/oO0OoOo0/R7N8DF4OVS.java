package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.protos.Wja3o2vx62;
import java.util.concurrent.BlockingQueue;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;

public final class R7N8DF4OVS implements BsUTWEAMAI {
    final /* synthetic */ BlockingQueue<Wja3o2vx62> $currentSendingErrors;

    public R7N8DF4OVS(BlockingQueue<Wja3o2vx62> blockingQueue) {
        this.$currentSendingErrors = blockingQueue;
    }

    public void onFailure() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d("AnalyticsClient", "Failed to send " + this.$currentSendingErrors.size() + " errors");
        SJowARcXwM.INSTANCE.getErrors$vungle_ads_release().addAll(this.$currentSendingErrors);
    }

    public void onSuccess() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d("AnalyticsClient", "Sent " + this.$currentSendingErrors.size() + " errors");
    }
}
