package com.ironsource.mediationsdk;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.a8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.tk;
import java.lang.ref.WeakReference;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public abstract class a<Listener extends AdapterAdListener> extends BaseAdAdapter<u, Listener> implements AdapterAdFullScreenInterface<Listener>, AdapterBannerInterface<Listener>, AdapterNativeAdInterface<Listener>, AdapterBindAdViewInterface, a8 {
    protected AbstractAdapter a;

    /* renamed from: b  reason: collision with root package name */
    protected WeakReference<Listener> f4921b = new WeakReference<>((Object) null);

    public a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        super(ad_unit, networkSettings, uuid);
        this.a = abstractAdapter;
    }

    public static a<?> a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return new z(abstractAdapter, networkSettings, uuid);
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return new o(abstractAdapter, networkSettings, uuid);
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return new j(abstractAdapter, networkSettings, uuid);
        }
        if (ad_unit == IronSource.AD_UNIT.NATIVE_AD) {
            return new t(abstractAdapter, networkSettings, uuid);
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.error("ad unit not supported - " + ad_unit);
        return null;
    }

    private void b(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Method '", str, "' is not supported for ");
        OooOOO0.append(getClass().getName());
        ironLog.error(a(OooOOO0.toString()));
    }

    public abstract void a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData);

    public abstract IronSource.AD_UNIT b();

    public boolean c(JSONObject jSONObject) {
        b("isAdAvailable");
        return false;
    }

    public void collectBiddingData(@NotNull AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        a(tk.a(adData.getConfiguration()), tk.a(adData.getAdUnitData()), biddingDataCallback);
    }

    public void d(JSONObject jSONObject) {
        b("onAdViewWillBind");
    }

    public void destroyAd(@NotNull AdData adData) {
        a(tk.a(adData.getConfiguration()));
    }

    public void disposeAd(@NotNull AdData adData) {
        b(tk.a(adData.getConfiguration()));
    }

    public void e(JSONObject jSONObject) {
        b("onAdViewWillBind");
    }

    public void f(JSONObject jSONObject) {
        b("showAd");
    }

    public boolean isAdAvailable(@NotNull AdData adData) {
        return c(tk.a(adData.getConfiguration()));
    }

    public void loadAd(@NotNull AdData adData, @NotNull Activity activity, @NotNull ISBannerSize iSBannerSize, @NotNull Listener listener) {
        a(adData, listener);
    }

    public void onAdViewBound(@NotNull AdData adData) {
        d(tk.a(adData.getConfiguration()));
    }

    public void onAdViewWillBind(@NotNull AdData adData) {
        e(tk.a(adData.getConfiguration()));
    }

    public void releaseMemory() {
        IronLog.INTERNAL.verbose(a());
        AbstractAdapter abstractAdapter = this.a;
        if (abstractAdapter != null) {
            abstractAdapter.releaseMemory(b(), new JSONObject());
            this.a = null;
        }
    }

    public void showAd(@NotNull AdData adData, @NotNull Listener listener) {
        this.f4921b = new WeakReference<>(listener);
        f(tk.a(adData.getConfiguration()));
    }

    public String a() {
        return a((String) null);
    }

    public void loadAd(@NotNull AdData adData, @NotNull Activity activity, @NotNull Listener listener) {
        a(adData, listener);
    }

    public String a(String str) {
        String ad_unit = b().toString();
        return TextUtils.isEmpty(str) ? ad_unit : C0810OooO0o.OooO0oo(ad_unit, " - ", str);
    }

    public void b(JSONObject jSONObject) {
        b("disposeAd");
    }

    private void a(@NotNull AdData adData, @NotNull Listener listener) {
        this.f4921b = new WeakReference<>(listener);
        a(tk.a(adData.getConfiguration()), tk.a(adData.getAdUnitData()), adData);
    }

    public void a(JSONObject jSONObject) {
        b("destroyAd");
    }

    public void a(JSONObject jSONObject, JSONObject jSONObject2, @NotNull BiddingDataCallback biddingDataCallback) {
        b("collectBiddingData");
    }
}
