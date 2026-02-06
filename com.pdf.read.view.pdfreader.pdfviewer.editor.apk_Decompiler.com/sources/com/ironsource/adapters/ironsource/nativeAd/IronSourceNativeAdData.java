package com.ironsource.adapters.ironsource.nativeAd;

import android.net.Uri;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.zh;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IronSourceNativeAdData extends AdapterNativeAdData {
    @Nullable
    private final String advertiser;
    @Nullable
    private final String body;
    @Nullable
    private final String callToAction;
    @Nullable
    private final NativeAdDataInterface.Image icon;
    @Nullable
    private final String title;

    public IronSourceNativeAdData(@NotNull zh zhVar) {
        C8255OooO0o0.OooOOO0(zhVar, "nativeAdData");
        this.title = zhVar.n();
        this.advertiser = zhVar.h();
        this.body = zhVar.i();
        this.callToAction = zhVar.j();
        this.icon = new NativeAdDataInterface.Image(zhVar.k(), (Uri) null);
    }

    @Nullable
    public String getAdvertiser() {
        return this.advertiser;
    }

    @Nullable
    public String getBody() {
        return this.body;
    }

    @Nullable
    public String getCallToAction() {
        return this.callToAction;
    }

    @Nullable
    public NativeAdDataInterface.Image getIcon() {
        return this.icon;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }
}
