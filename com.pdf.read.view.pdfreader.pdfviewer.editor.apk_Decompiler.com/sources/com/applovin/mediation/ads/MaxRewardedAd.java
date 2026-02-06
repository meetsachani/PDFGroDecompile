package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a7;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.MaxRewardedAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class MaxRewardedAd implements MaxFullscreenAdImpl.a {

    /* renamed from: b  reason: collision with root package name */
    private static final Map f3600b = new HashMap();
    private static final Object c = new Object();
    private static WeakReference d = new WeakReference((Object) null);
    private final MaxRewardedAdImpl a;

    private MaxRewardedAd(String str, AppLovinSdk appLovinSdk, Context context) {
        this.a = new MaxRewardedAdImpl(str.trim(), MaxAdFormat.REWARDED, this, "MaxRewardedAd", appLovinSdk.a(), context);
    }

    public static MaxRewardedAd getInstance(String str) {
        return getInstance(str, k.o());
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        synchronized (c) {
            f3600b.remove(this.a.getAdUnitId());
        }
        this.a.destroy();
    }

    public Activity getActivity() {
        this.a.logApiCall("getActivity()");
        return (Activity) d.get();
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public boolean isReady() {
        boolean isReady = this.a.isReady();
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("isReady() " + isReady + " for ad unit id " + this.a.getAdUnitId());
        return isReady;
    }

    public void loadAd() {
        this.a.logApiCall("loadAd()");
        this.a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.a.logApiCall(C2371HISPj7KHQ7.OooO00o("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.a.setExtraParameter(str, str2);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setListener(listener=" + maxRewardedAdListener + ")");
        this.a.setListener(maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        maxRewardedAdImpl.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd(Activity activity) {
        showAd((String) null, activity);
    }

    public String toString() {
        return "" + this.a;
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, Context context) {
        return getInstance(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str, Activity activity) {
        showAd(str, (String) null, activity);
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, AppLovinSdk appLovinSdk, Context context) {
        a.logApiCall("MaxRewardedAd", "getInstance(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        } else if (context == null) {
            throw new IllegalArgumentException("No context specified");
        } else if (appLovinSdk != null) {
            if (context instanceof Activity) {
                d = new WeakReference((Activity) context);
            }
            synchronized (c) {
                try {
                    Map map = f3600b;
                    MaxRewardedAd maxRewardedAd = (MaxRewardedAd) map.get(str);
                    if (maxRewardedAd != null) {
                        return maxRewardedAd;
                    }
                    MaxRewardedAd maxRewardedAd2 = new MaxRewardedAd(str, appLovinSdk, context);
                    map.put(str, maxRewardedAd2);
                    return maxRewardedAd2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new IllegalArgumentException("No sdk specified");
        }
    }

    public void showAd(String str, String str2, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("showAd(placement=", str, ", customData=", str2, ", activity=");
        OooO0oo.append(activity);
        OooO0oo.append(")");
        maxRewardedAdImpl.logApiCall(OooO0oo.toString());
        a7.b(str2, "MaxRewardedAd");
        this.a.showAd(str, str2, activity);
    }

    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd((String) null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd(str, (String) null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("showAd(placement=", str, ", customData=", str2, ", containerView=");
        OooO0oo.append(viewGroup);
        OooO0oo.append(", lifecycle=");
        OooO0oo.append(lifecycle);
        OooO0oo.append(", activity=");
        OooO0oo.append(activity);
        OooO0oo.append(")");
        maxRewardedAdImpl.logApiCall(OooO0oo.toString());
        this.a.showAd(str, str2, viewGroup, lifecycle, activity);
    }

    @Deprecated
    public void showAd() {
        showAd((String) null);
    }

    @Deprecated
    public void showAd(String str) {
        showAd(str, (String) null);
    }

    @Deprecated
    public void showAd(String str, String str2) {
        this.a.logApiCall(C2371HISPj7KHQ7.OooO00o("showAd(placement=", str, ", customData=", str2, ")"));
        a7.b(str2, "MaxRewardedAd");
        this.a.showAd(str, str2, getActivity());
    }

    @Deprecated
    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle) {
        showAd((String) null, viewGroup, lifecycle);
    }

    @Deprecated
    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle) {
        showAd(str, (String) null, viewGroup, lifecycle);
    }

    @Deprecated
    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.a;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("showAd(placement=", str, ", customData=", str2, ", containerView=");
        OooO0oo.append(viewGroup);
        OooO0oo.append(", lifecycle=");
        OooO0oo.append(lifecycle);
        OooO0oo.append(")");
        maxRewardedAdImpl.logApiCall(OooO0oo.toString());
        this.a.showAd(str, str2, viewGroup, lifecycle, getActivity());
    }
}
