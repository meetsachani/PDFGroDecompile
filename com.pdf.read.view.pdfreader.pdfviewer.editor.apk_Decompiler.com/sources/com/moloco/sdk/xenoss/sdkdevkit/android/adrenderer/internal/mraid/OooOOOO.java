package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6916OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import org.jetbrains.annotations.NotNull;

public final class OooOOOO extends C6916OooO0o0 {
    public final C6932OooOOOo o0000OO;
    public final C8492OoooOOO o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOOO(Context context, eyd3OXAZgV eyd3oxazgv) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        WebView.setWebContentsDebuggingEnabled(false);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setScrollContainer(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        setVisibility(8);
        C6932OooOOOo oooOOOo = new C6932OooOOOo(context, eyd3oxazgv);
        setWebViewClient(oooOOOo);
        this.o0000OO = oooOOOo;
        this.o0000OOO = oooOOOo.o0000Oo;
    }

    public final void destroy() {
        super.destroy();
        setWebViewClient(new WebViewClientCompat());
    }

    @NotNull
    public final C8501OooooOo getUnrecoverableError() {
        return this.o0000OOO;
    }
}
