package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import org.jetbrains.annotations.Nullable;

public final class sn {
    @Nullable
    private AdapterNativeAdViewBinder a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private AdapterNativeAdData f5223b;

    @Nullable
    public final AdapterNativeAdData a() {
        return this.f5223b;
    }

    @Nullable
    public final AdapterNativeAdViewBinder b() {
        return this.a;
    }

    public final void a(@Nullable AdapterNativeAdData adapterNativeAdData) {
        this.f5223b = adapterNativeAdData;
    }

    public final void a(@Nullable AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.a = adapterNativeAdViewBinder;
    }
}
