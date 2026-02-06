package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.SJowARcXwM;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r extends WebView {
    public final OyIbF7L6XB o0000OO;
    public final SJowARcXwM o0000OO0;
    public final C8577R7N8DF4OVS o0000OOO = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final C7031OooOo0o o0000OOo = C8503Oooooo0.HISPj7KHQ7(new Wja3o2vx62(a.None, true));
    public final C8492OoooOOO o0000Oo;
    public final C8492OoooOOO o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(Context context, OyIbF7L6XB oyIbF7L6XB, SJowARcXwM sJowARcXwM) {
        super(context);
        OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(oyIbF7L6XB);
        this.o0000OO0 = sJowARcXwM;
        this.o0000OO = oyIbF7L6XB2;
        int i = C8374OooOooO.HISPj7KHQ7;
        setWebViewClient(oyIbF7L6XB2);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        setSaveEnabled(false);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        setBackgroundColor(0);
        this.o0000Oo0 = oyIbF7L6XB2.o0000o0;
        this.o0000Oo = oyIbF7L6XB2.o0000Oo;
    }

    public final void destroy() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        super.destroy();
    }

    @NotNull
    public final C8501OooooOo getOrientation$moloco_sdk_release() {
        return this.o0000OOo;
    }

    @NotNull
    public final C8501OooooOo getUnrecoverableError() {
        return this.o0000Oo0;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C6887OooO0oo.OooO0oo(this.o0000OOO, (CancellationException) null);
    }
}
