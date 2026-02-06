package androidx.compose.runtime;

import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.Oooo0;

final class ActualAndroid_androidKt$DefaultMonotonicFrameClock$2 extends Lambda implements Function0<Oooo0> {
    public static final ActualAndroid_androidKt$DefaultMonotonicFrameClock$2 INSTANCE = new ActualAndroid_androidKt$DefaultMonotonicFrameClock$2();

    public ActualAndroid_androidKt$DefaultMonotonicFrameClock$2() {
        super(0);
    }

    public final Oooo0 invoke() {
        if (Looper.getMainLooper() != null) {
            return cWbN6pumKk.o0000OO0;
        }
        return OooO0o.o0000OO0;
    }
}
