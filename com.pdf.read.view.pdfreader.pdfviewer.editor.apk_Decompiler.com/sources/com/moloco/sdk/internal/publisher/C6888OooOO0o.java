package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.ironsource.mediationsdk.l;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.C6857OooO0Oo;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.DxDJysLV5r;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6913OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function8;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.moloco.sdk.internal.publisher.OooOO0o  reason: case insensitive filesystem */
public final class C6888OooOO0o extends Banner implements OooOOOO {
    public static final /* synthetic */ int o000O0O = 0;
    public final SJowARcXwM o000 = new SJowARcXwM();
    public final C6898OooO0Oo o0000OO;
    public final Context o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    public final String o0000OOo;
    public final OooOOOO o0000Oo;
    public final boolean o0000Oo0;
    public final Function8 o0000OoO;
    public final C6857OooO0Oo o0000o;
    public final C6914OooO0oO o0000o0;
    public final HISPj7KHQ7 o0000o0O;
    public final DxDJysLV5r o0000o0o;
    public final C6902OooOO0o o0000oO0;
    public final com.moloco.sdk.acm.SJowARcXwM o0000oOO;
    public com.moloco.sdk.acm.SJowARcXwM o0000oOo;
    public final C8577R7N8DF4OVS o0000oo0;
    public final OooO0o o0000ooO;
    public Wja3o2vx62 o000O000;
    public final SJowARcXwM o000O0o;
    public BannerAdShowListener o000OoO;
    public final C6913OooO0o0 o000Ooo;

    /* JADX WARNING: type inference failed for: r2v3, types: [com.moloco.sdk.internal.publisher.OooO0o, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6888OooOO0o(Context context, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, String str, boolean z, C6920OooOOOo oooOOOo, Function8 function8, Function1 function1, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, DxDJysLV5r dxDJysLV5r, C6857OooO0Oo oooO0Oo2, C6902OooOO0o oooOO0o) {
        super(context);
        Function8 function82 = function8;
        Function1 function12 = function1;
        HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C6902OooOO0o oooOO0o2 = oooOO0o;
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(function82, "createXenossBannerView");
        C8255OooO0o0.OooOOO0(function12, "createXenossBannerAdShowListener");
        C8255OooO0o0.OooOOO0(dxDJysLV5r2, "viewLifecycleOwner");
        C8255OooO0o0.OooOOO0(oooOO0o2, "clickthroughService");
        this.o0000OO0 = context;
        this.o0000OO = oooO0Oo;
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OOo = str;
        this.o0000Oo0 = z;
        this.o0000Oo = oooOOOo;
        this.o0000OoO = function82;
        this.o0000o0 = hISPj7KHQ7;
        this.o0000o0O = hISPj7KHQ73;
        this.o0000o0o = dxDJysLV5r2;
        this.o0000o = oooO0Oo2;
        this.o0000oO0 = oooOO0o2;
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ74 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        com.moloco.sdk.acm.SJowARcXwM OooO = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.CreateToLoad.b());
        String b2 = c.AdType.b();
        String lowerCase = l.a.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        OooO.R7N8DF4OVS(b2, lowerCase);
        this.o0000oOO = OooO;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000oo0 = HISPj7KHQ7;
        ? obj = new Object();
        obj.HISPj7KHQ7 = null;
        obj.Wja3o2vx62 = null;
        obj.eyd3OXAZgV = null;
        obj.DxDJysLV5r = null;
        obj.BsUTWEAMAI = null;
        obj.R7N8DF4OVS = null;
        obj.cWbN6pumKk = false;
        this.o0000ooO = obj;
        this.o000O0o = C4651Wja3o2vx62.Wja3o2vx62(HISPj7KHQ7, new m$b(hISPj7KHQ73), str, new m$c(this), AdFormatType.BANNER, (C6901OooO0oo) com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7.getValue());
        this.o000Ooo = (C6913OooO0o0) function12.invoke(new OooOO0O(this));
    }

    public final void HISPj7KHQ7(C6860OooO0oo oooO0oo) {
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 wja3o2vx622;
        OooO0o oooO0o = this.o0000ooO;
        C8395OoooOoO ooooOoO = oooO0o.DxDJysLV5r;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        oooO0o.DxDJysLV5r = null;
        BsUTWEAMAI bsUTWEAMAI = oooO0o.HISPj7KHQ7;
        boolean booleanValue = ((Boolean) ((this.o0000Oo0 || bsUTWEAMAI == null) ? isViewShown() : bsUTWEAMAI.m()).getValue()).booleanValue();
        BsUTWEAMAI bsUTWEAMAI2 = oooO0o.HISPj7KHQ7;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.destroy();
        }
        oooO0o.HISPj7KHQ7 = null;
        if (!(oooO0oo == null || (wja3o2vx622 = this.o000O000) == null)) {
            wja3o2vx622.SJowARcXwM(oooO0oo);
        }
        if (booleanValue && (wja3o2vx62 = this.o000O000) != null) {
            wja3o2vx62.onAdHidden(MolocoAdKt.createAdInfo$default(this.o0000OOo, (Float) null, 2, (Object) null));
        }
        oooO0o.Wja3o2vx62 = null;
        oooO0o.eyd3OXAZgV = null;
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000oo0, (CancellationException) null);
        HISPj7KHQ7((C6860OooO0oo) null);
        setAdShowListener((BannerAdShowListener) null);
        this.o000O000 = null;
    }

    @Nullable
    public BannerAdShowListener getAdShowListener() {
        return this.o000OoO;
    }

    public long getCreateAdObjectStartTime() {
        return this.o0000o0O.o0000OOO;
    }

    public final boolean isLoaded() {
        return this.o000O0o.o0000o0O;
    }

    public final void load(String str, AdLoad.Listener listener) {
        C8255OooO0o0.OooOOO0(str, "bidResponseJson");
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(this.o0000oOO);
        this.o0000oOo = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.LoadToShow.b());
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000oo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$h(this, str, listener, (C9872eyd3OXAZgV<? super m$h>) null), 3);
    }

    public void setAdShowListener(@Nullable BannerAdShowListener bannerAdShowListener) {
        BannerAdShowListener bannerAdShowListener2 = bannerAdShowListener;
        this.o000O000 = new Wja3o2vx62(bannerAdShowListener2, this.o0000OO, this.o0000OOO, new m$d(this), new m$e(this), AdFormatType.BANNER);
        this.o000OoO = bannerAdShowListener;
    }

    public void setCreateAdObjectStartTime(long j) {
        this.o0000o0O.o0000OOO = j;
    }
}
