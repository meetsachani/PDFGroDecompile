package oOOO0O0O.oOo00o0o;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOo00o0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9884DxDJysLV5r implements SJowARcXwM {
    final /* synthetic */ BaseAdLoader this$0;

    public C9884DxDJysLV5r(BaseAdLoader baseAdLoader) {
        this.this$0 = baseAdLoader;
    }

    public void onDownloadResult(int i) {
        if (i == 10 || i == 13) {
            if (i == 10) {
                SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, Sdk$SDKMetric.SDKMetricType.MRAID_DOWNLOAD_JS_RETRY_SUCCESS, 0, this.this$0.getLogEntry$vungle_ads_release(), (String) null, 10, (Object) null);
            }
            this.this$0.downloadAssets();
            return;
        }
        C9885HISPj7KHQ7 access$getAdLoaderCallback$p = this.this$0.adLoaderCallback;
        if (access$getAdLoaderCallback$p != null) {
            access$getAdLoaderCallback$p.onFailure(new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Failed to download mraid.js."));
        }
    }
}
