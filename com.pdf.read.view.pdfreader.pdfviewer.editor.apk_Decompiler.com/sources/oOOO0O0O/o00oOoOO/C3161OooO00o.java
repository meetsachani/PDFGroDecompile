package oOOO0O0O.o00oOoOO;

import coil.decode.ExifOrientationPolicy;

/* renamed from: oOOO0O0O.o00oOoOO.OooO00o  reason: case insensitive filesystem */
public final class C3161OooO00o {
    private final boolean addLastModifiedToFileCacheKey = true;
    private final ExifOrientationPolicy bitmapFactoryExifOrientationPolicy;
    private final int bitmapFactoryMaxParallelism = 4;
    private final boolean networkObserverEnabled = true;
    private final boolean respectCacheHeaders = true;

    public C3161OooO00o() {
        ExifOrientationPolicy exifOrientationPolicy = ExifOrientationPolicy.RESPECT_PERFORMANCE;
        this.bitmapFactoryExifOrientationPolicy = exifOrientationPolicy;
    }

    public final boolean BsUTWEAMAI() {
        return this.respectCacheHeaders;
    }

    public final boolean DxDJysLV5r() {
        return this.networkObserverEnabled;
    }

    public final boolean HISPj7KHQ7() {
        return this.addLastModifiedToFileCacheKey;
    }

    public final ExifOrientationPolicy Wja3o2vx62() {
        return this.bitmapFactoryExifOrientationPolicy;
    }

    public final int eyd3OXAZgV() {
        return this.bitmapFactoryMaxParallelism;
    }
}
