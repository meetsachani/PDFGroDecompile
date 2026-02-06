package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;

public class er {

    /* renamed from: b  reason: collision with root package name */
    private static er f4742b;
    private final ConcurrentHashMap<String, NetworkSettings> a = new ConcurrentHashMap<>();

    private er() {
    }

    public static synchronized er c() {
        er erVar;
        synchronized (er.class) {
            try {
                if (f4742b == null) {
                    f4742b = new er();
                }
                erVar = f4742b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return erVar;
    }

    public HashSet<String> a(String str, String str2) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            for (NetworkSettings next : this.a.values()) {
                if (next.getProviderTypeForReflection().equals(str)) {
                    if (next.getRewardedVideoSettings() != null && next.getRewardedVideoSettings().length() > 0 && !TextUtils.isEmpty(next.getRewardedVideoSettings().optString(str2))) {
                        hashSet.add(next.getRewardedVideoSettings().optString(str2));
                    }
                    if (next.getInterstitialSettings() != null && next.getInterstitialSettings().length() > 0 && !TextUtils.isEmpty(next.getInterstitialSettings().optString(str2))) {
                        hashSet.add(next.getInterstitialSettings().optString(str2));
                    }
                    if (next.getBannerSettings() != null && next.getBannerSettings().length() > 0 && !TextUtils.isEmpty(next.getBannerSettings().optString(str2))) {
                        hashSet.add(next.getBannerSettings().optString(str2));
                    }
                    if (next.getNativeAdSettings() != null && next.getNativeAdSettings().length() > 0 && !TextUtils.isEmpty(next.getNativeAdSettings().optString(str2))) {
                        hashSet.add(next.getNativeAdSettings().optString(str2));
                    }
                }
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
        }
        return hashSet;
    }

    public NetworkSettings b(String str) {
        NetworkSettings networkSettings = this.a.get(str);
        if (networkSettings != null) {
            return networkSettings;
        }
        NetworkSettings networkSettings2 = new NetworkSettings(str);
        a(networkSettings2);
        return networkSettings2;
    }

    public ConcurrentHashMap<String, NetworkSettings> d() {
        return this.a;
    }

    public void a() {
        this.a.clear();
    }

    public void b() {
        for (NetworkSettings next : this.a.values()) {
            if (next.isMultipleInstances() && !TextUtils.isEmpty(next.getProviderTypeForReflection())) {
                NetworkSettings b2 = b(next.getProviderDefaultInstance());
                next.setApplicationSettings(IronSourceUtils.mergeJsons(next.getApplicationSettings(), b2.getApplicationSettings()));
                next.setInterstitialSettings(IronSourceUtils.mergeJsons(next.getInterstitialSettings(), b2.getInterstitialSettings()));
                next.setRewardedVideoSettings(IronSourceUtils.mergeJsons(next.getRewardedVideoSettings(), b2.getRewardedVideoSettings()));
                next.setBannerSettings(IronSourceUtils.mergeJsons(next.getBannerSettings(), b2.getBannerSettings()));
                next.setNativeAdSettings(IronSourceUtils.mergeJsons(next.getNativeAdSettings(), b2.getNativeAdSettings()));
            }
        }
    }

    @Nullable
    public NetworkSettings c(String str) {
        for (NetworkSettings next : this.a.values()) {
            if ("IronSource".equals(next.getProviderTypeForReflection()) && str.equalsIgnoreCase(next.getSubProviderId())) {
                return next;
            }
        }
        return new NetworkSettings(str);
    }

    public void a(NetworkSettings networkSettings) {
        if (networkSettings != null && !TextUtils.isEmpty(networkSettings.getProviderName())) {
            this.a.put(networkSettings.getProviderName(), networkSettings);
        }
    }

    public boolean a(String str) {
        return this.a.containsKey(str);
    }
}
