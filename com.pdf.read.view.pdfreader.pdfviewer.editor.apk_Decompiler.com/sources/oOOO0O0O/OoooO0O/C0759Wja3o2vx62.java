package oOOO0O0O.OoooO0O;

import java.util.concurrent.Executor;

/* renamed from: oOOO0O0O.OoooO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0759Wja3o2vx62 extends C0756BsUTWEAMAI {
    private static final Executor sIOThreadExecutor = new C0758HISPj7KHQ7(1);
    private static volatile C0759Wja3o2vx62 sInstance;
    private static final Executor sMainThreadExecutor = new C0758HISPj7KHQ7(0);
    private final C0756BsUTWEAMAI mDefaultTaskExecutor;
    private C0756BsUTWEAMAI mDelegate;

    public C0759Wja3o2vx62() {
        C0757DxDJysLV5r dxDJysLV5r = new C0757DxDJysLV5r();
        this.mDefaultTaskExecutor = dxDJysLV5r;
        this.mDelegate = dxDJysLV5r;
    }

    public static C0759Wja3o2vx62 BsUTWEAMAI() {
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (C0759Wja3o2vx62.class) {
            try {
                if (sInstance == null) {
                    sInstance = new C0759Wja3o2vx62();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static Executor DxDJysLV5r() {
        return sIOThreadExecutor;
    }

    public final void HISPj7KHQ7(Runnable runnable) {
        this.mDelegate.HISPj7KHQ7(runnable);
    }

    public final boolean Wja3o2vx62() {
        return this.mDelegate.Wja3o2vx62();
    }

    public final void eyd3OXAZgV(Runnable runnable) {
        this.mDelegate.eyd3OXAZgV(runnable);
    }
}
