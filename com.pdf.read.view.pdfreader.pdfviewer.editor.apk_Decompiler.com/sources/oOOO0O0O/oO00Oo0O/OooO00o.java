package oOOO0O0O.oO00oO0o;

import com.vungle.ads.LinkError;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0OoooO.OooOO0O;

public final class OooO00o implements R7N8DF4OVS {
    final /* synthetic */ String $deeplinkUrl;
    final /* synthetic */ NativeAdPresenter this$0;

    public OooO00o(String str, NativeAdPresenter nativeAdPresenter) {
        this.$deeplinkUrl = str;
        this.this$0 = nativeAdPresenter;
    }

    public void onDeeplinkClick(boolean z) {
        if (!z) {
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED;
            new LinkError(reason, "Fail to open " + this.$deeplinkUrl).setLogEntry$vungle_ads_release(this.this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        }
        C7449OooOo0 access$getAdvertisement$p = this.this$0.advertisement;
        List<String> tpatUrls$default = access$getAdvertisement$p != null ? C7449OooOo0.getTpatUrls$default(access$getAdvertisement$p, C7804OooO0Oo.DEEPLINK_CLICK, String.valueOf(z), (String) null, 4, (Object) null) : null;
        if (tpatUrls$default != null) {
            NativeAdPresenter nativeAdPresenter = this.this$0;
            for (String oooO0oO : tpatUrls$default) {
                OooOO0O.sendTpat$default(nativeAdPresenter.getTpatSender(), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.DEEPLINK_CLICK).withLogEntry(nativeAdPresenter.getLogEntry()).build(), false, 2, (Object) null);
            }
        }
    }
}
