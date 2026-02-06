package com.facebook.bolts;

import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.appevents.DxDJysLV5r;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CancellationTokenSource implements Closeable {
    private boolean cancellationRequested;
    private boolean closed;
    @NotNull
    private final ScheduledExecutorService executor = BoltsExecutors.Companion.scheduled$facebook_bolts_release();
    @NotNull
    private final Object lock = new Object();
    @NotNull
    private final List<CancellationTokenRegistration> registrations = new ArrayList();
    @Nullable
    private ScheduledFuture<?> scheduledCancellation;

    public static void Wja3o2vx62(CancellationTokenSource cancellationTokenSource) {
        C8255OooO0o0.OooOOO0(cancellationTokenSource, "this$0");
        synchronized (cancellationTokenSource.lock) {
            cancellationTokenSource.scheduledCancellation = null;
            Unit unit = Unit.INSTANCE;
        }
        cancellationTokenSource.cancel();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r0.hasNext() == false) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        ((com.facebook.bolts.CancellationTokenRegistration) r0.next()).runAction$facebook_bolts_release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cancel() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            r3.eyd3OXAZgV()     // Catch:{ all -> 0x003b }
            boolean r1 = r3.cancellationRequested     // Catch:{ all -> 0x003b }
            if (r1 == 0) goto L_0x000c
            monitor-exit(r0)
            return
        L_0x000c:
            java.util.concurrent.ScheduledFuture<?> r1 = r3.scheduledCancellation     // Catch:{ all -> 0x003b }
            r2 = 1
            if (r1 != 0) goto L_0x0012
            goto L_0x0018
        L_0x0012:
            r1.cancel(r2)     // Catch:{ all -> 0x003b }
            r1 = 0
            r3.scheduledCancellation = r1     // Catch:{ all -> 0x003b }
        L_0x0018:
            r3.cancellationRequested = r2     // Catch:{ all -> 0x003b }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x003b }
            java.util.List<com.facebook.bolts.CancellationTokenRegistration> r2 = r3.registrations     // Catch:{ all -> 0x003b }
            java.util.Collection r2 = (java.util.Collection) r2     // Catch:{ all -> 0x003b }
            r1.<init>(r2)     // Catch:{ all -> 0x003b }
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003b }
            monitor-exit(r0)
            java.util.Iterator r0 = r1.iterator()
        L_0x002a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x003a
            java.lang.Object r1 = r0.next()
            com.facebook.bolts.CancellationTokenRegistration r1 = (com.facebook.bolts.CancellationTokenRegistration) r1
            r1.runAction$facebook_bolts_release()
            goto L_0x002a
        L_0x003a:
            return
        L_0x003b:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.bolts.CancellationTokenSource.cancel():void");
    }

    public final void cancelAfter(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int i = (j > -1 ? 1 : (j == -1 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("Delay must be >= -1".toString());
        } else if (j == 0) {
            cancel();
        } else {
            synchronized (this.lock) {
                try {
                    if (!this.cancellationRequested) {
                        ScheduledFuture<?> scheduledFuture = this.scheduledCancellation;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(true);
                            this.scheduledCancellation = null;
                        }
                        if (i != 0) {
                            this.scheduledCancellation = this.executor.schedule(new DxDJysLV5r(this, 2), j, timeUnit);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void close() {
        synchronized (this.lock) {
            try {
                if (!this.closed) {
                    ScheduledFuture<?> scheduledFuture = this.scheduledCancellation;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        this.scheduledCancellation = null;
                    }
                    for (CancellationTokenRegistration close : this.registrations) {
                        close.close();
                    }
                    this.registrations.clear();
                    this.closed = true;
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (!(!this.closed)) {
            throw new IllegalStateException("Object already closed".toString());
        }
    }

    @NotNull
    public final CancellationToken getToken() {
        CancellationToken cancellationToken;
        synchronized (this.lock) {
            eyd3OXAZgV();
            cancellationToken = new CancellationToken(this);
        }
        return cancellationToken;
    }

    public final boolean isCancellationRequested() {
        boolean z;
        synchronized (this.lock) {
            eyd3OXAZgV();
            z = this.cancellationRequested;
        }
        return z;
    }

    @NotNull
    public final CancellationTokenRegistration register$facebook_bolts_release(@Nullable Runnable runnable) {
        CancellationTokenRegistration cancellationTokenRegistration;
        synchronized (this.lock) {
            try {
                eyd3OXAZgV();
                cancellationTokenRegistration = new CancellationTokenRegistration(this, runnable);
                if (this.cancellationRequested) {
                    cancellationTokenRegistration.runAction$facebook_bolts_release();
                    Unit unit = Unit.INSTANCE;
                } else {
                    this.registrations.add(cancellationTokenRegistration);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cancellationTokenRegistration;
    }

    public final void throwIfCancellationRequested$facebook_bolts_release() throws CancellationException {
        synchronized (this.lock) {
            eyd3OXAZgV();
            if (!this.cancellationRequested) {
                Unit unit = Unit.INSTANCE;
            } else {
                throw new CancellationException();
            }
        }
    }

    @NotNull
    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", Arrays.copyOf(new Object[]{CancellationTokenSource.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(isCancellationRequested())}, 3));
    }

    public final void unregister$facebook_bolts_release(@NotNull CancellationTokenRegistration cancellationTokenRegistration) {
        C8255OooO0o0.OooOOO0(cancellationTokenRegistration, AppLovinEventTypes.USER_CREATED_ACCOUNT);
        synchronized (this.lock) {
            eyd3OXAZgV();
            this.registrations.remove(cancellationTokenRegistration);
        }
    }
}
