package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$c extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    public final /* synthetic */ WebView a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$c(WebView webView) {
        super(1);
        this.a = webView;
    }

    @NotNull
    /* renamed from: a */
    public final C3019OooOo00 invoke(@NotNull C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new HISPj7KHQ7(this.a, 1);
    }
}
