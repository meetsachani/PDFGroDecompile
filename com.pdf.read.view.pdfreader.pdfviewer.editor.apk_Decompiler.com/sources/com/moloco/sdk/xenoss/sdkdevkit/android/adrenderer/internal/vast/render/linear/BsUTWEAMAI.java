package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import android.content.Context;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.service_locator.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7026OooOOo;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BsUTWEAMAI implements OyIbF7L6XB, OooO0O0 {
    public final OooOOO o000;
    public final boolean o0000OO;
    public final OyIbF7L6XB o0000OO0;
    public final boolean o0000OOO;
    public final OooOOOO o0000OOo;
    public final C7028OooOOoo o0000Oo;
    public final C8577R7N8DF4OVS o0000Oo0;
    public final C7028OooOOoo o0000OoO;
    public final C7031OooOo0o o0000o;
    public final String o0000o0;
    public final C7031OooOo0o o0000o0O;
    public final C7031OooOo0o o0000o0o;
    public final C8492OoooOOO o0000oO0;
    public final boolean o0000oOO;
    public final String o0000oOo;
    public final boolean o0000oo0;
    public final R7N8DF4OVS o0000ooO;
    public boolean o000O00;
    public final C7031OooOo0o o000O000;
    public int o000O00O;
    public final SJowARcXwM o000O0O;
    public final C7031OooOo0o o000O0o;
    public final cWbN6pumKk o000Oo0;
    public final C8492OoooOOO o000OoO;
    public final C7031OooOo0o o000Ooo;

    public BsUTWEAMAI(OyIbF7L6XB oyIbF7L6XB, boolean z, Boolean bool, int i, boolean z2, boolean z3, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB2, OooOOOO oooOOOO) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO oooOOOO2;
        OyIbF7L6XB oyIbF7L6XB3 = oyIbF7L6XB;
        Boolean bool2 = bool;
        OooOOOO oooOOOO3 = oooOOOO;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "linear");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOOO3, "externalLinkHandler");
        this.o0000OO0 = oyIbF7L6XB3;
        this.o0000OO = z2;
        this.o0000OOO = z3;
        this.o0000OOo = oooOOOO3;
        int i2 = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000Oo0 = HISPj7KHQ7;
        boolean z4 = false;
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
        this.o0000Oo = Wja3o2vx62;
        this.o0000OoO = Wja3o2vx62;
        String str = oyIbF7L6XB3.DxDJysLV5r;
        this.o0000o0 = str;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(Boolean.valueOf(z));
        this.o0000o0O = HISPj7KHQ72;
        this.o0000o0o = HISPj7KHQ72;
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7(new C6957OooOO0o(Long.valueOf((long) 0)));
        this.o0000o = HISPj7KHQ73;
        this.o0000oO0 = kotlinx.coroutines.flow.BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ73);
        boolean z5 = cWbN6pumKk.HISPj7KHQ7().Wja3o2vx62;
        this.o0000oOO = z5;
        if (!z5) {
            str = oyIbF7L6XB3.Wja3o2vx62.getAbsolutePath();
            C8255OooO0o0.OooOO0o(str, "linear.localMediaResource.absolutePath");
        }
        this.o0000oOo = str;
        this.o0000oo0 = oyIbF7L6XB3.BsUTWEAMAI != null ? true : z4;
        SJowARcXwM sJowARcXwM = oyIbF7L6XB3.cWbN6pumKk;
        this.o0000ooO = new R7N8DF4OVS(sJowARcXwM != null ? sJowARcXwM.BsUTWEAMAI : null, sJowARcXwM != null ? sJowARcXwM.R7N8DF4OVS : null);
        OooOOO oooOOO = r3;
        OooOOO oooOOO2 = new OooOOO(sJowARcXwM != null ? sJowARcXwM.HISPj7KHQ7 : null, sJowARcXwM != null ? Integer.valueOf(sJowARcXwM.Wja3o2vx62) : null, sJowARcXwM != null ? Integer.valueOf(sJowARcXwM.eyd3OXAZgV) : null, sJowARcXwM != null ? sJowARcXwM.DxDJysLV5r : null, HISPj7KHQ7, context, oyIbF7L6XB2, oooOOOO, new e$d(this), new e$e(this));
        this.o000 = oooOOO2;
        Boolean bool3 = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ74 = C8503Oooooo0.HISPj7KHQ7(bool3);
        this.o000O000 = HISPj7KHQ74;
        C8577R7N8DF4OVS r7n8df4ovs = HISPj7KHQ7;
        this.o000OoO = kotlinx.coroutines.flow.BsUTWEAMAI.OooO0oo(new C7026OooOOo(HISPj7KHQ74, oooOOO2.o0000o0, new e$c((C9872eyd3OXAZgV<? super e$c>) null)), r7n8df4ovs, C8499OooooO0.HISPj7KHQ7(), (Object) null);
        C7031OooOo0o HISPj7KHQ75 = C8503Oooooo0.HISPj7KHQ7(bool3);
        this.o000O0o = HISPj7KHQ75;
        this.o000Ooo = HISPj7KHQ75;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0O0 oooO0O0 = oyIbF7L6XB3.R7N8DF4OVS;
        C8255OooO0o0.OooOOO0(oooO0O0, "linearTracking");
        this.o000O0O = new SJowARcXwM(oyIbF7L6XB2, oooO0O0.HISPj7KHQ7, oooO0O0.Wja3o2vx62, oooO0O0.eyd3OXAZgV, oooO0O0.DxDJysLV5r, oooO0O0.BsUTWEAMAI, oooO0O0.R7N8DF4OVS, oooO0O0.cWbN6pumKk, oooO0O0.SJowARcXwM, oooO0O0.OyIbF7L6XB, oooO0O0.OooO00o, oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0Oo, oooO0O0.OooO0o0, oooO0O0.OooO0o);
        kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(new C8462OooOOo0(HISPj7KHQ75, new e$a(this, (C9872eyd3OXAZgV<? super e$a>) null), 1), r7n8df4ovs);
        if (C8255OooO0o0.OooO0o(bool2, bool3)) {
            oooOOOO2 = null;
        } else if (C8255OooO0o0.OooO0o(bool2, Boolean.TRUE)) {
            oooOOOO2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOO(((long) i) * 1000);
        } else if (bool2 == null) {
            oooOOOO2 = oyIbF7L6XB3.HISPj7KHQ7;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.o000Oo0 = new cWbN6pumKk(oooOOOO2);
    }

    public final void DxDJysLV5r(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r7n8df4ovs) {
        String str = this.o0000OO0.BsUTWEAMAI;
        if (str != null) {
            if (z) {
                Integer valueOf = Integer.valueOf(this.o000O00O);
                SJowARcXwM sJowARcXwM = this.o000O0O;
                sJowARcXwM.getClass();
                C8255OooO0o0.OooOOO0(r7n8df4ovs, "lastClickPosition");
                List list = sJowARcXwM.Wja3o2vx62;
                if (list != null) {
                    ArrayList eyd3OXAZgV = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM) sJowARcXwM.OooO00o).eyd3OXAZgV();
                    C6940OooO0oo oooO0oo = sJowARcXwM.OooO0O0;
                    oooO0oo.getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB = sJowARcXwM.HISPj7KHQ7;
                    C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
                    if (!list.isEmpty()) {
                        HISPj7KHQ7.SJowARcXwM(oooO0oo.Wja3o2vx62, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$a(list, oyIbF7L6XB, r7n8df4ovs, oooO0oo, eyd3OXAZgV, (x) null, valueOf, this.o0000o0, (C9872eyd3OXAZgV<? super m$a>) null), 3);
                    }
                    sJowARcXwM.Wja3o2vx62 = null;
                }
            }
            ((C6920OooOOOo) this.o0000OOo).HISPj7KHQ7(str);
            eyd3OXAZgV(Wja3o2vx62.HISPj7KHQ7);
        }
    }

    public final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "button");
        SJowARcXwM sJowARcXwM = this.o000O0O;
        sJowARcXwM.getClass();
        sJowARcXwM.OooO00o.HISPj7KHQ7(eyd3oxazgv);
    }

    public final void Wja3o2vx62(a$a$c$a a_a_c_a) {
        C8255OooO0o0.OooOOO0(a_a_c_a, "buttonType");
        SJowARcXwM sJowARcXwM = this.o000O0O;
        sJowARcXwM.getClass();
        sJowARcXwM.OooO00o.Wja3o2vx62(a_a_c_a);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000Oo0, (CancellationException) null);
        this.o000.destroy();
    }

    public final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r) {
        HISPj7KHQ7.SJowARcXwM(this.o0000Oo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new e$b(this, dxDJysLV5r, (C9872eyd3OXAZgV<? super e$b>) null), 3);
    }

    public final C8501OooooOo m() {
        return this.o000Oo0.o0000Oo;
    }
}
