package oOOO0O0O.oO0OoooO;

import com.vungle.ads.UserAgentError;
import com.vungle.ads.internal.network.VungleApiClient;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooOOo  reason: case insensitive filesystem */
public final class C8048OooOOo implements C1505Wja3o2vx62 {
    final /* synthetic */ C7847OoooOO0 $uaMetric;
    final /* synthetic */ VungleApiClient this$0;

    public C8048OooOOo(C7847OoooOO0 ooooOO0, VungleApiClient vungleApiClient) {
        this.$uaMetric = ooooOO0;
        this.this$0 = vungleApiClient;
    }

    public void accept(@Nullable String str) {
        if (str == null) {
            OooO.Companion.e("VungleApiClient", "Cannot Get UserAgent. Setting Default Device UserAgent");
            new UserAgentError().logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        this.$uaMetric.markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.$uaMetric, (C7753OooO0oO) null, (String) null, 6, (Object) null);
        this.this$0.uaString = str;
    }
}
