package oOOO0O0O.o0OOOOo;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: oOOO0O0O.o0OOOOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4025DxDJysLV5r extends WebViewClient {
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = C4024BsUTWEAMAI.o0000OO;
        renderProcessGoneDetail.didCrash();
        renderProcessGoneDetail.rendererPriorityAtExit();
        return true;
    }
}
