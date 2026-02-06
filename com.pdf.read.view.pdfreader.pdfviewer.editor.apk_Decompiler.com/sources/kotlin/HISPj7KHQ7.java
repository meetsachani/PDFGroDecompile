package kotlin;

import com.ironsource.d9;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO00o.C8216OyIbF7L6XB;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public abstract class HISPj7KHQ7 {
    public static C8218SJowARcXwM HISPj7KHQ7(LazyThreadSafetyMode lazyThreadSafetyMode, Function0 function0) {
        C8255OooO0o0.OooOOO0(lazyThreadSafetyMode, d9.a.t);
        C8255OooO0o0.OooOOO0(function0, "initializer");
        int i = C8216OyIbF7L6XB.HISPj7KHQ7[lazyThreadSafetyMode.ordinal()];
        if (i == 1) {
            return new SynchronizedLazyImpl(function0, (Object) null, 2, (C8263OyIbF7L6XB) null);
        }
        if (i == 2) {
            return new SafePublicationLazyImpl(function0);
        }
        if (i == 3) {
            return new UnsafeLazyImpl(function0);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static C8218SJowARcXwM Wja3o2vx62(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "initializer");
        return new SynchronizedLazyImpl(function0, (Object) null, 2, (C8263OyIbF7L6XB) null);
    }
}
