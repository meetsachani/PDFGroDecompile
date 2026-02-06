package com.bumptech.glide.load;

import oOOO0O0O.o0OoO00O.C4732Wja3o2vx62;

public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);
    
    private final boolean hasAlpha;

    private ImageHeaderParser$ImageType(boolean z) {
        this.hasAlpha = z;
    }

    public boolean hasAlpha() {
        return this.hasAlpha;
    }

    public boolean isWebp() {
        int i = C4732Wja3o2vx62.HISPj7KHQ7[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
