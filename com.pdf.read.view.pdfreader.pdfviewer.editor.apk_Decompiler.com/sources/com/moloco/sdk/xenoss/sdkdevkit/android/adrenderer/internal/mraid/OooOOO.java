package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class OooOOO implements OooO0O0 {
    public final C8577R7N8DF4OVS o0000OO;
    public final View o0000OO0;
    public o0ooOOo o0000OOO;
    public final C6931OooOO0o o0000OOo;
    public final C7031OooOo0o o0000Oo;
    public final C7031OooOo0o o0000Oo0;
    public final OooOO0O o0000OoO;
    public final C7031OooOo0o o0000o0;
    public final C7031OooOo0o o0000o0O;

    public OooOOO(WebView webView, Context context, C8577R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(context, "context");
        this.o0000OO0 = webView;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.o0000OO = new C8577R7N8DF4OVS(r7n8df4ovs.getCoroutineContext().plus(C8562OooO0oo.HISPj7KHQ7));
        C6931OooOO0o oooOO0o = new C6931OooOO0o(this, 0);
        this.o0000OOo = oooOO0o;
        webView.addOnLayoutChangeListener(oooOO0o);
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o0000Oo0 = HISPj7KHQ7;
        this.o0000Oo = HISPj7KHQ7;
        OooOO0O oooOO0O = new OooOO0O(context);
        this.o0000OoO = oooOO0O;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(new OooOOO0(oooOO0O));
        this.o0000o0 = HISPj7KHQ72;
        this.o0000o0O = HISPj7KHQ72;
    }

    public final void destroy() {
        o0ooOOo o0ooooo = this.o0000OOO;
        if (o0ooooo != null) {
            o0ooooo.Wja3o2vx62((CancellationException) null);
        }
        this.o0000OO0.removeOnLayoutChangeListener(this.o0000OOo);
    }
}
