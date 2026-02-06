package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class OooO00o implements cWbN6pumKk {
    public final C8365OooOo0 o0000OO;
    public final Function0 o0000OO0;
    public final WebView o0000OOO;
    public final OyIbF7L6XB o0000OOo;
    public final C7028OooOOoo o0000Oo;
    public final C7028OooOOoo o0000Oo0;
    public final C8492OoooOOO o0000OoO;

    public OooO00o(q$c q_c, C8577R7N8DF4OVS r7n8df4ovs, OooOOOO oooOOOO, C7028OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "scope");
        C8255OooO0o0.OooOOO0(oooOOOO, "webView");
        C8255OooO0o0.OooOOO0(oooOOoo, "mraidJsCommands");
        this.o0000OO0 = q_c;
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = oooOOOO;
        this.o0000OOo = new OyIbF7L6XB(0, r7n8df4ovs);
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
        this.o0000Oo0 = Wja3o2vx62;
        this.o0000Oo = Wja3o2vx62;
        this.o0000OoO = BsUTWEAMAI.OooO0oo(new OyIbF7L6XB(oooOOoo, 0), r7n8df4ovs, C8499OooooO0.Wja3o2vx62(), (Object) null);
    }

    public final void destroy() {
        this.o0000OO0.invoke();
    }

    public final C8501OooooOo m() {
        return (C8492OoooOOO) this.o0000OOo.o0000OOo;
    }
}
