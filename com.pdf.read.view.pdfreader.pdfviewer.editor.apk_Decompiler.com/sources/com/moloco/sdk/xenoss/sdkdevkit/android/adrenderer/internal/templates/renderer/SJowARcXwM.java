package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements C8510cWbN6pumKk {
    public final /* synthetic */ OyIbF7L6XB o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ SJowARcXwM(OyIbF7L6XB oyIbF7L6XB, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oyIbF7L6XB;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview page pending error resolution: " + booleanValue, (Throwable) null, false, 12, (Object) null);
                if (!booleanValue) {
                    int i = OyIbF7L6XB.o000;
                    oyIbF7L6XB.d();
                }
                return Unit.INSTANCE;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Content loaded event received, isSuccess: " + booleanValue2, (Throwable) null, false, 12, (Object) null);
                C7031OooOo0o oooOo0o = oyIbF7L6XB.o0000OOO;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool);
                o0ooOOo o0ooooo = oyIbF7L6XB.o0000oOO;
                if (o0ooooo != null) {
                    o0ooooo.Wja3o2vx62((CancellationException) null);
                }
                HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
                DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.WebviewRequiredContentLoaded.b());
                c cVar = c.Result;
                String b2 = cVar.b();
                String str = LoginLogger.EVENT_EXTRAS_FAILURE;
                dxDJysLV5r.BsUTWEAMAI(b2, booleanValue2 ? "success" : str);
                HISPj7KHQ7.OooO0oO(dxDJysLV5r);
                com.moloco.sdk.acm.SJowARcXwM sJowARcXwM = oyIbF7L6XB.o0000oo0;
                if (sJowARcXwM != null) {
                    String b3 = cVar.b();
                    if (booleanValue2) {
                        str = "success";
                    }
                    sJowARcXwM.R7N8DF4OVS(b3, str);
                    HISPj7KHQ7.OooO0oo(sJowARcXwM);
                }
                return Unit.INSTANCE;
        }
    }
}
