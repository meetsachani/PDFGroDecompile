package io.reactivex.rxjava3.internal.util;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public abstract class HISPj7KHQ7 {
    public static final Throwable HISPj7KHQ7 = new ExceptionHelper$Termination();

    public static RuntimeException BsUTWEAMAI(Throwable th) {
        if (!(th instanceof Error)) {
            return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
        }
        throw ((Error) th);
    }

    public static String DxDJysLV5r(long j, TimeUnit timeUnit) {
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("The source did not signal an event for ", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, j);
        OooOO0o.append(timeUnit.toString().toLowerCase());
        OooOO0o.append(" and has been terminated.");
        return OooOO0o.toString();
    }

    public static boolean HISPj7KHQ7(AtomicReference atomicReference, Throwable th) {
        while (true) {
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 == HISPj7KHQ7) {
                return false;
            }
            Throwable compositeException = th2 == null ? th : new CompositeException(th2, th);
            while (true) {
                if (atomicReference.compareAndSet(th2, compositeException)) {
                    return true;
                }
                if (atomicReference.get() != th2) {
                }
            }
        }
    }

    public static NullPointerException Wja3o2vx62(String str) {
        return new NullPointerException(str.concat(" Null values are generally not allowed in 3.x operators and sources."));
    }

    public static Throwable eyd3OXAZgV(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        Throwable th2 = HISPj7KHQ7;
        return th != th2 ? (Throwable) atomicReference.getAndSet(th2) : th;
    }
}
