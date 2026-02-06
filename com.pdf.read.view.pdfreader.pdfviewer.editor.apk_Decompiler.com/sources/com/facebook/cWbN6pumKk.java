package com.facebook;

import android.util.Log;
import android.util.Pair;
import android.view.View;
import com.applovin.impl.j1;
import com.applovin.impl.r1;
import com.applovin.impl.z0;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.artifex.sonui.FileBrowser;
import com.facebook.internal.WebDialog;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DeviceAuthDialog;
import com.facebook.login.widget.ToolTipPopup;
import com.google.android.material.datepicker.OooO00o;
import com.inmobi.media.C6069x2;
import com.inmobi.media.E8;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ViewOfficeActivity;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.eyd3OXAZgV;
import oOOO0O0O.o0OOOOo.C4036eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0Oo0OOo.C4592OooO0OO;
import oOOO0O0O.o0Oo0OOo.C4597OooO0oo;
import oOOO0O0O.o0Oo0OOo.C4599OooOO0O;
import oOOO0O0O.o0Oo0OOo.C4603OooOOOo;
import oOOO0O0O.o0Oo0OOo.C4607OooOo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0O.C5345SJowARcXwM;
import oOOO0O0O.o0oOoOoo.C5635OooOO0O;
import oOOO0O0O.o0oOoOoo.C5642OyIbF7L6XB;
import oOOO0O0O.o0oOoOoo.C5647eyd3OXAZgV;
import oOOO0O0O.o0oOoo00.C4858SJowARcXwM;
import oOOO0O0O.o0oOoo00.C4860cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6475Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements View.OnClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ cWbN6pumKk(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onClick(View view) {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                FacebookButtonBase.HISPj7KHQ7((FacebookButtonBase) obj, view);
                return;
            case 1:
                WebDialog.Companion companion = WebDialog.Companion;
                WebDialog webDialog = (WebDialog) obj;
                C8255OooO0o0.OooOOO0(webDialog, "this$0");
                webDialog.cancel();
                return;
            case 2:
                DeviceAuthDialog.Companion companion2 = DeviceAuthDialog.Companion;
                DeviceAuthDialog deviceAuthDialog = (DeviceAuthDialog) obj;
                C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
                deviceAuthDialog.OooO0O0();
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 4:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
                C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
                ((C6920OooOOOo) wja3o2vx62.o0000OO0).HISPj7KHQ7("https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html");
                return;
            case 5:
                ((j1) obj).a(view);
                return;
            case 6:
                ((r1) obj).b(view);
                return;
            case 7:
                ((z0) obj).a(view);
                return;
            case 8:
                ((MaxNativeAd) obj).performClick();
                return;
            case 9:
                ((FileBrowser) obj).lambda$a$1(view);
                return;
            case 10:
                ToolTipPopup toolTipPopup = (ToolTipPopup) obj;
                ToolTipPopup.Companion companion3 = ToolTipPopup.Companion;
                Class<ToolTipPopup> cls = ToolTipPopup.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(toolTipPopup, "this$0");
                        toolTipPopup.dismiss();
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 11:
                C4017HISPj7KHQ7 hISPj7KHQ7 = ((eyd3OXAZgV) obj).OooO00o;
                try {
                    hISPj7KHQ7.HISPj7KHQ7();
                    return;
                } catch (Throwable th2) {
                    String stackTraceString = Log.getStackTraceString(th2);
                    Iterator it2 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
                    while (it2.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) it2.next();
                        C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ72.Wja3o2vx62, stackTraceString, hISPj7KHQ72.HISPj7KHQ7);
                    }
                    return;
                }
            case 12:
                ((SJowARcXwM) obj).BsUTWEAMAI();
                return;
            case 13:
                ((Runnable) ((Pair) obj).second).run();
                return;
            case 14:
                ((C4036eyd3OXAZgV) obj).o0000OO.a();
                return;
            case 15:
                C4603OooOOOo.HISPj7KHQ7((C4603OooOOOo) obj);
                return;
            case 16:
                C4603OooOOOo oooOOOo = ((C4592OooO0OO) obj).eyd3OXAZgV;
                if (oooOOOo.player != null) {
                    C4858SJowARcXwM o0OOO0o = ((C4159OooOo0o) oooOOOo.player).o0OOO0o();
                    C4209o0ooOO0 SJowARcXwM = oooOOOo.player;
                    int i = C4650Oooo0o0.HISPj7KHQ7;
                    o0OOO0o.getClass();
                    C4860cWbN6pumKk cwbn6pumkk = new C4860cWbN6pumKk(o0OOO0o);
                    cwbn6pumkk.OooOOo(1);
                    cwbn6pumkk.OooOo0o(1);
                    ((C4159OooOo0o) SJowARcXwM).o0000O0(new C4858SJowARcXwM(cwbn6pumkk));
                    oooOOOo.settingsAdapter.HISPj7KHQ7(1, oooOOOo.getResources().getString(R.string.exo_track_selection_auto));
                    oooOOOo.settingsWindow.dismiss();
                    return;
                }
                return;
            case 17:
                C4597OooO0oo oooO0oo = (C4597OooO0oo) obj;
                C4603OooOOOo.OooOOo(oooO0oo.Wja3o2vx62, oooO0oo.getAdapterPosition());
                return;
            case 18:
                C4603OooOOOo oooOOOo2 = ((C4599OooOO0O) obj).eyd3OXAZgV;
                if (oooOOOo2.player != null) {
                    C4858SJowARcXwM o0OOO0o2 = ((C4159OooOo0o) oooOOOo2.player).o0OOO0o();
                    C4209o0ooOO0 SJowARcXwM2 = oooOOOo2.player;
                    o0OOO0o2.getClass();
                    C4860cWbN6pumKk cwbn6pumkk2 = new C4860cWbN6pumKk(o0OOO0o2);
                    cwbn6pumkk2.OooOOo(3);
                    cwbn6pumkk2.OooOo00();
                    ((C4159OooOo0o) SJowARcXwM2).o0000O0(new C4858SJowARcXwM(cwbn6pumkk2));
                    oooOOOo2.settingsWindow.dismiss();
                    return;
                }
                return;
            case 19:
                C4607OooOo0.R7N8DF4OVS((C4607OooOo0) obj, view);
                return;
            case 20:
                OooO00o.BsUTWEAMAI((OooO00o) obj);
                return;
            case 21:
                C5647eyd3OXAZgV.OooOO0O((C5647eyd3OXAZgV) obj);
                return;
            case 22:
                ((C5642OyIbF7L6XB) obj).OooOOo0();
                return;
            case 23:
                C5635OooOO0O.OooOO0O((C5635OooOO0O) obj);
                return;
            case 24:
                ((C6475Wja3o2vx62) obj).dismiss();
                return;
            case 25:
                E8.a((E8) obj, view);
                return;
            case 26:
                C6069x2.a((C6069x2) obj, view);
                return;
            case 27:
                HomeActivity.OooOO0O((HomeActivity) obj);
                return;
            case 28:
                int i2 = ViewOfficeActivity.o0000OOO;
                ((ViewOfficeActivity) obj).finish();
                return;
            default:
                ((C5345SJowARcXwM) ((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.HISPj7KHQ7) obj).appUpdateManager).HISPj7KHQ7();
                return;
        }
    }
}
