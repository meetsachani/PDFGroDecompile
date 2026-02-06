package com.ironsource;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import org.jetbrains.annotations.Nullable;

public interface pm extends NativeAdDataInterface {

    public static final class a extends NativeAdDataInterface.Image {
        public a(@Nullable Drawable drawable, @Nullable Uri uri) {
            super(drawable, uri);
        }
    }
}
