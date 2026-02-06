package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO00oO0.o000000;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8057Wja3o2vx62;
import oOOO0O0O.oO0OoooO.OooO0o;
import org.jetbrains.annotations.Nullable;

public final class OooO0OO implements C8057Wja3o2vx62 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<Boolean, Unit> $onComplete;

    public OooO0OO(Function1<? super Boolean, Unit> function1, Context context) {
        this.$onComplete = function1;
        this.$context = context;
    }

    public void onFailure(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable Throwable th) {
        StringBuilder sb = new StringBuilder("Error while fetching config: ");
        sb.append(th != null ? th.getMessage() : null);
        new NetworkUnreachable(sb.toString()).logErrorNoReturnValue$vungle_ads_release();
        this.$onComplete.invoke(Boolean.FALSE);
    }

    public void onResponse(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable OooO0o oooO0o) {
        if (oooO0o == null || !oooO0o.isSuccessful() || oooO0o.body() == null) {
            StringBuilder sb = new StringBuilder("config API: ");
            sb.append(oooO0o != null ? Integer.valueOf(oooO0o.code()) : null);
            new APIFailedStatusCodeError(sb.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.$onComplete.invoke(Boolean.FALSE);
            return;
        }
        ConfigManager.INSTANCE.initWithConfig$vungle_ads_release(this.$context, (o000000) oooO0o.body(), false, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT));
        this.$onComplete.invoke(Boolean.TRUE);
    }
}
