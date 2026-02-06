package com.google.ads.mediation.inmobi;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.formats.NativeAd;

class InMobiNativeMappedImage extends NativeAd.Image {
    private final Drawable inMobiDrawable;
    private final Uri inMobiImageUri;
    private final double inMobiScale;

    public InMobiNativeMappedImage(Drawable drawable, Uri uri, double d) {
        this.inMobiDrawable = drawable;
        this.inMobiImageUri = uri;
        this.inMobiScale = d;
    }

    @NonNull
    public Drawable getDrawable() {
        return this.inMobiDrawable;
    }

    public double getScale() {
        return this.inMobiScale;
    }

    @NonNull
    public Uri getUri() {
        return this.inMobiImageUri;
    }
}
