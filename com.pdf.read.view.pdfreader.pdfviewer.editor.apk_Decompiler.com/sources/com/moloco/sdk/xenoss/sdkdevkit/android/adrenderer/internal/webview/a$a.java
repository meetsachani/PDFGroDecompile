package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$a extends Lambda implements Function1<Context, FrameLayout> {
    public final /* synthetic */ WebView a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(WebView webView) {
        super(1);
        this.a = webView;
    }

    @NotNull
    /* renamed from: a */
    public final FrameLayout invoke(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        FrameLayout frameLayout = new FrameLayout(context);
        WebView webView = this.a;
        webView.setBackgroundColor(0);
        webView.setVisibility(0);
        frameLayout.addView(webView, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }
}
