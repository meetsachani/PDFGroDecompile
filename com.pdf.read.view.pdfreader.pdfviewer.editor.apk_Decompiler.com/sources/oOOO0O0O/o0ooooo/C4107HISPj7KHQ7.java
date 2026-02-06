package oOOO0O0O.o0OOOoo;

import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4107HISPj7KHQ7 implements C8196HISPj7KHQ7 {
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance;
    private volatile C8196HISPj7KHQ7 provider;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0OOOoo.HISPj7KHQ7, java.lang.Object, oOOO0O0O.oO0oO00.HISPj7KHQ7] */
    public static C8196HISPj7KHQ7 HISPj7KHQ7(C4108Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.getClass();
        if (wja3o2vx62 instanceof C4107HISPj7KHQ7) {
            return wja3o2vx62;
        }
        ? obj = new Object();
        obj.instance = UNINITIALIZED;
        obj.provider = wja3o2vx62;
        return obj;
    }

    public final Object get() {
        Object obj = this.instance;
        Object obj2 = UNINITIALIZED;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.instance;
                    if (obj == obj2) {
                        obj = this.provider.get();
                        Object obj3 = this.instance;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.instance = obj;
                        this.provider = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
