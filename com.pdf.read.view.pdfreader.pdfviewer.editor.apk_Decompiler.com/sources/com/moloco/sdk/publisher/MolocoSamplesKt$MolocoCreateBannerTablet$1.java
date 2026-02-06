package com.moloco.sdk.publisher;

import android.widget.FrameLayout;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

public final class MolocoSamplesKt$MolocoCreateBannerTablet$1 extends Lambda implements Function2<Banner, MolocoAdError.AdCreateError, Unit> {
    final /* synthetic */ FrameLayout $frameLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MolocoSamplesKt$MolocoCreateBannerTablet$1(FrameLayout frameLayout) {
        super(2);
        this.$frameLayout = frameLayout;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Banner) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Banner banner, @Nullable MolocoAdError.AdCreateError adCreateError) {
        if (banner != null) {
            banner.load("bid_response", (AdLoad.Listener) null);
            this.$frameLayout.addView(banner);
            banner.destroy();
            this.$frameLayout.removeView(banner);
        }
    }
}
