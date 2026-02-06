package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import android.content.Context;
import android.content.res.Resources;
import com.ironsource.d9;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.C6889OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class R7N8DF4OVS implements OooO00o, OooO0O0 {
    public final Context o0000OO;
    public final Wja3o2vx62 o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    public final OooOOOO o0000OOo;
    public final C8577R7N8DF4OVS o0000Oo;
    public final boolean o0000Oo0;
    public final OyIbF7L6XB o0000OoO;
    public final C7028OooOOoo o0000o;
    public com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS o0000o0;
    public final C6889OooOOOo o0000o0O;
    public final C7028OooOOoo o0000o0o;
    public final boolean o0000oO0;
    public OooOO0O o0000oOO;
    public final C7031OooOo0o o0000oOo;
    public final C7031OooOo0o o0000oo0;

    /* JADX WARNING: type inference failed for: r5v5, types: [com.moloco.sdk.internal.publisher.OooOOOo, java.lang.Object] */
    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, int i, Context context, OyIbF7L6XB oyIbF7L6XB, OooOOOO oooOOOO, boolean z) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "companion");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        this.o0000OO0 = wja3o2vx62;
        this.o0000OO = context;
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OOo = oooOOOO;
        this.o0000Oo0 = z;
        int i2 = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000Oo = HISPj7KHQ7;
        this.o0000OoO = new OyIbF7L6XB(i, HISPj7KHQ7);
        long eyd3OXAZgV = eyd3OXAZgV.Zero;
        this.o0000o0 = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS(((float) ((int) eyd3OXAZgV.R7N8DF4OVS(eyd3OXAZgV))) / Resources.getSystem().getDisplayMetrics().density, ((float) ((int) eyd3OXAZgV.cWbN6pumKk(eyd3OXAZgV))) / Resources.getSystem().getDisplayMetrics().density);
        List list = wja3o2vx62.BsUTWEAMAI;
        List list2 = wja3o2vx62.R7N8DF4OVS;
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        C6940OooO0oo HISPj7KHQ72 = OooO.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(HISPj7KHQ72, "vastTracker");
        ? obj = new Object();
        obj.HISPj7KHQ7 = oyIbF7L6XB;
        obj.Wja3o2vx62 = list;
        obj.eyd3OXAZgV = list2;
        obj.DxDJysLV5r = sJowARcXwM;
        obj.BsUTWEAMAI = HISPj7KHQ72;
        this.o0000o0O = obj;
        boolean z2 = false;
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
        this.o0000o0o = Wja3o2vx62;
        this.o0000o = Wja3o2vx62;
        this.o0000oO0 = wja3o2vx62.DxDJysLV5r != null ? true : z2;
        OooOO0O oooOO0O = this.o0000oOO;
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7(oooOO0O != null ? oooOO0O.o0000OO0 : null);
        this.o0000oOo = HISPj7KHQ73;
        this.o0000oo0 = HISPj7KHQ73;
        HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$a(this, (C9872eyd3OXAZgV<? super c$a>) null), 3);
    }

    public final void DxDJysLV5r(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, d9.h.L);
        String str = this.o0000OO0.DxDJysLV5r;
        if (str != null) {
            this.o0000o0O.Wja3o2vx62(r7n8df4ovs);
            ((C6920OooOOOo) this.o0000OOo).HISPj7KHQ7(str);
            eyd3OXAZgV(HISPj7KHQ7.HISPj7KHQ7);
        }
    }

    public final void HISPj7KHQ7(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV eyd3oxazgv) {
        C6889OooOOOo oooOOOo = this.o0000o0O;
        oooOOOo.getClass();
        ((cWbN6pumKk) oooOOOo.DxDJysLV5r).HISPj7KHQ7(eyd3oxazgv);
    }

    public final void Wja3o2vx62(a$a$c$a a_a_c_a) {
        C8255OooO0o0.OooOOO0(a_a_c_a, "buttonType");
        C6889OooOOOo oooOOOo = this.o0000o0O;
        oooOOOo.getClass();
        ((cWbN6pumKk) oooOOOo.DxDJysLV5r).Wja3o2vx62(a_a_c_a);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000Oo, (CancellationException) null);
        OooOO0O oooOO0O = this.o0000oOO;
        if (oooOO0O != null) {
            oooOO0O.destroy();
        }
        this.o0000oOO = null;
        this.o0000oOo.OooO0Oo((Object) null);
    }

    public final o0ooOOo eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        return HISPj7KHQ7.SJowARcXwM(this.o0000Oo, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$b(this, bsUTWEAMAI, (C9872eyd3OXAZgV<? super c$b>) null), 3);
    }

    public final C8501OooooOo m() {
        return (C8492OoooOOO) this.o0000OoO.o0000OOo;
    }

    public final void reset() {
        this.o0000OoO.reset();
    }
}
