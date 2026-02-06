package com.google.firebase.inappmessaging.display.dagger.internal;

import com.google.firebase.inappmessaging.display.dagger.Lazy;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class DoubleCheck<T> implements C8196HISPj7KHQ7, Lazy<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance = UNINITIALIZED;
    private volatile C8196HISPj7KHQ7 provider;

    private DoubleCheck(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.provider = hISPj7KHQ7;
    }

    public static <P extends C8196HISPj7KHQ7, T> Lazy<T> lazy(P p) {
        return p instanceof Lazy ? (Lazy) p : new DoubleCheck((C8196HISPj7KHQ7) Preconditions.checkNotNull(p));
    }

    public static <P extends C8196HISPj7KHQ7, T> C8196HISPj7KHQ7 provider(P p) {
        Preconditions.checkNotNull(p);
        return p instanceof DoubleCheck ? p : new DoubleCheck(p);
    }

    private static Object reentrantCheck(Object obj, Object obj2) {
        if (obj == UNINITIALIZED || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public T get() {
        T t = this.instance;
        T t2 = UNINITIALIZED;
        if (t == t2) {
            synchronized (this) {
                try {
                    t = this.instance;
                    if (t == t2) {
                        t = this.provider.get();
                        this.instance = reentrantCheck(this.instance, t);
                        this.provider = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t;
    }
}
