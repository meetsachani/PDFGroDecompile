package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class H2 extends Lambda implements Function0 {
    public static final H2 a = new H2();

    public H2() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        HandlerThread handlerThread = new HandlerThread(K2.b());
        C5974q4.a(handlerThread, K2.b());
        Looper looper = handlerThread.getLooper();
        C8255OooO0o0.OooOO0o(looper, "getLooper(...)");
        return new E2(looper);
    }
}
