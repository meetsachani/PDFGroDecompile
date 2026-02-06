package com.google.ads.mediation.line;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.time.DurationUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class LineSdkFactory {
    @NotNull
    private static final ThreadPoolExecutor BACKGROUND_EXECUTOR;
    @NotNull
    public static final LineSdkFactory INSTANCE;
    private static final int MAX_NUMBER_GENERIC_WORKERS = Integer.MAX_VALUE;
    private static final int MIN_NUMBER_GENERIC_WORKERS = 2;
    private static final long THREAD_KEEP_ALIVE_TIME;
    @NotNull
    private static SdkFactory delegate = new LineSdkFactory$delegate$1();

    static {
        LineSdkFactory lineSdkFactory = new LineSdkFactory();
        INSTANCE = lineSdkFactory;
        int i = C8326HISPj7KHQ7.o0000OO0;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        long cWbN6pumKk = C8328eyd3OXAZgV.cWbN6pumKk(10, durationUnit);
        THREAD_KEEP_ALIVE_TIME = cWbN6pumKk;
        BACKGROUND_EXECUTOR = new ThreadPoolExecutor(2, Integer.MAX_VALUE, C8326HISPj7KHQ7.OooO00o(cWbN6pumKk, durationUnit), TimeUnit.SECONDS, new LinkedBlockingQueue(), lineSdkFactory.newThreadFactory("BG"));
    }

    private LineSdkFactory() {
    }

    private final LineSdkFactory$newThreadFactory$1 newThreadFactory(String str) {
        return new LineSdkFactory$newThreadFactory$1(str);
    }

    @NotNull
    public final ThreadPoolExecutor getBACKGROUND_EXECUTOR$line_release() {
        return BACKGROUND_EXECUTOR;
    }

    @NotNull
    public final SdkFactory getDelegate$line_release() {
        return delegate;
    }

    public final void setDelegate$line_release(@NotNull SdkFactory sdkFactory) {
        C8255OooO0o0.OooOOO0(sdkFactory, "<set-?>");
        delegate = sdkFactory;
    }
}
