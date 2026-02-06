package com.inmobi.media;

import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.h8  reason: case insensitive filesystem */
public abstract class C5843h8 extends PublisherCallbacks {
    @NotNull
    private WeakReference<InMobiNative> a;

    public C5843h8(InMobiNative inMobiNative) {
        C8255OooO0o0.OooOOO0(inMobiNative, "inMobiNative");
        this.a = new WeakReference<>(inMobiNative);
    }

    @NotNull
    public final WeakReference<InMobiNative> getNativeRef() {
        return this.a;
    }

    public void onImraidLog(@NotNull String str) {
        C6032u7 mPubListener;
        C8255OooO0o0.OooOOO0(str, "log");
        InMobiNative inMobiNative = this.a.get();
        if (inMobiNative != null && (mPubListener = inMobiNative.getMPubListener()) != null) {
            mPubListener.a((Object) inMobiNative, str);
        }
    }

    public final void setNativeRef(@NotNull WeakReference<InMobiNative> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.a = weakReference;
    }
}
