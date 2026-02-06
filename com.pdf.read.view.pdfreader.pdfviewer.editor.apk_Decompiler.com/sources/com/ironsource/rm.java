package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class rm extends FrameLayout implements NativeAdViewBinderInterface {
    @NotNull
    private final NativeAdViewHolder a = new NativeAdViewHolder();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rm(@NotNull Context context) {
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

    public void setTitleView(@Nullable View view) {
        this.a.setTitleView(view);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rm(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final void a(ViewGroup viewGroup, List<? extends View> list) {
        for (View addView : list) {
            viewGroup.addView(addView);
        }
    }

    public final void a(@NotNull om omVar) {
        C8255OooO0o0.OooOOO0(omVar, "nativeAd");
        List<View> a2 = a((ViewGroup) this);
        removeAllViews();
        FrameLayout frameLayout = new FrameLayout(getContext());
        a(frameLayout, a2);
        AdapterNativeAdViewBinder f = omVar.f();
        if (f != null) {
            f.setBodyView(this.a.getBodyView());
            f.setMediaView(this.a.getMediaView());
            f.setCallToActionView(this.a.getCallToActionView());
            f.setTitleView(this.a.getTitleView());
            f.setIconView(this.a.getIconView());
            f.setAdvertiserView(this.a.getAdvertiserView());
            f.setNativeAdView(frameLayout);
            addView(f.getNetworkNativeAdView());
        }
    }
}
