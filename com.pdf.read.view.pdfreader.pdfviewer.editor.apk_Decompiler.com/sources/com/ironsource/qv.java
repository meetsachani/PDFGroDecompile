package com.ironsource;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class qv {
    @NotNull
    public static final qv a = new qv();

    private qv() {
    }

    public final int a() {
        return on.s.d().f().k();
    }

    @NotNull
    public final LevelPlayAdSize b(@Nullable String str, int i, int i2) {
        if (str == null || str.length() == 0 || C8255OooO0o0.OooO0o(str, l.f)) {
            return LevelPlayAdSize.Companion.createCustomSize(i, i2);
        }
        return C8255OooO0o0.OooO0o(str, l.c) ? LevelPlayAdSize.MEDIUM_RECTANGLE : LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(str);
    }

    @Nullable
    public final String c(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return b4.g(context);
    }

    @NotNull
    public final ConcurrentHashMap<String, List<String>> d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(c.b().d());
        concurrentHashMap.putAll(xk.b().c());
        return concurrentHashMap;
    }

    public final boolean e() {
        return IronSource.isInterstitialReady();
    }

    public final boolean f() {
        return IronSource.isRewardedVideoAvailable();
    }

    public final void g() {
        IronSource.loadInterstitial();
    }

    public final void h() {
        IronSource.loadRewardedVideo();
    }

    public final void i() {
        p.j().P();
    }

    @NotNull
    public final ISBannerSize a(@Nullable String str, int i, int i2) {
        return new ISBannerSize(str, i, i2);
    }

    @Nullable
    public final String b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return b4.b(context, c(context));
    }

    @NotNull
    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            ConcurrentHashMap<String, AdapterBaseWrapper> e = c.b().e();
            C8255OooO0o0.OooOO0o(e, "networkAdaptersMap");
            for (Map.Entry next : e.entrySet()) {
                if (((AdapterBaseWrapper) next.getValue()).getAdapterBaseInterface() != null) {
                    qv qvVar = a;
                    Object key = next.getKey();
                    C8255OooO0o0.OooOO0o(key, "entry.key");
                    String a2 = qvVar.a((String) key);
                    AdapterBaseInterface adapterBaseInterface = ((AdapterBaseWrapper) next.getValue()).getAdapterBaseInterface();
                    C8255OooO0o0.OooOO0o(adapterBaseInterface, "entry.value.adapterBaseInterface");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    C8255OooO0o0.OooOO0o(adapterVersion, "adapterBaseInterface.adapterVersion");
                    jSONObject.putOpt(a2, qvVar.a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
        }
        return jSONObject;
    }

    @NotNull
    public final IronSourceBannerLayout a(@NotNull Activity activity, @NotNull ISBannerSize iSBannerSize) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(iSBannerSize, "size");
        IronSourceBannerLayout b2 = p.j().b(activity, iSBannerSize);
        C8255OooO0o0.OooOO0o(b2, "getInstance().createBanner(activity, size)");
        return b2;
    }

    @NotNull
    public final JSONObject b() {
        JSONObject b2 = ke.a().b();
        C8255OooO0o0.OooOO0o(b2, "getProperties().toJSON()");
        return b2;
    }

    @Nullable
    public final String a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return b4.a(context, c(context));
    }

    public final void b(@Nullable Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo(activity);
        } else {
            IronSource.showRewardedVideo();
        }
    }

    @NotNull
    public final String a(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    public final void b(@Nullable IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.loadBanner(ironSourceBannerLayout);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r1 = r1.getPlacementName();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(@org.jetbrains.annotations.Nullable com.ironsource.mediationsdk.model.Placement r1) {
        /*
            r0 = this;
            if (r1 == 0) goto L_0x0008
            java.lang.String r1 = r1.getPlacementName()
            if (r1 != 0) goto L_0x000d
        L_0x0008:
            java.lang.String r1 = new java.lang.String
            r1.<init>()
        L_0x000d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qv.a(com.ironsource.mediationsdk.model.Placement):java.lang.String");
    }

    public final void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        IronLog.INTERNAL.error(str);
    }

    @NotNull
    public final JSONObject a(boolean z) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z);
        C8255OooO0o0.OooOO0o(mediationAdditionalData, "getMediationAdditionalData(isDemandOnlyMode)");
        return mediationAdditionalData;
    }

    public final void a(@Nullable Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial(activity);
        } else {
            IronSource.showInterstitial();
        }
    }

    public final void a(@NotNull ac acVar, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(acVar, NotificationCompat.CATEGORY_EVENT);
        C8255OooO0o0.OooOOO0(jSONObject, "data");
        ds.i().a(new zb(acVar, jSONObject));
    }

    public final void a(@NotNull IronSource.AD_UNIT ad_unit, @NotNull jv jvVar) {
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        p.j().a(ad_unit, jvVar);
    }

    public final void a(@Nullable IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.destroyBanner(ironSourceBannerLayout);
    }

    public final void a(@Nullable LevelPlayBannerListener levelPlayBannerListener) {
        t5.a().b(levelPlayBannerListener);
    }

    public final void a(@Nullable LevelPlayInterstitialListener levelPlayInterstitialListener) {
        ah.a().b(levelPlayInterstitialListener);
    }

    public final void a(@Nullable LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        fr.a().b(levelPlayRewardedVideoBaseListener);
    }

    public final boolean a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(networkSettings, "networkSettings");
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        return networkSettings.isBidder(ad_unit);
    }

    private final JSONObject a(String str, String str2) {
        return new JSONObject(HISPj7KHQ7.SJowARcXwM(new Pair(gv.f4802b, str), new Pair("sdkVersion", str2)));
    }

    @NotNull
    public final String a(@NotNull String str) {
        String str2;
        List o0000OO;
        C8255OooO0o0.OooOOO0(str, "key");
        try {
            if (OooOO0.o0Oo0oo(str, "-", false)) {
                str2 = (String) oOOO0O0O.oO0oO0.OooOO0.o000OO(OooOO0.o0000OO(str, new String[]{"-"}, 0, 6));
                if (OooOO0.o0Oo0oo(str2, "_", false)) {
                    o0000OO = OooOO0.o0000OO(str2, new String[]{"_"}, 0, 6);
                }
                return str2;
            } else if (!OooOO0.o0Oo0oo(str, "_", false)) {
                return str;
            } else {
                o0000OO = OooOO0.o0000OO(str, new String[]{"_"}, 0, 6);
            }
            str2 = (String) oOOO0O0O.oO0oO0.OooOO0.o00000oO(o0000OO);
            return str2;
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.getMessage());
            return str;
        }
    }
}
