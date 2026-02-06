package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Rect;
import com.ironsource.sdk.controller.f;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import org.json.JSONObject;

public final class R7N8DF4OVS implements OooO0O0 {
    public final C8577R7N8DF4OVS o0000OO;
    public final boolean o0000OO0;
    public final C7028OooOOoo o0000OOO;
    public final C7028OooOOoo o0000OOo;
    public final OooOOOO o0000Oo;
    public final OooOOOO o0000Oo0;
    public final C8501OooooOo o0000OoO;

    public R7N8DF4OVS(Context context, C8365OooOo0 oooOo0, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OO0 = z;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.o0000OO = new C8577R7N8DF4OVS(oooOo0.getCoroutineContext().plus(C8562OooO0oo.HISPj7KHQ7));
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
        this.o0000OOO = Wja3o2vx62;
        this.o0000OOo = Wja3o2vx62;
        OooOOOO oooOOOO = new OooOOOO(context, new eyd3OXAZgV(this, 2));
        this.o0000Oo0 = oooOOOO;
        this.o0000Oo = oooOOOO;
        this.o0000OoO = oooOOOO.getUnrecoverableError();
    }

    public static String DxDJysLV5r(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public static String HISPj7KHQ7(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.left);
        sb.append(',');
        sb.append(rect.top);
        sb.append(',');
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public final void Wja3o2vx62(C6930OooO0oo oooO0oo, String str) {
        C8255OooO0o0.OooOOO0(oooO0oo, f.b.g);
        C8255OooO0o0.OooOOO0(str, "msg");
        cWbN6pumKk("mraidbridge.notifyErrorEvent(" + JSONObject.quote(oooO0oo.HISPj7KHQ7) + ", " + JSONObject.quote(str) + ')');
    }

    public final void cWbN6pumKk(String str) {
        this.o0000Oo0.loadUrl("javascript:" + str);
    }

    public final void destroy() {
        this.o0000Oo0.destroy();
    }

    public final void eyd3OXAZgV(OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "screenMetrics");
        StringBuilder sb = new StringBuilder("\n                mraidbridge.setScreenSize(");
        sb.append(DxDJysLV5r(oooOO0O.eyd3OXAZgV));
        sb.append(");\n                mraidbridge.setMaxSize(");
        sb.append(DxDJysLV5r(oooOO0O.BsUTWEAMAI));
        sb.append(");\n                mraidbridge.setCurrentPosition(");
        Rect rect = oooOO0O.cWbN6pumKk;
        sb.append(HISPj7KHQ7(rect));
        sb.append(");\n                mraidbridge.setDefaultPosition(");
        sb.append(HISPj7KHQ7(oooOO0O.OyIbF7L6XB));
        sb.append(")\n            ");
        cWbN6pumKk(sb.toString());
        cWbN6pumKk("mraidbridge.notifySizeChangeEvent(" + DxDJysLV5r(rect) + ')');
    }
}
