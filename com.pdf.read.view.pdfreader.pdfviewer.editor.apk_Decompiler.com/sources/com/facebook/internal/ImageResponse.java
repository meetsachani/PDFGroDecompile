package com.facebook.internal;

import android.graphics.Bitmap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImageResponse {
    @Nullable
    private final Bitmap bitmap;
    @Nullable
    private final Exception error;
    private final boolean isCachedRedirect;
    @NotNull
    private final ImageRequest request;

    public ImageResponse(@NotNull ImageRequest imageRequest, @Nullable Exception exc, boolean z, @Nullable Bitmap bitmap2) {
        C8255OooO0o0.OooOOO0(imageRequest, "request");
        this.request = imageRequest;
        this.error = exc;
        this.isCachedRedirect = z;
        this.bitmap = bitmap2;
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final ImageRequest getRequest() {
        return this.request;
    }

    public final boolean isCachedRedirect() {
        return this.isCachedRedirect;
    }
}
