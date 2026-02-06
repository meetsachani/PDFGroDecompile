package oOOO0O0O.DxDJysLV5r;

import java.util.concurrent.Executor;

public final class HISPj7KHQ7 extends eyd3OXAZgV {
    private static volatile HISPj7KHQ7 a;
    private static final Executor d = new com.facebook.bolts.HISPj7KHQ7(1);
    private static final Executor e = new com.facebook.bolts.HISPj7KHQ7(2);

    /* renamed from: b  reason: collision with root package name */
    private eyd3OXAZgV f3619b;
    private eyd3OXAZgV c;

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.DxDJysLV5r.HISPj7KHQ7, java.lang.Object] */
    public static HISPj7KHQ7 DxDJysLV5r() {
        if (a != null) {
            return a;
        }
        synchronized (HISPj7KHQ7.class) {
            try {
                if (a == null) {
                    ? obj = new Object();
                    Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
                    obj.c = wja3o2vx62;
                    obj.f3619b = wja3o2vx62;
                    a = obj;
                }
            } catch (Throwable th) {
                while (true) {
                    Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
                    throw th;
                }
            }
        }
        return a;
    }

    public final void HISPj7KHQ7(Runnable runnable) {
        this.f3619b.HISPj7KHQ7(runnable);
    }

    public final void Wja3o2vx62(Runnable runnable) {
        this.f3619b.Wja3o2vx62(runnable);
    }

    public final boolean eyd3OXAZgV() {
        return this.f3619b.eyd3OXAZgV();
    }
}
