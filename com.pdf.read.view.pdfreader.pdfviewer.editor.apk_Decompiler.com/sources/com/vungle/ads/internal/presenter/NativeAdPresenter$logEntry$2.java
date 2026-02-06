package com.vungle.ads.internal.presenter;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import org.jetbrains.annotations.Nullable;

public final class NativeAdPresenter$logEntry$2 extends Lambda implements Function0<C7753OooO0oO> {
    final /* synthetic */ NativeAdPresenter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAdPresenter$logEntry$2(NativeAdPresenter nativeAdPresenter) {
        super(0);
        this.this$0 = nativeAdPresenter;
    }

    @Nullable
    public final C7753OooO0oO invoke() {
        C7449OooOo0 access$getAdvertisement$p = this.this$0.advertisement;
        if (access$getAdvertisement$p != null) {
            return access$getAdvertisement$p.getLogEntry$vungle_ads_release();
        }
        return null;
    }
}
