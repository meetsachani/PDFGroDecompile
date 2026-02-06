package com.vungle.ads.internal.executor;

import com.ironsource.d9;
import com.ironsource.sdk.controller.f;
import com.vungle.ads.OutOfMemory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO0oO.C7770eyd3OXAZgV;
import oOOO0O0O.oO0OO0oO.DxDJysLV5r;
import oOOO0O0O.oO0OO0oO.OooO00o;
import oOOO0O0O.oO0OO0oO.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VungleThreadPoolExecutor extends ThreadPoolExecutor {
    @NotNull
    public static final OooO00o Companion = new OooO00o((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "VungleThreadPool";
    @Nullable
    private final DxDJysLV5r threadFactory;

    public VungleThreadPoolExecutor(int i, int i2, long j, @Nullable TimeUnit timeUnit, @Nullable BlockingQueue<Runnable> blockingQueue, @Nullable DxDJysLV5r dxDJysLV5r) {
        super(i, i2, j, timeUnit, blockingQueue, dxDJysLV5r);
        this.threadFactory = dxDJysLV5r;
        allowCoreThreadTimeOut(true);
    }

    /* access modifiers changed from: private */
    /* renamed from: execute$lambda-0  reason: not valid java name */
    public static final void m4360execute$lambda0(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("execute error in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getName();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String executorName() {
        /*
            r1 = this;
            oOOO0O0O.oO0OO0oO.DxDJysLV5r r0 = r1.threadFactory
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = "VungleThreadPoolExecutor"
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.executor.VungleThreadPoolExecutor.executorName():java.lang.String");
    }

    /* access modifiers changed from: private */
    /* renamed from: submit$lambda-1  reason: not valid java name */
    public static final void m4361submit$lambda1(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("submit error in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* access modifiers changed from: private */
    /* renamed from: submit$lambda-2  reason: not valid java name */
    public static final void m4362submit$lambda2(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "this$0");
        new OutOfMemory("submit error with result in " + vungleThreadPoolExecutor.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    public void execute(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        try {
            super.execute(Companion.getWrappedRunnableWithFail(runnable, new cWbN6pumKk(this, 1)));
        } catch (Exception e) {
            OooO.Companion.e(TAG, "execute exception", e);
        } catch (OutOfMemoryError e2) {
            String str = "execute error in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Nullable
    public final DxDJysLV5r getThreadFactory() {
        return this.threadFactory;
    }

    @NotNull
    public Future<?> submit(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        try {
            Future<?> submit = super.submit(Companion.getWrappedRunnableWithFail(runnable, new cWbN6pumKk(this, 2)));
            C8255OooO0o0.OooOO0o(submit, "{\n            super.subm…\n            })\n        }");
            return submit;
        } catch (Exception e) {
            OooO.Companion.e(TAG, "submit exception", e);
            return new C7770eyd3OXAZgV((Future<Object>) null);
        } catch (OutOfMemoryError e2) {
            String str = "submit error in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new C7770eyd3OXAZgV((Future<Object>) null);
        }
    }

    @NotNull
    public final Future<?> submit$vungle_ads_release(@NotNull Runnable runnable, @NotNull Runnable runnable2) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        C8255OooO0o0.OooOOO0(runnable2, d9.f.e);
        try {
            Future<?> submit = super.submit(Companion.getWrappedRunnableWithFail(runnable, runnable2));
            C8255OooO0o0.OooOO0o(submit, "{\n            super.subm…il(task, fail))\n        }");
            return submit;
        } catch (Exception e) {
            OooO.Companion.e(TAG, "submit exception with fail", e);
            runnable2.run();
            return new C7770eyd3OXAZgV((Future<Object>) null);
        } catch (OutOfMemoryError e2) {
            String str = "submit error with fail in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
            return new C7770eyd3OXAZgV((Future<Object>) null);
        }
    }

    public final void execute(@NotNull Runnable runnable, @NotNull Runnable runnable2) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        C8255OooO0o0.OooOOO0(runnable2, d9.f.e);
        try {
            super.execute(Companion.getWrappedRunnableWithFail(runnable, runnable2));
        } catch (Exception e) {
            OooO.Companion.e(TAG, "execute exception with fail", e);
            runnable2.run();
        } catch (OutOfMemoryError e2) {
            String str = "execute error with fail in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
        }
    }

    @NotNull
    public <T> Future<T> submit(@NotNull Runnable runnable, T t) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        try {
            Future<T> submit = super.submit(Companion.getWrappedRunnableWithFail(runnable, new cWbN6pumKk(this, 0)), t);
            C8255OooO0o0.OooOO0o(submit, "{\n            super.subm…     }, result)\n        }");
            return submit;
        } catch (Exception e) {
            OooO.Companion.e(TAG, "submit exception with result", e);
            return new C7770eyd3OXAZgV((Future<Object>) null);
        } catch (OutOfMemoryError e2) {
            String str = "submit error with result in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new C7770eyd3OXAZgV((Future<Object>) null);
        }
    }

    @NotNull
    public <T> Future<T> submit(@NotNull Callable<T> callable) {
        C8255OooO0o0.OooOOO0(callable, "task");
        try {
            Future<T> submit = super.submit(Companion.getWrappedCallableWithFallback(callable, new VungleThreadPoolExecutor$submit$3(this)));
            C8255OooO0o0.OooOO0o(submit, "override fun <T> submit(…Future<T>\n        }\n    }");
            return submit;
        } catch (Exception e) {
            OooO.Companion.e(TAG, "submit exception callable: " + e);
            return new C7770eyd3OXAZgV((Future<Object>) null);
        } catch (OutOfMemoryError e2) {
            String str = "submit error callable in " + executorName() + ": " + e2.getLocalizedMessage();
            OooO.Companion.e(TAG, str, e2);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new C7770eyd3OXAZgV((Future<Object>) null);
        }
    }
}
