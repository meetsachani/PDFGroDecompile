package oOOO0O0O.oO0oOoO0;

import org.jetbrains.annotations.NotNull;

public abstract class o0Oo0oo {
    @NotNull
    private static final ThreadLocal<C8381Oooo0O0> ref = new ThreadLocal<>();

    public static void DxDJysLV5r(C8381Oooo0O0 oooo0O0) {
        ref.set(oooo0O0);
    }

    public static C8381Oooo0O0 HISPj7KHQ7() {
        return ref.get();
    }

    public static C8381Oooo0O0 Wja3o2vx62() {
        ThreadLocal<C8381Oooo0O0> threadLocal = ref;
        C8381Oooo0O0 oooo0O0 = threadLocal.get();
        if (oooo0O0 != null) {
            return oooo0O0;
        }
        C8410cWbN6pumKk cwbn6pumkk = new C8410cWbN6pumKk(Thread.currentThread());
        threadLocal.set(cwbn6pumkk);
        return cwbn6pumkk;
    }

    public static void eyd3OXAZgV() {
        ref.set((Object) null);
    }
}
