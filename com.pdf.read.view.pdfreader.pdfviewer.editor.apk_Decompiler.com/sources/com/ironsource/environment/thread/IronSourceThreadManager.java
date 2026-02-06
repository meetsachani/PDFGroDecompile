package com.ironsource.environment.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ironsource.gk;
import com.ironsource.ls;
import com.ironsource.q9;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class IronSourceThreadManager {
    @NotNull
    public static final IronSourceThreadManager INSTANCE = new IronSourceThreadManager();
    private static boolean a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Handler f4739b = new Handler(Looper.getMainLooper());
    @NotNull
    private static final Handler c;
    @NotNull
    private static final gk d;
    @NotNull
    private static final gk e;
    @NotNull
    private static final gk f;
    @NotNull
    private static final C8218SJowARcXwM g = HISPj7KHQ7.Wja3o2vx62(a.a);
    @NotNull
    private static final C8218SJowARcXwM h = HISPj7KHQ7.Wja3o2vx62(b.a);

    public static final class a extends Lambda implements Function0<ls> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final ls invoke() {
            return new ls(0, (Function1) null, (Function1) null, 7, (C8263OyIbF7L6XB) null);
        }
    }

    public static final class b extends Lambda implements Function0<gk> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final gk invoke() {
            gk gkVar = new gk("managersThread");
            gkVar.start();
            gkVar.a();
            return gkVar;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("IronSourceInitiatorHandler");
        handlerThread.start();
        c = new Handler(handlerThread.getLooper());
        gk gkVar = new gk("mediationBackground");
        gkVar.start();
        gkVar.a();
        d = gkVar;
        gk gkVar2 = new gk("adapterBackground");
        gkVar2.start();
        gkVar2.a();
        e = gkVar2;
        gk gkVar3 = new gk("publisher-callbacks");
        gkVar3.start();
        gkVar3.a();
        f = gkVar3;
    }

    private IronSourceThreadManager() {
    }

    private final ls a() {
        return (ls) g.getValue();
    }

    public static /* synthetic */ void postAdapterBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postAdapterBackgroundTask(runnable, j);
    }

    public static /* synthetic */ void postMediationBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postMediationBackgroundTask(runnable, j);
    }

    public static /* synthetic */ void postOnUiThreadTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postOnUiThreadTask(runnable, j);
    }

    public static /* synthetic */ void postPublisherCallback$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postPublisherCallback(runnable, j);
    }

    public final void executeTasks(boolean z, boolean z2, @NotNull List<? extends Runnable> list) {
        C8255OooO0o0.OooOOO0(list, "tasks");
        if (!z) {
            for (Runnable run : list) {
                run.run();
            }
        } else if (!z2) {
            for (Runnable postMediationBackgroundTask$default : list) {
                postMediationBackgroundTask$default(INSTANCE, postMediationBackgroundTask$default, 0, 2, (Object) null);
            }
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(list.size());
            for (Runnable oooO0o0 : list) {
                postMediationBackgroundTask$default(INSTANCE, new C6585OooO0o0(23, oooO0o0, countDownLatch), 0, 2, (Object) null);
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e2) {
                q9.d().a((Throwable) e2);
            }
        }
    }

    @NotNull
    public final Handler getInitHandler() {
        return c;
    }

    @NotNull
    public final gk getSharedManagersThread() {
        return (gk) h.getValue();
    }

    @NotNull
    public final ThreadPoolExecutor getThreadPoolExecutor() {
        return new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors(), Long.MAX_VALUE, TimeUnit.NANOSECONDS, new LinkedBlockingQueue());
    }

    public final boolean getUseSharedExecutorService() {
        return a;
    }

    public final void postAdapterBackgroundTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        postAdapterBackgroundTask$default(this, runnable, 0, 2, (Object) null);
    }

    public final void postMediationBackgroundTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        postMediationBackgroundTask$default(this, runnable, 0, 2, (Object) null);
    }

    public final void postOnUiThreadTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        postOnUiThreadTask$default(this, runnable, 0, 2, (Object) null);
    }

    public final void postPublisherCallback(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        postPublisherCallback$default(this, runnable, 0, 2, (Object) null);
    }

    public final void removeAdapterBackgroundTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (a(runnable)) {
            a().remove(runnable);
        } else {
            e.b(runnable);
        }
    }

    public final void removeMediationBackgroundTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (a(runnable)) {
            a().remove(runnable);
        } else {
            d.b(runnable);
        }
    }

    public final void removeUiThreadTask(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        f4739b.removeCallbacks(runnable);
    }

    public final void setUseSharedExecutorService(boolean z) {
        a = z;
    }

    /* access modifiers changed from: private */
    public static final void a(Runnable runnable, CountDownLatch countDownLatch) {
        C8255OooO0o0.OooOOO0(runnable, "$it");
        C8255OooO0o0.OooOOO0(countDownLatch, "$latch");
        runnable.run();
        new C6600OooOo00((Object) countDownLatch, 4).run();
    }

    public final void postAdapterBackgroundTask(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (a) {
            a().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            e.a(runnable, j);
        }
    }

    public final void postMediationBackgroundTask(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        if (a) {
            a().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            d.a(runnable, j);
        }
    }

    public final void postOnUiThreadTask(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        f4739b.postDelayed(runnable, j);
    }

    public final void postPublisherCallback(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "action");
        f.a(runnable, j);
    }

    /* access modifiers changed from: private */
    public static final void a(CountDownLatch countDownLatch) {
        C8255OooO0o0.OooOOO0(countDownLatch, "$latch");
        countDownLatch.countDown();
    }

    private final boolean a(Runnable runnable) {
        return a && a().getQueue().contains(runnable);
    }
}
