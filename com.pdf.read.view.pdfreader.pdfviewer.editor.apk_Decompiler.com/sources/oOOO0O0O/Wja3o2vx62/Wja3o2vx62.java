package oOOO0O0O.Wja3o2vx62;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class Wja3o2vx62 implements C2954HISPj7KHQ7 {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3636b = new Object();
    private volatile C2954HISPj7KHQ7 c;
    private volatile Object d;

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.Wja3o2vx62.Wja3o2vx62, java.lang.Object, oOOO0O0O.o00oO000.HISPj7KHQ7] */
    public static C2954HISPj7KHQ7 HISPj7KHQ7(C2954HISPj7KHQ7 hISPj7KHQ7) {
        if ((hISPj7KHQ7 instanceof Wja3o2vx62) || (hISPj7KHQ7 instanceof HISPj7KHQ7)) {
            return hISPj7KHQ7;
        }
        hISPj7KHQ7.getClass();
        ? obj = new Object();
        obj.d = f3636b;
        obj.c = hISPj7KHQ7;
        return obj;
    }

    public final Object get() {
        Object obj = this.d;
        if (obj != f3636b) {
            return obj;
        }
        C2954HISPj7KHQ7 hISPj7KHQ7 = this.c;
        if (hISPj7KHQ7 == null) {
            return this.d;
        }
        Object obj2 = hISPj7KHQ7.get();
        this.d = obj2;
        this.c = null;
        return obj2;
    }
}
