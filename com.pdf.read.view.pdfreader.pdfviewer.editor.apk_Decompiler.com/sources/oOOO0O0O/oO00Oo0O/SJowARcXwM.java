package oOOO0O0O.oO00oO0o;

import com.vungle.ads.LinkError;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0OoooO.OooOO0O;

public final class SJowARcXwM implements R7N8DF4OVS {
    final /* synthetic */ String $deeplinkUrl;
    final /* synthetic */ MRAIDPresenter this$0;

    public SJowARcXwM(String str, MRAIDPresenter mRAIDPresenter) {
        this.$deeplinkUrl = str;
        this.this$0 = mRAIDPresenter;
    }

    public void onDeeplinkClick(boolean z) {
        if (!z) {
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED;
            new LinkError(reason, "Fail to open " + this.$deeplinkUrl).setLogEntry$vungle_ads_release(this.this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        }
        List<String> tpatUrls$default = C7449OooOo0.getTpatUrls$default(this.this$0.advertisement, C7804OooO0Oo.DEEPLINK_CLICK, String.valueOf(z), (String) null, 4, (Object) null);
        if (tpatUrls$default != null) {
            MRAIDPresenter mRAIDPresenter = this.this$0;
            for (String oooO0oO : tpatUrls$default) {
                OooOO0O.sendTpat$default(mRAIDPresenter.getTpatSender(), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.DEEPLINK_CLICK).withLogEntry(mRAIDPresenter.getLogEntry()).build(), false, 2, (Object) null);
            }
        }
    }
}
