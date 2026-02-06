package com.facebook.internal;

import com.facebook.internal.ImageDownloader;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.facebook.internal.OooO0oO  reason: case insensitive filesystem */
public final class C3565OooO0oO implements Runnable {
    private final boolean allowCachedRedirects;
    @NotNull
    private final ImageDownloader.RequestKey key;

    public C3565OooO0oO(ImageDownloader.RequestKey requestKey, boolean z) {
        this.key = requestKey;
        this.allowCachedRedirects = z;
    }

    public final void run() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                ImageDownloader.access$readFromCache(ImageDownloader.INSTANCE, this.key, this.allowCachedRedirects);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
