package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.ec  reason: case insensitive filesystem */
public final class C5802ec extends Lambda implements Function0 {
    public static final C5802ec a = new C5802ec();

    public C5802ec() {
        super(0);
    }

    public final Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
