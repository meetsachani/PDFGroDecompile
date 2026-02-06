package oOOO0O0O.oO00oOo0;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.oO00oOo.C7532OyIbF7L6XB;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM extends WebViewRenderProcessClient {
    @Nullable
    private C7532OyIbF7L6XB errorHandler;

    public SJowARcXwM(@Nullable C7532OyIbF7L6XB oyIbF7L6XB) {
        this.errorHandler = oyIbF7L6XB;
    }

    public void onRenderProcessResponsive(@NotNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
        C8255OooO0o0.OooOOO0(webView, "webView");
    }

    public void onRenderProcessUnresponsive(@NotNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
        C8255OooO0o0.OooOOO0(webView, "webView");
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder sb = new StringBuilder("onRenderProcessUnresponsive(Title = ");
        sb.append(webView.getTitle());
        sb.append(", URL = ");
        sb.append(webView.getOriginalUrl());
        sb.append(", (webViewRenderProcess != null) = ");
        sb.append(webViewRenderProcess != null);
        oooO0oo.w("VungleWebClient", sb.toString());
        C7532OyIbF7L6XB oyIbF7L6XB = this.errorHandler;
        if (oyIbF7L6XB != null) {
            ((MRAIDPresenter) oyIbF7L6XB).onRenderProcessUnresponsive(webView, webViewRenderProcess);
        }
    }
}
