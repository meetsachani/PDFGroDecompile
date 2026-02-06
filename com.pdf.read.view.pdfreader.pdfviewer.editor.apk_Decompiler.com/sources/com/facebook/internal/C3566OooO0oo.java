package com.facebook.internal;

import com.facebook.internal.ImageDownloader;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.facebook.internal.OooO0oo  reason: case insensitive filesystem */
public final class C3566OooO0oo implements Runnable {
    @NotNull
    private final ImageDownloader.RequestKey key;

    public C3566OooO0oo(ImageDownloader.RequestKey requestKey) {
        C8255OooO0o0.OooOOO0(requestKey, "key");
        this.key = requestKey;
    }

    public final void run() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                ImageDownloader.access$download(ImageDownloader.INSTANCE, this.key);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
