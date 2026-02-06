package oOOO0O0O.oOo00o0o;

import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO000O0O.OooOO0O;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.SJowARcXwM;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8057Wja3o2vx62;
import oOOO0O0O.oO0OoooO.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00o0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9886R7N8DF4OVS implements C8057Wja3o2vx62 {
    final /* synthetic */ o0000O00 $placement;
    final /* synthetic */ C9888cWbN6pumKk this$0;

    public C9886R7N8DF4OVS(C9888cWbN6pumKk cwbn6pumkk, o0000O00 o0000o00) {
        this.this$0 = cwbn6pumkk;
        this.$placement = o0000o00;
    }

    /* access modifiers changed from: private */
    /* renamed from: onFailure$lambda-1  reason: not valid java name */
    public static final void m4450onFailure$lambda1(C9888cWbN6pumKk cwbn6pumkk, Throwable th) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "this$0");
        cwbn6pumkk.onAdLoadFailed(cwbn6pumkk.retrofitToVungleError(th).setLogEntry$vungle_ads_release(cwbn6pumkk.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
    }

    /* access modifiers changed from: private */
    /* renamed from: onResponse$lambda-0  reason: not valid java name */
    public static final void m4451onResponse$lambda0(C9888cWbN6pumKk cwbn6pumkk, o0000O00 o0000o00, OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "this$0");
        C8255OooO0o0.OooOOO0(o0000o00, "$placement");
        if (cwbn6pumkk.getVungleApiClient().getRetryAfterHeaderValue(o0000o00.getReferenceId()) > 0) {
            cwbn6pumkk.onAdLoadFailed(new AdRetryError().setLogEntry$vungle_ads_release(cwbn6pumkk.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else if (oooO0o == null || oooO0o.isSuccessful()) {
            SJowARcXwM sJowARcXwM = null;
            C7449OooOo0 oooOo0 = oooO0o != null ? (C7449OooOo0) oooO0o.body() : null;
            if (oooOo0 != null) {
                sJowARcXwM = oooOo0.adUnit();
            }
            if (sJowARcXwM == null) {
                cwbn6pumkk.onAdLoadFailed(new AdResponseEmptyError("Ad response is empty").setLogEntry$vungle_ads_release(cwbn6pumkk.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            } else {
                cwbn6pumkk.handleAdMetaData$vungle_ads_release(oooOo0, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
            }
        } else {
            cwbn6pumkk.onAdLoadFailed(new APIFailedStatusCodeError("ads API: " + oooO0o.code()).setLogEntry$vungle_ads_release(cwbn6pumkk.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }
    }

    public void onFailure(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable Throwable th) {
        ((R7N8DF4OVS) this.this$0.getSdkExecutors()).getBackgroundExecutor().execute(new OooOO0O(10, this.this$0, th));
    }

    public void onResponse(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable OooO0o oooO0o) {
        ((R7N8DF4OVS) this.this$0.getSdkExecutors()).getBackgroundExecutor().execute(new C6610SJowARcXwM(this.this$0, 16, this.$placement, oooO0o));
    }
}
