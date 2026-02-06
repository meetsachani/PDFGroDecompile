package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.ortb.model.C6874OooOOoo;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.ortb.model.OooOOOO;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.ortb.model.SJowARcXwM;
import com.moloco.sdk.internal.services.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final /* synthetic */ class u$b extends FunctionReferenceImpl implements Function1<R7N8DF4OVS, DxDJysLV5r> {
    public u$b(Object obj) {
        super(1, obj, C6892OooOOoo.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
    }

    @NotNull
    /* renamed from: a */
    public final DxDJysLV5r invoke(@NotNull R7N8DF4OVS r7n8df4ovs) {
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        C8255OooO0o0.OooOOO0(r7n8df4ovs2, "p0");
        C6892OooOOoo oooOOoo = (C6892OooOOoo) this.receiver;
        oooOOoo.getClass();
        C6885OooO0o0 oooO0o0 = null;
        oooOOoo.HISPj7KHQ7((C6860OooO0oo) null);
        SJowARcXwM sJowARcXwM = r7n8df4ovs2.DxDJysLV5r;
        OooOOOO oooOOOO = sJowARcXwM.eyd3OXAZgV;
        C6877OooOo0o oooOo0o = sJowARcXwM.DxDJysLV5r;
        C6889OooOOOo oooOOOo = oooOOoo.o0000o0;
        C6914OooO0oO oooO0oO = oooOOoo.o0000o0o;
        OyIbF7L6XB oyIbF7L6XB = oooOOoo.o0000OOO;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO oooOOOO2 = oooOOoo.o0000Oo;
        Context context = oooOOoo.o0000OO0;
        String str = r7n8df4ovs2.eyd3OXAZgV;
        if (oooOOOO != null) {
            if (C8255OooO0o0.OooO0o(oooOOOO.HISPj7KHQ7, Boolean.TRUE)) {
                OooOOO0 oooOOO0 = new OooOOO0(oooOOOO2, oyIbF7L6XB);
                C8255OooO0o0.OooOOO0(context, "context");
                String str2 = r7n8df4ovs2.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(str2, "adm");
                C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
                String str3 = str;
                C6915OooO0Oo oooO0Oo = new C6915OooO0Oo(context, str2, oooOOO0, (HISPj7KHQ7) oooO0oO, com.moloco.sdk.service_locator.SJowARcXwM.HISPj7KHQ7(), com.moloco.sdk.service_locator.OyIbF7L6XB.Wja3o2vx62());
                oooOOOo.HISPj7KHQ7 = oooO0Oo;
                oooOOOo.Wja3o2vx62 = oooOo0o;
                if (str3 != null) {
                    oooO0o0 = new C6885OooO0o0(str3);
                }
                oooOOOo.eyd3OXAZgV = oooO0o0;
                return oooO0Oo;
            }
        }
        String str4 = str;
        Function1 function1 = oooOOoo.o0000OoO;
        C6874OooOOoo oooOOoo2 = sJowARcXwM.HISPj7KHQ7;
        oooOOoo.o0000ooO = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB) function1.invoke(oooOOoo2);
        oooOOoo.o000 = oooOOoo2 != null ? oooOOoo2.cWbN6pumKk : null;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOOO2, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
        OooO0O0 oooO0O0 = new OooO0O0(context, oyIbF7L6XB, (i) null, r7n8df4ovs, (C6920OooOOOo) oooOOOO2, (HISPj7KHQ7) oooO0oO);
        oooOOOo.HISPj7KHQ7 = oooO0O0;
        oooOOOo.Wja3o2vx62 = oooOo0o;
        if (str4 != null) {
            oooO0o0 = new C6885OooO0o0(str4);
        }
        oooOOOo.eyd3OXAZgV = oooO0o0;
        return oooO0O0;
    }
}
