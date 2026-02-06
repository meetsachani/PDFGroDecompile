package com.ironsource.adapters.ironsource.nativeAd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.bi;
import com.ironsource.ci;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.mediation.R;
import com.ironsource.yh;
import com.ironsource.zh;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IronSourceNativeAdViewBinder extends AdapterNativeAdViewBinder {
    @NotNull
    private final bi nativeAd;
    @NotNull
    private final NativeAdProperties nativeAdProperties;
    @Nullable
    private yh networkNativeAdView;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition[] r0 = com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition r1 = com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition r1 = com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition r1 = com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition.BOTTOM_LEFT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition r1 = com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition.BOTTOM_RIGHT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdViewBinder.WhenMappings.<clinit>():void");
        }
    }

    public IronSourceNativeAdViewBinder(@NotNull bi biVar, @NotNull NativeAdProperties nativeAdProperties2) {
        C8255OooO0o0.OooOOO0(biVar, "nativeAd");
        C8255OooO0o0.OooOOO0(nativeAdProperties2, "nativeAdProperties");
        this.nativeAd = biVar;
        this.nativeAdProperties = nativeAdProperties2;
    }

    private final FrameLayout.LayoutParams getPrivacyIconLayoutParams() {
        int i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.nativeAdProperties.getAdOptionsPosition().ordinal()];
        if (i2 == 1) {
            i = 51;
        } else if (i2 == 2) {
            i = 53;
        } else if (i2 == 3) {
            i = 83;
        } else if (i2 == 4) {
            i = 85;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        layoutParams.gravity = i;
        return layoutParams;
    }

    public void setNativeAdView(@Nullable View view) {
        if (view == null) {
            IronLog.INTERNAL.error("nativeAdView is null");
        } else if (this.nativeAd.b() == null) {
            IronLog.INTERNAL.error("nativeAd.adData is null");
        } else {
            LevelPlayMediaView mediaView = getNativeAdViewHolder().getMediaView();
            if (mediaView != null) {
                zh b2 = this.nativeAd.b();
                C8255OooO0o0.OooOO0(b2);
                WebView l = b2.l();
                if (l != null) {
                    mediaView.addView(l, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            zh b3 = this.nativeAd.b();
            C8255OooO0o0.OooOO0(b3);
            View m = b3.m();
            m.setId(R.id.privacy_icon_button);
            m.setLayoutParams(getPrivacyIconLayoutParams());
            Context context = view.getContext();
            C8255OooO0o0.OooOO0o(context, "context");
            yh yhVar = new yh(context);
            yhVar.addView(view);
            yhVar.addView(m);
            this.networkNativeAdView = yhVar;
            yh networkNativeAdView2 = getNetworkNativeAdView();
            C8255OooO0o0.OooOO0(networkNativeAdView2);
            this.nativeAd.a(new ci(networkNativeAdView2, getNativeAdViewHolder().getTitleView(), getNativeAdViewHolder().getAdvertiserView(), getNativeAdViewHolder().getIconView(), getNativeAdViewHolder().getBodyView(), getNativeAdViewHolder().getMediaView(), getNativeAdViewHolder().getCallToActionView(), m));
        }
    }

    @Nullable
    public yh getNetworkNativeAdView() {
        return this.networkNativeAdView;
    }
}
