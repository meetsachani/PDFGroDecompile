package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.e$d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.e$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOOO implements OooO0O0 {
    public final String o0000OO;
    public final C6952OooOo0o o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    public final OooOOOO o0000OOo;
    public final Function0 o0000Oo;
    public final Function0 o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public final C8492OoooOOO o0000o0;

    public OooOOO(C6952OooOo0o oooOo0o, Integer num, Integer num2, String str, C8577R7N8DF4OVS r7n8df4ovs, Context context, OyIbF7L6XB oyIbF7L6XB, OooOOOO oooOOOO, e$d e_d, e$e e_e) {
        C8577R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        OooOOOO oooOOOO2 = oooOOOO;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOOO2, "externalLinkHandler");
        this.o0000OO0 = oooOo0o;
        this.o0000OO = str;
        this.o0000OOO = oyIbF7L6XB2;
        this.o0000OOo = oooOOOO2;
        this.o0000Oo0 = e_d;
        this.o0000Oo = e_e;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.o0000OoO = HISPj7KHQ7;
        HISPj7KHQ7.SJowARcXwM(r7n8df4ovs2, (C9869SJowARcXwM) null, (CoroutineStart) null, new o$a(this, context, num, num2, (C9872eyd3OXAZgV<? super o$a>) null), 3);
        this.o0000o0 = BsUTWEAMAI.OooO0oo(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB(HISPj7KHQ7, 4), r7n8df4ovs2, C8499OooooO0.HISPj7KHQ7(), (Object) null);
    }

    public final void destroy() {
        C7031OooOo0o oooOo0o = this.o0000OoO;
        OooOO0O oooOO0O = (OooOO0O) oooOo0o.getValue();
        if (oooOO0O != null) {
            oooOO0O.destroy();
        }
        oooOo0o.OooO0Oo((Object) null);
    }
}
