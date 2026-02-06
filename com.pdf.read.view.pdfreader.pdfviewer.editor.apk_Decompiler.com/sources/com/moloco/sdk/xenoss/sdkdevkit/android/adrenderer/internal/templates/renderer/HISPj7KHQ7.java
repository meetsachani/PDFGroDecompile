package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.facebook.login.LoginLogger;
import com.ironsource.d9;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.DxDJysLV5r;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class HISPj7KHQ7 {
    public final DxDJysLV5r HISPj7KHQ7;

    public HISPj7KHQ7(DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = dxDJysLV5r;
    }

    @JavascriptInterface
    public final void log(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateJavascript", str, (Throwable) null, false, 12, (Object) null);
    }

    @JavascriptInterface
    public final void onEvent(@NotNull String str) {
        String str2;
        String str3;
        SJowARcXwM sJowARcXwM;
        String str4;
        String str5;
        String str6 = str;
        C8255OooO0o0.OooOOO0(str6, NotificationCompat.CATEGORY_EVENT);
        DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        dxDJysLV5r.getClass();
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        SJowARcXwM OooO = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.WebviewEventHandled.b());
        JSONObject jSONObject = new JSONObject(str6);
        String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "CompositeEventHandler", C0810OooO0o.OooO0o("Event received: ", string), false, 4, (Object) null);
        List list = (List) ((Map) dxDJysLV5r.Wja3o2vx62.getValue()).get(string);
        if (list == null || list.isEmpty()) {
            String str7 = LoginLogger.EVENT_EXTRAS_FAILURE;
            String str8 = d9.h.j0;
            MolocoLogger.error$default(molocoLogger, "CompositeEventHandler", C0810OooO0o.OooO0o("Event not handled: ", string), (Throwable) null, false, 12, (Object) null);
            com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r2 = new com.moloco.sdk.acm.DxDJysLV5r(a.WebviewEventHandled.b());
            c cVar = c.Result;
            dxDJysLV5r2.BsUTWEAMAI(cVar.b(), str7);
            c cVar2 = c.Reason;
            dxDJysLV5r2.BsUTWEAMAI(cVar2.b(), "no_handler");
            C8255OooO0o0.OooOO0o(string, str8);
            dxDJysLV5r2.BsUTWEAMAI(NotificationCompat.CATEGORY_EVENT, string);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
            OooO.R7N8DF4OVS(cVar.b(), str7);
            OooO.R7N8DF4OVS(cVar2.b(), "no_handler");
            OooO.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(OooO);
            return;
        }
        if (list.size() > 1) {
            String OooO00o = OooOOO0.OooO00o("Found multiple event handlers for event: ", string, ", using first one");
            String str9 = LoginLogger.EVENT_EXTRAS_FAILURE;
            String str10 = d9.h.j0;
            MolocoLogger.warn$default(molocoLogger, "CompositeEventHandler", OooO00o, (Throwable) null, false, 12, (Object) null);
            com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r3 = new com.moloco.sdk.acm.DxDJysLV5r(a.WebviewEventMultipleHandlers.b());
            str2 = str9;
            dxDJysLV5r3.BsUTWEAMAI(c.Result.b(), str2);
            str3 = str10;
            C8255OooO0o0.OooOO0o(string, str3);
            dxDJysLV5r3.BsUTWEAMAI(NotificationCompat.CATEGORY_EVENT, string);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r3);
        } else {
            String str11 = d9.h.j0;
            str2 = LoginLogger.EVENT_EXTRAS_FAILURE;
            str3 = str11;
        }
        SJowARcXwM OooO2 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.WebviewEventHandlerLatency.b());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.HISPj7KHQ7 hISPj7KHQ72 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.HISPj7KHQ7) OooOO0.o00000oO(list);
        try {
            hISPj7KHQ72.a(jSONObject);
            SJowARcXwM sJowARcXwM2 = OooO2;
            str5 = str3;
            str4 = str2;
            try {
                MolocoLogger.debug$default(molocoLogger, "CompositeEventHandler", "Event handled: " + string, false, 4, (Object) null);
                C8255OooO0o0.OooOO0o(string, str5);
                sJowARcXwM = sJowARcXwM2;
                try {
                    sJowARcXwM.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
                    sJowARcXwM.R7N8DF4OVS("handler", hISPj7KHQ72.b());
                    c cVar3 = c.Result;
                    sJowARcXwM.R7N8DF4OVS(cVar3.b(), "success");
                    com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
                    com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r4 = new com.moloco.sdk.acm.DxDJysLV5r(a.WebviewEventHandled.b());
                    dxDJysLV5r4.BsUTWEAMAI(cVar3.b(), "success");
                    dxDJysLV5r4.BsUTWEAMAI("handler", hISPj7KHQ72.b());
                    dxDJysLV5r4.BsUTWEAMAI(NotificationCompat.CATEGORY_EVENT, string);
                    com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r4);
                    OooO.R7N8DF4OVS(cVar3.b(), "success");
                    OooO.R7N8DF4OVS("handler", hISPj7KHQ72.b());
                    OooO.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
                    com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(OooO);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
                sJowARcXwM = sJowARcXwM2;
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "CompositeEventHandler", C0810OooO0o.OooO0o("Event handling failed: ", string), e, false, 8, (Object) null);
                com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ73 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(string, str5);
                sJowARcXwM.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
                sJowARcXwM.R7N8DF4OVS("handler", hISPj7KHQ72.b());
                c cVar4 = c.Reason;
                sJowARcXwM.R7N8DF4OVS(cVar4.b(), e.getClass().getSimpleName());
                c cVar5 = c.Result;
                sJowARcXwM.R7N8DF4OVS(cVar5.b(), str4);
                com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
                com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r5 = new com.moloco.sdk.acm.DxDJysLV5r(a.WebviewEventHandled.b());
                dxDJysLV5r5.BsUTWEAMAI(cVar5.b(), str4);
                dxDJysLV5r5.BsUTWEAMAI(cVar4.b(), e.getClass().getSimpleName());
                dxDJysLV5r5.BsUTWEAMAI("handler", hISPj7KHQ72.b());
                dxDJysLV5r5.BsUTWEAMAI(NotificationCompat.CATEGORY_EVENT, string);
                com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r5);
                OooO.R7N8DF4OVS(cVar5.b(), str4);
                OooO.R7N8DF4OVS(cVar4.b(), e.getClass().getSimpleName());
                OooO.R7N8DF4OVS("handler", hISPj7KHQ72.b());
                OooO.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
                com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(OooO);
            }
        } catch (Exception e3) {
            e = e3;
            sJowARcXwM = OooO2;
            str5 = str3;
            str4 = str2;
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "CompositeEventHandler", C0810OooO0o.OooO0o("Event handling failed: ", string), e, false, 8, (Object) null);
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ732 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(string, str5);
            sJowARcXwM.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
            sJowARcXwM.R7N8DF4OVS("handler", hISPj7KHQ72.b());
            c cVar42 = c.Reason;
            sJowARcXwM.R7N8DF4OVS(cVar42.b(), e.getClass().getSimpleName());
            c cVar52 = c.Result;
            sJowARcXwM.R7N8DF4OVS(cVar52.b(), str4);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
            com.moloco.sdk.acm.DxDJysLV5r dxDJysLV5r52 = new com.moloco.sdk.acm.DxDJysLV5r(a.WebviewEventHandled.b());
            dxDJysLV5r52.BsUTWEAMAI(cVar52.b(), str4);
            dxDJysLV5r52.BsUTWEAMAI(cVar42.b(), e.getClass().getSimpleName());
            dxDJysLV5r52.BsUTWEAMAI("handler", hISPj7KHQ72.b());
            dxDJysLV5r52.BsUTWEAMAI(NotificationCompat.CATEGORY_EVENT, string);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r52);
            OooO.R7N8DF4OVS(cVar52.b(), str4);
            OooO.R7N8DF4OVS(cVar42.b(), e.getClass().getSimpleName());
            OooO.R7N8DF4OVS("handler", hISPj7KHQ72.b());
            OooO.R7N8DF4OVS(NotificationCompat.CATEGORY_EVENT, string);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(OooO);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String sdkVersion() {
        return BuildConfig.SDK_VERSION_NAME;
    }
}
