package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Looper;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class CrashlyticsWorkers {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static boolean enforcement;
    @NotNull
    public final CrashlyticsWorker common;
    @NotNull
    public final CrashlyticsWorker dataCollect;
    @NotNull
    public final CrashlyticsWorker diskWrite;
    @NotNull
    public final CrashlyticsWorker network;

    public static final class Companion {
        private Companion() {
        }

        private final void checkThread(Function0<Boolean> function0, Function0<String> function02) {
            if (!function0.invoke().booleanValue()) {
                Logger.getLogger().d(function02.invoke());
                getEnforcement();
            }
        }

        public static /* synthetic */ void getEnforcement$annotations() {
        }

        /* access modifiers changed from: private */
        public final String getThreadName() {
            return Thread.currentThread().getName();
        }

        /* access modifiers changed from: private */
        public final boolean isBackgroundThread() {
            String threadName = getThreadName();
            C8255OooO0o0.OooOO0o(threadName, "threadName");
            return OooOO0.o0Oo0oo(threadName, "Firebase Background Thread #", false);
        }

        /* access modifiers changed from: private */
        public final boolean isBlockingThread() {
            String threadName = getThreadName();
            C8255OooO0o0.OooOO0o(threadName, "threadName");
            return OooOO0.o0Oo0oo(threadName, "Firebase Blocking Thread #", false);
        }

        /* access modifiers changed from: private */
        public final boolean isNotMainThread() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        public final void checkBackgroundThread() {
            checkThread(new CrashlyticsWorkers$Companion$checkBackgroundThread$1(this), CrashlyticsWorkers$Companion$checkBackgroundThread$2.INSTANCE);
        }

        public final void checkBlockingThread() {
            checkThread(new CrashlyticsWorkers$Companion$checkBlockingThread$1(this), CrashlyticsWorkers$Companion$checkBlockingThread$2.INSTANCE);
        }

        public final void checkNotMainThread() {
            checkThread(new CrashlyticsWorkers$Companion$checkNotMainThread$1(this), CrashlyticsWorkers$Companion$checkNotMainThread$2.INSTANCE);
        }

        public final boolean getEnforcement() {
            return CrashlyticsWorkers.enforcement;
        }

        public final void setEnforcement(boolean z) {
            CrashlyticsWorkers.enforcement = z;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public CrashlyticsWorkers(@NotNull ExecutorService executorService, @NotNull ExecutorService executorService2) {
        C8255OooO0o0.OooOOO0(executorService, "backgroundExecutorService");
        C8255OooO0o0.OooOOO0(executorService2, "blockingExecutorService");
        this.common = new CrashlyticsWorker(executorService);
        this.diskWrite = new CrashlyticsWorker(executorService);
        this.dataCollect = new CrashlyticsWorker(executorService);
        this.network = new CrashlyticsWorker(executorService2);
    }

    public static final void checkBackgroundThread() {
        Companion.checkBackgroundThread();
    }

    public static final void checkBlockingThread() {
        Companion.checkBlockingThread();
    }

    public static final void checkNotMainThread() {
        Companion.checkNotMainThread();
    }

    public static final boolean getEnforcement() {
        return Companion.getEnforcement();
    }

    public static final void setEnforcement(boolean z) {
        Companion.setEnforcement(z);
    }
}
