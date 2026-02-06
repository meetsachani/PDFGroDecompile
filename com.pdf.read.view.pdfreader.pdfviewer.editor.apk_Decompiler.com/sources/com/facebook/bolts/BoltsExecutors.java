package com.facebook.bolts;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class BoltsExecutors {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final BoltsExecutors INSTANCE = new BoltsExecutors();
    /* access modifiers changed from: private */
    @NotNull
    public final ExecutorService background;
    /* access modifiers changed from: private */
    @NotNull
    public final Executor immediate;
    /* access modifiers changed from: private */
    @NotNull
    public final ScheduledExecutorService scheduled;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final boolean access$isAndroidRuntime(Companion companion) {
            companion.getClass();
            String property = System.getProperty("java.runtime.name");
            if (property == null) {
                return false;
            }
            Locale locale = Locale.US;
            return OooOO0.o0Oo0oo(OooOOO0.OooO0o(locale, "US", property, locale, "this as java.lang.String).toLowerCase(locale)"), "android", false);
        }

        @NotNull
        public final ExecutorService background() {
            return BoltsExecutors.INSTANCE.background;
        }

        @NotNull
        public final Executor immediate$facebook_bolts_release() {
            return BoltsExecutors.INSTANCE.immediate;
        }

        @NotNull
        public final ScheduledExecutorService scheduled$facebook_bolts_release() {
            return BoltsExecutors.INSTANCE.scheduled;
        }
    }

    public BoltsExecutors() {
        ExecutorService executorService;
        if (!Companion.access$isAndroidRuntime(Companion)) {
            executorService = Executors.newCachedThreadPool();
            C8255OooO0o0.OooOO0o(executorService, "newCachedThreadPool()");
        } else {
            executorService = AndroidExecutors.Companion.newCachedThreadPool();
        }
        this.background = executorService;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this.scheduled = newSingleThreadScheduledExecutor;
        this.immediate = new Wja3o2vx62();
    }

    @NotNull
    public static final ExecutorService background() {
        return Companion.background();
    }

    @NotNull
    public static final Executor immediate$facebook_bolts_release() {
        return Companion.immediate$facebook_bolts_release();
    }

    @NotNull
    public static final ScheduledExecutorService scheduled$facebook_bolts_release() {
        return Companion.scheduled$facebook_bolts_release();
    }
}
