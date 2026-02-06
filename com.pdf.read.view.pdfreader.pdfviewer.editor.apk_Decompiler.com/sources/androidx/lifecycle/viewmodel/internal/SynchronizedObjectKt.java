package androidx.lifecycle.viewmodel.internal;

import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SynchronizedObjectKt {
    /* renamed from: synchronized  reason: not valid java name */
    public static final <T> T m216synchronized(SynchronizedObject synchronizedObject, Function0<? extends T> function0) {
        T invoke;
        C8255OooO0o0.OooOOO0(synchronizedObject, "lock");
        C8255OooO0o0.OooOOO0(function0, "action");
        synchronized (synchronizedObject) {
            invoke = function0.invoke();
        }
        return invoke;
    }
}
