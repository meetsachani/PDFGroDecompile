package com.pdf.read.view.pdfreader.pdfviewer.editor.service;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.ads.MobileAds;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0Ooo0o.C8009DxDJysLV5r;
import oOOO0O0O.oO0Ooo0o.C8011R7N8DF4OVS;
import oOOO0O0O.oO0Ooo0o.C8012Wja3o2vx62;
import oOOO0O0O.oO0Ooo0o.C8013eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class CustomViewReceiver extends C8013eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public final void onReceive(Context context, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if (C8255OooO0o0.OooO0o(intent.getAction(), "com.calldorado.android.intent.SEARCH") || C8255OooO0o0.OooO0o(intent.getAction(), "android.intent.action.PHONE_STATE")) {
            eyd3OXAZgV.eyd3OXAZgV(context, (Function1) null);
            if (HISPj7KHQ7.OyIbF7L6XB(context) && !C6332eyd3OXAZgV.Wja3o2vx62() && DeviceExtKt.OyIbF7L6XB(context) && oOOO0O0O.o.eyd3OXAZgV.Wja3o2vx62().isCallEndScreenVisible() && Wja3o2vx62.OooOoo0(context) && (Settings.canDrawOverlays(context) || (DeviceExtKt.OooO0Oo() && oOOO0O0O.o.eyd3OXAZgV.DxDJysLV5r(context)))) {
                C6332eyd3OXAZgV.R7N8DF4OVS(true);
                Context context2 = context;
                MobileAds.initialize(context, new C8012Wja3o2vx62(this, context2, System.nanoTime(), new oOOO0O0O.o0O00000.HISPj7KHQ7(8, this, context)));
            }
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            C6326HISPj7KHQ7 with = C6326HISPj7KHQ7.HISPj7KHQ7.with();
            with.OooOOO(new C8009DxDJysLV5r(this, context, 6));
            with.OooOo0(new C8009DxDJysLV5r(this, context, 7));
            with.OooOOO0(new C8009DxDJysLV5r(this, context, 8));
            with.OooOOoo(new C8009DxDJysLV5r(this, context, 9));
            with.OooOo0O(new C8009DxDJysLV5r(this, context, 0));
            with.OooOOo0(new C8009DxDJysLV5r(this, context, 1));
            with.OooOo00(new C8009DxDJysLV5r(this, context, 2));
            with.OooOO0o(new C8009DxDJysLV5r(this, context, 3));
            with.OooOOOO(new C8009DxDJysLV5r(this, context, 4));
            with.OooOo0o(new C8009DxDJysLV5r(this, context, 5));
            with.OooOOo(new C6355eyd3OXAZgV(3, this, context));
            with.OooOO0O(new C7098Wja3o2vx62(21));
            with.OooO(new C8011R7N8DF4OVS(this, 0));
            with.OooO0oo(new C8011R7N8DF4OVS(this, 1));
        }
    }
}
