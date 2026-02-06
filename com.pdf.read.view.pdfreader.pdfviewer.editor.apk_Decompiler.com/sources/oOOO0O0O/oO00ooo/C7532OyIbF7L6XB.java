package oOOO0O0O.oO00oOo;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oOo.OyIbF7L6XB  reason: case insensitive filesystem */
public interface C7532OyIbF7L6XB {
    void onReceivedError(@NotNull String str, boolean z);

    void onRenderProcessUnresponsive(@Nullable WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess);

    boolean onWebRenderingProcessGone(@Nullable WebView webView, @Nullable Boolean bool);
}
