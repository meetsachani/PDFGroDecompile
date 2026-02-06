package oOOO0O0O.oO0OO0oO;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO0oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7770eyd3OXAZgV implements Future {
    @NotNull
    public static final C7769Wja3o2vx62 Companion = new C7769Wja3o2vx62((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static final String TAG = C7770eyd3OXAZgV.class.getSimpleName();
    @Nullable
    private final Future<Object> future;

    public C7770eyd3OXAZgV(@Nullable Future<Object> future2) {
        this.future = future2;
    }

    public boolean cancel(boolean z) {
        Future<Object> future2 = this.future;
        if (future2 != null) {
            return future2.cancel(z);
        }
        return false;
    }

    @Nullable
    public Object get() {
        try {
            Future<Object> future2 = this.future;
            if (future2 != null) {
                return future2.get();
            }
            return null;
        } catch (InterruptedException unused) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            oooO0oo.w(str, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo2.e(str2, "error on execution", e);
            return null;
        }
    }

    @Nullable
    public final Future<Object> getFuture() {
        return this.future;
    }

    public boolean isCancelled() {
        Future<Object> future2 = this.future;
        if (future2 != null) {
            return future2.isCancelled();
        }
        return false;
    }

    public boolean isDone() {
        Future<Object> future2 = this.future;
        if (future2 != null) {
            return future2.isDone();
        }
        return false;
    }

    @Nullable
    public Object get(long j, @NotNull TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(timeUnit, "unit");
        try {
            Future<Object> future2 = this.future;
            if (future2 != null) {
                return future2.get(j, timeUnit);
            }
            return null;
        } catch (InterruptedException unused) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            oooO0oo.w(str, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo2.e(str2, "error on execution", e);
            return null;
        } catch (TimeoutException e2) {
            C7754OooO0oo oooO0oo3 = OooO.Companion;
            String str3 = TAG;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo3.e(str3, "error on timeout", e2);
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo3.w(str3, "future.get() Timeout on Thread " + Thread.currentThread().getName());
            return null;
        }
    }
}
