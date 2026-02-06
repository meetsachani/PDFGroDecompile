package androidx.lifecycle;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LifecycleOwnerKt {
    public static final LifecycleCoroutineScope getLifecycleScope(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<this>");
        return LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle());
    }
}
