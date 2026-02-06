package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import android.graphics.Rect;
import android.webkit.WebView;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOO0O;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r {
    public final WebView HISPj7KHQ7;

    public DxDJysLV5r(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = dxDJysLV5r;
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

    public static String eyd3OXAZgV(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public final void DxDJysLV5r(String str) {
        int i = C8374OooOooO.HISPj7KHQ7;
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7), (C9869SJowARcXwM) null, (CoroutineStart) null, new e$a(this, str, (C9872eyd3OXAZgV<? super e$a>) null), 3);
    }

    public final void Wja3o2vx62(OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "screenMetrics");
        StringBuilder sb = new StringBuilder("\n                mraidbridge.setScreenSize(");
        sb.append(eyd3OXAZgV(oooOO0O.eyd3OXAZgV));
        sb.append(");\n                mraidbridge.setMaxSize(");
        sb.append(eyd3OXAZgV(oooOO0O.BsUTWEAMAI));
        sb.append(");\n                mraidbridge.setCurrentPosition(");
        Rect rect = oooOO0O.cWbN6pumKk;
        sb.append(HISPj7KHQ7(rect));
        sb.append(");\n                mraidbridge.setDefaultPosition(");
        sb.append(HISPj7KHQ7(oooOO0O.OyIbF7L6XB));
        sb.append(");\n                mraidbridge.notifySizeChangeEvent(");
        sb.append(eyd3OXAZgV(rect));
        sb.append(");\n            ");
        DxDJysLV5r(sb.toString());
    }
}
