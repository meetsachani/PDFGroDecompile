package com.ironsource.mediationsdk.adunit.adapter.internal.nativead;

import android.view.View;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AdapterNativeAdViewBinder implements AdapterNativeAdViewBinderInterface {
    @NotNull
    private final NativeAdViewHolder nativeAdViewHolder = new NativeAdViewHolder();

    @NotNull
    public final NativeAdViewHolder getNativeAdViewHolder() {
        return this.nativeAdViewHolder;
    }

    public void setAdvertiserView(@Nullable View view) {
        this.nativeAdViewHolder.setAdvertiserView(view);
    }

    public void setBodyView(@Nullable View view) {
        this.nativeAdViewHolder.setBodyView(view);
    }

    public void setCallToActionView(@Nullable View view) {
        this.nativeAdViewHolder.setCallToActionView(view);
    }

    public void setIconView(@Nullable View view) {
        this.nativeAdViewHolder.setIconView(view);
    }

    public void setMediaView(@Nullable LevelPlayMediaView levelPlayMediaView) {
        this.nativeAdViewHolder.setMediaView(levelPlayMediaView);
    }

    public void setTitleView(@Nullable View view) {
        this.nativeAdViewHolder.setTitleView(view);
    }
}
