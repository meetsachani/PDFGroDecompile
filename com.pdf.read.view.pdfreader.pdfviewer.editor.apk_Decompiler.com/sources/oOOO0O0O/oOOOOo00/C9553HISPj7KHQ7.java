package oOOO0O0O.oOOOoo00;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOOOoo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9553HISPj7KHQ7 {
    @Nullable
    private final Function1<Object, Unit> onClose = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9553HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.onClose, ((C9553HISPj7KHQ7) obj).onClose);
    }

    public final int hashCode() {
        Function1<Object, Unit> function1 = this.onClose;
        if (function1 == null) {
            return 0;
        }
        return function1.hashCode();
    }

    public final String toString() {
        return "Callbacks(onClose=" + this.onClose + ')';
    }
}
