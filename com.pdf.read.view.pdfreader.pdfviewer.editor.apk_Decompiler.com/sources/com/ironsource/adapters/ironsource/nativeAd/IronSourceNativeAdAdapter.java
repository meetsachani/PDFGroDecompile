package com.ironsource.adapters.ironsource.nativeAd;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.adapters.ironsource.IronSourceAdapter;
import com.ironsource.bi;
import com.ironsource.d9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.ne;
import com.ironsource.xh;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class IronSourceNativeAdAdapter extends AbstractNativeAdAdapter<IronSourceAdapter> {
    @Nullable
    private xh nativeAd;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IronSourceNativeAdAdapter(@NotNull IronSourceAdapter ironSourceAdapter) {
        super(ironSourceAdapter);
        C8255OooO0o0.OooOOO0(ironSourceAdapter, ne.E1);
    }

    /* access modifiers changed from: private */
    public static final void loadNativeAdForBidding$lambda$0(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        C8255OooO0o0.OooOOO0(ironSourceNativeAdAdapter, "this$0");
        C8255OooO0o0.OooOOO0(jSONObject, "$config");
        C8255OooO0o0.OooOOO0(nativeAdSmashListener, "$listener");
        try {
            xh a = xh.j.a();
            a.a((bi.a) new IronSourceNativeAdListener(new IronSourceNativeAdViewBinder(a, ironSourceNativeAdAdapter.getNativeAdProperties(jSONObject)), nativeAdSmashListener));
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            JSONObject prepareLoadParams = ironSourceNativeAdAdapter.prepareLoadParams(jSONObject, str);
            C8255OooO0o0.OooOO0o(currentActiveActivity, "activity");
            a.a(currentActiveActivity, prepareLoadParams);
            ironSourceNativeAdAdapter.nativeAd = a;
        } catch (Exception e) {
            nativeAdSmashListener.onNativeAdLoadFailed(new IronSourceError(510, C3038OoooO.OooO0Oo(e, C5436HISPj7KHQ7.SJowARcXwM(e, "IronSourceAdapter loadNativeAd exception "))));
        }
    }

    private final JSONObject prepareLoadParams(JSONObject jSONObject, String str) {
        JSONObject put = new JSONObject().put("demandSourceName", ((IronSourceAdapter) getAdapter()).getDemandSourceName(jSONObject)).put(d9.r, "2").put("inAppBidding", true).put(((IronSourceAdapter) getAdapter()).ADM_KEY, d.b().a(str));
        HashMap<String, String> initParams = ((IronSourceAdapter) getAdapter()).getInitParams();
        C8255OooO0o0.OooOO0o(initParams, "extraParams");
        for (Map.Entry next : initParams.entrySet()) {
            put.put((String) next.getKey(), (String) next.getValue());
        }
        C8255OooO0o0.OooOO0o(put, "loadParams");
        return put;
    }

    public void destroyNativeAd(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        xh xhVar = this.nativeAd;
        if (xhVar != null) {
            xhVar.destroy();
        }
    }

    @Nullable
    public Map<String, Object> getNativeAdBiddingData(@NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        return new HashMap();
    }

    public void initNativeAdForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject jSONObject, @NotNull NativeAdSmashListener nativeAdSmashListener) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        C8255OooO0o0.OooOOO0(nativeAdSmashListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((IronSourceAdapter) getAdapter()).initSDK(str, jSONObject);
        nativeAdSmashListener.onNativeAdInitSuccess();
    }

    public void loadNativeAdForBidding(@NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable String str, @NotNull NativeAdSmashListener nativeAdSmashListener) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        C8255OooO0o0.OooOOO0(nativeAdSmashListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        postOnUIThread(new C3377HISPj7KHQ7((Object) this, (Object) jSONObject, (Object) nativeAdSmashListener, (Object) str, 28));
    }

    public void releaseMemory(@NotNull IronSource.AD_UNIT ad_unit, @Nullable JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
    }
}
