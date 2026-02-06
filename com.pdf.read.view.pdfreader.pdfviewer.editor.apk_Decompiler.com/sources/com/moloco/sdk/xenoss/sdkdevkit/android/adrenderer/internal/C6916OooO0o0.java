package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0o0  reason: case insensitive filesystem */
public abstract class C6916OooO0o0 extends WebView {
    public final Wja3o2vx62 o0000OO0 = new Object();

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.Wja3o2vx62] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6916OooO0o0(Context context) {
        super(context.getApplicationContext());
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public void destroy() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        super.destroy();
    }

    @NotNull
    public final Wja3o2vx62 getHtmlCssFixer() {
        return this.o0000OO0;
    }
}
