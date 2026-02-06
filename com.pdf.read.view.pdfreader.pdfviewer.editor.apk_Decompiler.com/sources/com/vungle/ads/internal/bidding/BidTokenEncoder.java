package com.vungle.ads.internal.bidding;

import android.content.Context;
import com.vungle.ads.GzipEncodeError;
import com.vungle.ads.JsonEncodeError;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00o0oo.C7436HISPj7KHQ7;
import oOOO0O0O.oO00o0oo.C7437Wja3o2vx62;
import oOOO0O0O.oO00o0oo.C7438eyd3OXAZgV;
import oOOO0O0O.oO00oO0.C7478Ooooo00;
import oOOO0O0O.oO00oO0.o0000O;
import oOOO0O0O.oO00oO0.o0000O0;
import oOOO0O0O.oO0OO00O.C7752OooO0o0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.DxDJysLV5r;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OoooO.OooOo;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class BidTokenEncoder {
    @NotNull
    public static final C7438eyd3OXAZgV Companion = new C7438eyd3OXAZgV((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "BidTokenEncoder";
    public static final int TOKEN_VERSION = 6;
    @NotNull
    private C7843OoooO bidTokenRequestedMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.BID_TOKEN_REQUESTED);
    @NotNull
    private final Context context;
    private long enterBackgroundTime;
    @NotNull
    private final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(BidTokenEncoder$json$1.INSTANCE);
    private int ordinalView;

    public BidTokenEncoder(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        DxDJysLV5r.Companion.addLifecycleListener(new C7436HISPj7KHQ7(this));
    }

    /* renamed from: constructV6Token$lambda-0  reason: not valid java name */
    private static final VungleApiClient m4358constructV6Token$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (VungleApiClient) sJowARcXwM.getValue();
    }

    private final C7437Wja3o2vx62 generateBidToken() {
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.bidTokenRequestedMetric, (C7753OooO0oO) null, (String) null, 6, (Object) null);
        try {
            String constructV6Token$vungle_ads_release = constructV6Token$vungle_ads_release();
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.d(TAG, "BidToken: " + constructV6Token$vungle_ads_release);
            try {
                String str = "6:" + C7752OooO0o0.INSTANCE.convertForSending(constructV6Token$vungle_ads_release);
                oooO0oo.d(TAG, "After conversion: " + str);
                return new C7437Wja3o2vx62(str, "");
            } catch (Throwable th) {
                String str2 = "Fail to gzip token data. " + th.getLocalizedMessage();
                new GzipEncodeError(str2).logErrorNoReturnValue$vungle_ads_release();
                return new C7437Wja3o2vx62("", str2);
            }
        } catch (Throwable th2) {
            String str3 = "Failed to encode TokenParameters. " + th2.getLocalizedMessage();
            new JsonEncodeError(str3).logErrorNoReturnValue$vungle_ads_release();
            return new C7437Wja3o2vx62("", str3);
        }
    }

    public static /* synthetic */ void getEnterBackgroundTime$vungle_ads_release$annotations() {
    }

    private static /* synthetic */ void getJson$annotations() {
    }

    public static /* synthetic */ void getOrdinalView$vungle_ads_release$annotations() {
    }

    @NotNull
    public final String constructV6Token$vungle_ads_release() {
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        VungleApiClient r0 = m4358constructV6Token$lambda0(HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new BidTokenEncoder$constructV6Token$$inlined$inject$1(this.context)));
        ConfigManager configManager = ConfigManager.INSTANCE;
        C7478Ooooo00 requestBody = r0.requestBody(!configManager.signalsDisabled(), configManager.fpdEnabled());
        o0000O o0000o = new o0000O(requestBody.getDevice(), requestBody.getUser(), requestBody.getExt(), new o0000O0(OooOo.INSTANCE.getHeaderUa()), this.ordinalView);
        C8639Wja3o2vx62 wja3o2vx62 = this.json;
        return wja3o2vx62.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(o0000O.class)), o0000o);
    }

    @NotNull
    public final C7437Wja3o2vx62 encode() {
        this.ordinalView++;
        return generateBidToken();
    }

    public final long getEnterBackgroundTime$vungle_ads_release() {
        return this.enterBackgroundTime;
    }

    public final int getOrdinalView$vungle_ads_release() {
        return this.ordinalView;
    }

    public final void onPause$vungle_ads_release() {
        OooO.Companion.d(TAG, "BidTokenEncoder#onBackground()");
        this.enterBackgroundTime = System.currentTimeMillis();
    }

    public final void onResume$vungle_ads_release() {
        OooO.Companion.d(TAG, "BidTokenEncoder#onForeground()");
        if (System.currentTimeMillis() > this.enterBackgroundTime + ConfigManager.INSTANCE.getSessionTimeout()) {
            this.ordinalView = 0;
            this.enterBackgroundTime = 0;
        }
    }

    public final void setEnterBackgroundTime$vungle_ads_release(long j) {
        this.enterBackgroundTime = j;
    }

    public final void setOrdinalView$vungle_ads_release(int i) {
        this.ordinalView = i;
    }
}
