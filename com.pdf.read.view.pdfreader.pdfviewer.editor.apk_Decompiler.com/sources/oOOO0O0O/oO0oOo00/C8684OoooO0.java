package oOOO0O0O.oO0ooO00;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.oO0ooO00.OoooO0  reason: case insensitive filesystem */
public final class C8684OoooO0 {
    public volatile SoftReference HISPj7KHQ7;

    public final synchronized Object HISPj7KHQ7(Function0 function0) {
        Object obj = this.HISPj7KHQ7.get();
        if (obj != null) {
            return obj;
        }
        Object invoke = function0.invoke();
        this.HISPj7KHQ7 = new SoftReference(invoke);
        return invoke;
    }
}
