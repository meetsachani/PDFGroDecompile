package com.ironsource.mediationsdk.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeAdLayout extends FrameLayout implements NativeAdViewBinderInterface {
    @NotNull
    private final NativeAdViewHolder a = new NativeAdViewHolder();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAdLayout(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final List<View> a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            C8255OooO0o0.OooOO0o(childAt, "child");
            arrayList.add(childAt);
        }
        return arrayList;
    }

    public final void registerNativeAdViews(@NotNull LevelPlayNativeAd levelPlayNativeAd) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "nativeAd");
        List<View> a2 = a(this);
        removeAllViews();
        FrameLayout frameLayout = new FrameLayout(getContext());
        a(frameLayout, a2);
        AdapterNativeAdViewBinder nativeAdViewBinder = levelPlayNativeAd.getNativeAdViewBinder();
        if (nativeAdViewBinder != null) {
            nativeAdViewBinder.setBodyView(this.a.getBodyView());
            nativeAdViewBinder.setMediaView(this.a.getMediaView());
            nativeAdViewBinder.setCallToActionView(this.a.getCallToActionView());
            nativeAdViewBinder.setTitleView(this.a.getTitleView());
            nativeAdViewBinder.setIconView(this.a.getIconView());
            nativeAdViewBinder.setAdvertiserView(this.a.getAdvertiserView());
            nativeAdViewBinder.setNativeAdView(frameLayout);
            addView(nativeAdViewBinder.getNetworkNativeAdView());
        }
    }

    public void setAdvertiserView(@Nullable View view) {
        this.a.setAdvertiserView(view);
    }

    public void setBodyView(@Nullable View view) {
        this.a.setBodyView(view);
    }

    public void setCallToActionView(@Nullable View view) {
        this.a.setCallToActionView(view);
    }

    public void setIconView(@Nullable View view) {
        this.a.setIconView(view);
    }

    public void setMediaView(@Nullable LevelPlayMediaView levelPlayMediaView) {
        this.a.setMediaView(levelPlayMediaView);
    }

    @C8197BsUTWEAMAI
    public final void setNativeAd(@NotNull LevelPlayNativeAd levelPlayNativeAd) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "nativeAd");
        registerNativeAdViews(levelPlayNativeAd);
    }

    public void setTitleView(@Nullable View view) {
        this.a.setTitleView(view);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAdLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final void a(ViewGroup viewGroup, List<? extends View> list) {
        for (View addView : list) {
            viewGroup.addView(addView);
        }
    }
}
