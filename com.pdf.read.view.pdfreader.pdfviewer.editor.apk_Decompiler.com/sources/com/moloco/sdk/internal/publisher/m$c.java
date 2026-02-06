package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.moloco.sdk.internal.C6857OooO0Oo;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.ortb.model.OooOOO0;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.ortb.model.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.Wja3o2vx62;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final /* synthetic */ class m$c extends FunctionReferenceImpl implements Function1<R7N8DF4OVS, DxDJysLV5r> {
    public m$c(Object obj) {
        super(1, obj, C6888OooOO0o.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [android.view.View, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooOO0] */
    @NotNull
    /* renamed from: a */
    public final DxDJysLV5r invoke(@NotNull R7N8DF4OVS r7n8df4ovs) {
        com.moloco.sdk.internal.ortb.model.DxDJysLV5r dxDJysLV5r;
        com.moloco.sdk.internal.ortb.model.DxDJysLV5r dxDJysLV5r2;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "p0");
        C6888OooOO0o oooOO0o = (C6888OooOO0o) this.receiver;
        int i = C6888OooOO0o.o000O0O;
        oooOO0o.getClass();
        oooOO0o.HISPj7KHQ7((C6860OooO0oo) null);
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) oooOO0o.o0000OoO.invoke(oooOO0o.o0000OO0, oooOO0o.o0000OOO, r7n8df4ovs, oooOO0o.o0000Oo, oooOO0o.o0000o0, oooOO0o.o0000o0o, oooOO0o.o0000oO0, oooOO0o.o000);
        OooO0o oooO0o = oooOO0o.o0000ooO;
        oooO0o.HISPj7KHQ7 = bsUTWEAMAI;
        SJowARcXwM sJowARcXwM = r7n8df4ovs.DxDJysLV5r;
        oooO0o.Wja3o2vx62 = sJowARcXwM.DxDJysLV5r;
        String str = r7n8df4ovs.eyd3OXAZgV;
        oooO0o.eyd3OXAZgV = str != null ? new C6885OooO0o0(str) : null;
        OooOOO0 oooOOO0 = sJowARcXwM.BsUTWEAMAI;
        oooO0o.BsUTWEAMAI = (oooOOO0 == null || (dxDJysLV5r2 = oooOOO0.HISPj7KHQ7) == null) ? null : dxDJysLV5r2.Wja3o2vx62;
        oooO0o.R7N8DF4OVS = (oooOOO0 == null || (dxDJysLV5r = oooOOO0.HISPj7KHQ7) == null) ? null : dxDJysLV5r.HISPj7KHQ7;
        oooO0o.cWbN6pumKk = (oooOOO0 != null ? oooOOO0.HISPj7KHQ7 : null) != null;
        bsUTWEAMAI.setAdShowListener(oooOO0o.o000Ooo);
        C8395OoooOoO ooooOoO = oooO0o.DxDJysLV5r;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        BsUTWEAMAI bsUTWEAMAI2 = oooO0o.HISPj7KHQ7;
        C8462OooOOo0 oooOOo0 = new C8462OooOOo0(new C8462OooOOo0((oooOO0o.o0000Oo0 || bsUTWEAMAI2 == null) ? oooOO0o.isViewShown() : bsUTWEAMAI2.m(), new m$f((C9872eyd3OXAZgV<? super m$f>) null), 0), new m$g(oooOO0o, oooO0o, (C9872eyd3OXAZgV<? super m$g>) null), 1);
        C8577R7N8DF4OVS r7n8df4ovs2 = oooOO0o.o0000oo0;
        oooO0o.DxDJysLV5r = kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(oooOOo0, r7n8df4ovs2);
        C6857OooO0Oo oooO0Oo = oooOO0o.o0000o;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((float) oooO0Oo.HISPj7KHQ7) * Resources.getSystem().getDisplayMetrics().density), (int) (((float) oooO0Oo.Wja3o2vx62) * Resources.getSystem().getDisplayMetrics().density));
        layoutParams.gravity = 17;
        oooOO0o.addView(bsUTWEAMAI, layoutParams);
        boolean z = oooO0o.cWbN6pumKk;
        Context context = oooOO0o.o0000OO0;
        if (z) {
            C8255OooO0o0.OooOOO0(context, "context");
            ? view = new View(context);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            view.setBackgroundColor(0);
            C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
            HISPj7KHQ7.SJowARcXwM(r7n8df4ovs2, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$j(Wja3o2vx62, oooOO0o, (C9872eyd3OXAZgV<? super m$j>) null), 3);
            view.setOnTouchListener(new OooO(oooOO0o, view, Wja3o2vx62));
            oooOO0o.addView(view);
        }
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(oooOO0o.o0000Oo, context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388691;
        wja3o2vx62.setPadding(12, 0, 0, 12);
        wja3o2vx62.setPrivacyUrl("https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html");
        wja3o2vx62.setOnButtonRenderedListener(new m$i(oooOO0o));
        wja3o2vx62.setLayoutParams(layoutParams2);
        oooOO0o.addView(wja3o2vx62);
        return bsUTWEAMAI;
    }
}
