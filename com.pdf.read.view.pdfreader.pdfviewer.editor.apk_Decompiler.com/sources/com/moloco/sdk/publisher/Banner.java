package com.moloco.sdk.publisher;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Banner extends FrameLayout implements AdLoad, Destroyable {
    public static final int $stable = 8;
    @NotNull
    private final C8491OoooOO0 _isViewShown;
    @Nullable
    private BannerAdShowListener adShowListener;
    @NotNull
    private final C8501OooooOo isViewShown;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        setTag("MolocoBannerView");
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this._isViewShown = HISPj7KHQ7;
        this.isViewShown = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
    }

    @Nullable
    public BannerAdShowListener getAdShowListener() {
        return this.adShowListener;
    }

    @NotNull
    public C8501OooooOo isViewShown() {
        return this.isViewShown;
    }

    public void onVisibilityChanged(@NotNull View view, int i) {
        C8255OooO0o0.OooOOO0(view, "changedView");
        C8491OoooOO0 ooooOO0 = this._isViewShown;
        Boolean valueOf = Boolean.valueOf(view.isShown());
        C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
    }

    public void setAdShowListener(@Nullable BannerAdShowListener bannerAdShowListener) {
        this.adShowListener = bannerAdShowListener;
    }
}
