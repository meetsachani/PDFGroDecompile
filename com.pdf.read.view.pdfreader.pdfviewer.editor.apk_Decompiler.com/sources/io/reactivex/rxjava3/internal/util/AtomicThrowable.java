package io.reactivex.rxjava3.internal.util;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == HISPj7KHQ7.HISPj7KHQ7;
    }

    public Throwable terminate() {
        return HISPj7KHQ7.eyd3OXAZgV(this);
    }

    public boolean tryAddThrowable(Throwable th) {
        return HISPj7KHQ7.HISPj7KHQ7(this, th);
    }

    public boolean tryAddThrowableOrReport(Throwable th) {
        if (tryAddThrowable(th)) {
            return true;
        }
        C8252OooO0OO.OooOo00(th);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable terminate = terminate();
        if (terminate != null && terminate != HISPj7KHQ7.HISPj7KHQ7) {
            C8252OooO0OO.OooOo00(terminate);
        }
    }

    public void tryTerminateConsumer(eyd3OXAZgV eyd3oxazgv) {
        Throwable terminate = terminate();
        if (terminate == null) {
            eyd3oxazgv.onComplete();
        } else if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            eyd3oxazgv.onError(terminate);
        }
    }

    public void tryTerminateConsumer(C8081OooO0Oo oooO0Oo) {
        Throwable terminate = terminate();
        if (terminate == null) {
            oooO0Oo.onComplete();
        } else if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            oooO0Oo.onError(terminate);
        }
    }

    public void tryTerminateConsumer(cWbN6pumKk cwbn6pumkk) {
        Throwable terminate = terminate();
        if (terminate == null) {
            cwbn6pumkk.onComplete();
        } else if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            cwbn6pumkk.onError(terminate);
        }
    }

    public void tryTerminateConsumer(C8083OooO0oO oooO0oO) {
        Throwable terminate = terminate();
        if (terminate != null && terminate != HISPj7KHQ7.HISPj7KHQ7) {
            oooO0oO.onError(terminate);
        }
    }

    public void tryTerminateConsumer(C8080HISPj7KHQ7 hISPj7KHQ7) {
        Throwable terminate = terminate();
        if (terminate == null) {
            hISPj7KHQ7.onComplete();
        } else if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            hISPj7KHQ7.onError(terminate);
        }
    }

    public void tryTerminateConsumer(oOOO0O0O.oO0o000O.eyd3OXAZgV eyd3oxazgv) {
        Throwable terminate = terminate();
        if (terminate == null) {
            eyd3oxazgv.onComplete();
        } else if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            eyd3oxazgv.onError(terminate);
        }
    }
}
