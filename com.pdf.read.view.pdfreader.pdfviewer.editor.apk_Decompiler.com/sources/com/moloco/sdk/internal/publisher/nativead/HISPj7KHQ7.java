package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.cWbN6pumKk;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.internal.DxDJysLV5r;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.b$a;
import com.moloco.sdk.internal.publisher.nativead.b$b;
import com.moloco.sdk.internal.publisher.nativead.model.C6897OooO0o0;
import com.moloco.sdk.internal.publisher.nativead.model.OooO0O0;
import com.moloco.sdk.internal.publisher.nativead.model.OooO0OO;
import com.moloco.sdk.internal.publisher.nativead.ui.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.nativead.ui.c$a;
import com.moloco.sdk.internal.publisher.nativead.ui.eyd3OXAZgV;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.service_locator.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6919OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooO;

public final class HISPj7KHQ7 implements NativeAd.Assets {
    public final Function1 BsUTWEAMAI;
    public final C6914OooO0oO DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public eyd3OXAZgV OooO00o;
    public Wja3o2vx62 OyIbF7L6XB;
    public Function0 R7N8DF4OVS;
    public final Uri SJowARcXwM;
    public final C6919OooOO0o Wja3o2vx62;
    public C6897OooO0o0 cWbN6pumKk;
    public final DxDJysLV5r eyd3OXAZgV;

    public HISPj7KHQ7(Context context, com.moloco.sdk.acm.db.HISPj7KHQ7 hISPj7KHQ7, DxDJysLV5r dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 hISPj7KHQ72, b$a b_a) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "viewLifecycleOwner");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.eyd3OXAZgV = dxDJysLV5r;
        this.DxDJysLV5r = hISPj7KHQ72;
        this.BsUTWEAMAI = b_a;
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        this.SJowARcXwM = oooO0o0 != null ? oooO0o0.Wja3o2vx62(1) : null;
    }

    public static void HISPj7KHQ7(ViewGroup viewGroup) {
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "NativeAdAssetsProvider", "Detaching view " + viewGroup.getClass().getSimpleName() + " from parent " + viewGroup2.getClass().getSimpleName(), (Throwable) null, false, 12, (Object) null);
            viewGroup2.removeView(viewGroup);
        }
    }

    public final String getCallToActionText() {
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 != null) {
            return oooO0o0.HISPj7KHQ7(7);
        }
        return null;
    }

    public final String getDescription() {
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 != null) {
            return oooO0o0.HISPj7KHQ7(5);
        }
        return null;
    }

    public final Uri getIconUri() {
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 != null) {
            return oooO0o0.Wja3o2vx62(0);
        }
        return null;
    }

    public final Uri getMainImageUri() {
        return this.SJowARcXwM;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.widget.RelativeLayout, android.view.View, com.moloco.sdk.internal.publisher.nativead.ui.Wja3o2vx62, android.view.ViewGroup] */
    public final View getMediaView() {
        Uri Wja3o2vx622;
        eyd3OXAZgV eyd3oxazgv = this.OooO00o;
        if (eyd3oxazgv != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached video view", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7(eyd3oxazgv);
            return eyd3oxazgv;
        }
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        C6914OooO0oO oooO0oO = this.DxDJysLV5r;
        if (oooO0o0 != null) {
            OooO0OO oooO0OO = (OooO0OO) oooO0o0.DxDJysLV5r.get(2);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 hISPj7KHQ7 = oooO0OO != null ? oooO0OO.Wja3o2vx62 : null;
            if (hISPj7KHQ7 != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 hISPj7KHQ72 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7) this.BsUTWEAMAI.invoke(hISPj7KHQ7);
                hISPj7KHQ72.d();
                eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this.HISPj7KHQ7, hISPj7KHQ72, (com.moloco.sdk.acm.db.HISPj7KHQ7) this.Wja3o2vx62, this.eyd3OXAZgV, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) oooO0oO, (b$b.a) this.R7N8DF4OVS);
                this.OooO00o = eyd3oxazgv2;
                return eyd3oxazgv2;
            }
        }
        Wja3o2vx62 wja3o2vx62 = this.OyIbF7L6XB;
        if (wja3o2vx62 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached image view", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7(wja3o2vx62);
            return wja3o2vx62;
        }
        C6897OooO0o0 oooO0o02 = this.cWbN6pumKk;
        if (oooO0o02 == null || (Wja3o2vx622 = oooO0o02.Wja3o2vx62(1)) == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Missing video and image asset", new Exception(), false, 8, (Object) null);
            return null;
        }
        Function0 function0 = this.R7N8DF4OVS;
        C6920OooOOOo HISPj7KHQ72 = SJowARcXwM.HISPj7KHQ7();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM sJowARcXwM = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM();
        Context context = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
        ? relativeLayout = new RelativeLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setImageURI(Wja3o2vx622);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setOnClickListener(new cWbN6pumKk((b$b.a) function0, 3));
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.Wja3o2vx62 wja3o2vx622 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.Wja3o2vx62(HISPj7KHQ72, context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(20);
        wja3o2vx622.setPadding(16, 0, 0, 16);
        wja3o2vx622.setOnButtonRenderedListener(new c$a(sJowARcXwM));
        wja3o2vx622.setLayoutParams(layoutParams);
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) oooO0oO).HISPj7KHQ7(imageView);
        relativeLayout.addView(imageView);
        relativeLayout.addView(wja3o2vx622);
        this.OyIbF7L6XB = relativeLayout;
        return relativeLayout;
    }

    public final Float getRating() {
        String HISPj7KHQ72;
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 == null || (HISPj7KHQ72 = oooO0o0.HISPj7KHQ7(6)) == null) {
            return null;
        }
        try {
            if (OooO.HISPj7KHQ7.matches(HISPj7KHQ72)) {
                return Float.valueOf(Float.parseFloat(HISPj7KHQ72));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final String getSponsorText() {
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 != null) {
            return oooO0o0.HISPj7KHQ7(4);
        }
        return null;
    }

    public final String getTitle() {
        OooO0O0 oooO0O0;
        C6897OooO0o0 oooO0o0 = this.cWbN6pumKk;
        if (oooO0o0 == null || (oooO0O0 = (OooO0O0) oooO0o0.eyd3OXAZgV.get(3)) == null) {
            return null;
        }
        return oooO0O0.Wja3o2vx62;
    }
}
