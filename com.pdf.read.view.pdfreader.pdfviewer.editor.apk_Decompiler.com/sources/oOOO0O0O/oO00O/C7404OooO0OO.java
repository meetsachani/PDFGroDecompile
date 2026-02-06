package oOOO0O0O.oO00o;

import com.vungle.ads.internal.downloader.AssetDownloader;
import oOOO0O0O.oOo00oO0.C9893OooO00o;

/* renamed from: oOOO0O0O.oO00o.OooO0OO  reason: case insensitive filesystem */
public final class C7404OooO0OO extends C9893OooO00o {
    final /* synthetic */ C7407OyIbF7L6XB $downloadListener;
    final /* synthetic */ C7405OooO0Oo $downloadRequest;
    final /* synthetic */ AssetDownloader this$0;

    public C7404OooO0OO(AssetDownloader assetDownloader, C7405OooO0Oo oooO0Oo, C7407OyIbF7L6XB oyIbF7L6XB) {
        this.this$0 = assetDownloader;
        this.$downloadRequest = oooO0Oo;
        this.$downloadListener = oyIbF7L6XB;
    }

    public int getPriority() {
        return this.$downloadRequest.getPriority();
    }

    public void run() {
        this.this$0.launchRequest(this.$downloadRequest, this.$downloadListener);
    }
}
