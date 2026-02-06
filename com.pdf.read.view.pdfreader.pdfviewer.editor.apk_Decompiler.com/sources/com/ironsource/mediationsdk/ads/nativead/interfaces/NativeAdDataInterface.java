package com.ironsource.mediationsdk.ads.nativead.interfaces;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import org.jetbrains.annotations.Nullable;

public interface NativeAdDataInterface {

    public static class Image {
        @Nullable
        private final Drawable a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Uri f4926b;

        public Image(@Nullable Drawable drawable, @Nullable Uri uri) {
            this.a = drawable;
            this.f4926b = uri;
        }

        @Nullable
        public final Drawable getDrawable() {
            return this.a;
        }

        @Nullable
        public final Uri getUri() {
            return this.f4926b;
        }
    }

    @Nullable
    String getAdvertiser();

    @Nullable
    String getBody();

    @Nullable
    String getCallToAction();

    @Nullable
    Image getIcon();

    @Nullable
    String getTitle();
}
