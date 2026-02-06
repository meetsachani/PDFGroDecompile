package oOOO0O0O.Wja3o2vx62;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class HISPj7KHQ7 implements C2954HISPj7KHQ7 {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3635b = new Object();
    private volatile C2954HISPj7KHQ7 c;
    private volatile Object d;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.Wja3o2vx62.HISPj7KHQ7, java.lang.Object, oOOO0O0O.o00oO000.HISPj7KHQ7] */
    public static C2954HISPj7KHQ7 HISPj7KHQ7(C2954HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        if (hISPj7KHQ7 instanceof HISPj7KHQ7) {
            return hISPj7KHQ7;
        }
        ? obj = new Object();
        obj.d = f3635b;
        obj.c = hISPj7KHQ7;
        return obj;
    }

    public final Object get() {
        Object obj = this.d;
        Object obj2 = f3635b;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.d;
                    if (obj == obj2) {
                        obj = this.c.get();
                        Object obj3 = this.d;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.d = obj;
                        this.c = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
