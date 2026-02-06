package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.l4  reason: case insensitive filesystem */
public final class C5899l4 extends Lambda implements Function0 {
    public static final C5899l4 a = new C5899l4();

    public C5899l4() {
        super(0);
    }

    public final Object invoke() {
        return new ScheduledThreadPoolExecutor(C5914m4.a, new C5960p5("ExecutorProvider.normal"));
    }
}
