package com.moloco.sdk.publisher;

import android.app.Activity;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BannerActivitySample extends Activity {
    /* access modifiers changed from: private */
    public Banner banner;
    /* access modifiers changed from: private */
    @NotNull
    public final FrameLayout bannerContainer = new FrameLayout(this);

    public void onCreate(@Nullable Bundle bundle, @Nullable PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        setContentView(this.bannerContainer);
        Moloco.createBanner$default("MOLOCO_ADUNIT_ID", (String) null, new BannerActivitySample$onCreate$1(this), 2, (Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
        Banner banner2 = this.banner;
        if (banner2 != null) {
            banner2.destroy();
            Banner banner3 = this.banner;
            if (banner3 != null) {
                ViewParent parent = banner3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    Banner banner4 = this.banner;
                    if (banner4 != null) {
                        viewGroup.removeView(banner4);
                    } else {
                        C8255OooO0o0.Ooooo00("banner");
                        throw null;
                    }
                }
            } else {
                C8255OooO0o0.Ooooo00("banner");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("banner");
            throw null;
        }
    }
}
