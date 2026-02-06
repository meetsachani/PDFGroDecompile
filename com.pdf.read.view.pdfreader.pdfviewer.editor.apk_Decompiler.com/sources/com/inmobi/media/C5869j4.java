package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.j4  reason: case insensitive filesystem */
public final class C5869j4 extends Lambda implements Function0 {
    public static final C5869j4 a = new C5869j4();

    public C5869j4() {
        super(0);
    }

    public final Object invoke() {
        int i = C5914m4.a;
        return new ScheduledThreadPoolExecutor(5, new C5960p5("ExecutorProvider.high"));
    }
}
