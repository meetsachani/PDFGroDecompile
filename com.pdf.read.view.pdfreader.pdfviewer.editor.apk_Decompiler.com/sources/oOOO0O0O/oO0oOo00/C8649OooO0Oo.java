package oOOO0O0O.oO0ooO00;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0ooO00.OooO0Oo  reason: case insensitive filesystem */
public abstract class C8649OooO0Oo {
    private static final boolean useClassValue;

    static {
        boolean z;
        try {
            Class.forName("java.lang.ClassValue");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        useClassValue = z;
    }

    public static final C8700OoooooO HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "factory");
        return useClassValue ? new C8653OooO0oo(function1) : new C8658OooOOO0(function1);
    }

    public static final C8689OoooOOo Wja3o2vx62(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "factory");
        return useClassValue ? new C8645OooO(function2) : new C8657OooOOO(function2);
    }
}
