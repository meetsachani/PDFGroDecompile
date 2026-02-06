package oOOO0O0O.oO0oOooo;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8528OyIbF7L6XB {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8530SJowARcXwM failed = new Object();
    @Nullable
    private final Object holder;

    public /* synthetic */ C8528OyIbF7L6XB(Object obj) {
        this.holder = obj;
    }

    public static final Throwable Wja3o2vx62(C8530SJowARcXwM sJowARcXwM) {
        C8532cWbN6pumKk cwbn6pumkk = sJowARcXwM instanceof C8532cWbN6pumKk ? (C8532cWbN6pumKk) sJowARcXwM : null;
        if (cwbn6pumkk != null) {
            return cwbn6pumkk.HISPj7KHQ7;
        }
        return null;
    }

    public static final Object eyd3OXAZgV(Object obj) {
        if (!(obj instanceof C8530SJowARcXwM)) {
            return obj;
        }
        return null;
    }

    public final /* synthetic */ Object DxDJysLV5r() {
        return this.holder;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8528OyIbF7L6XB) && C8255OooO0o0.OooO0o(this.holder, ((C8528OyIbF7L6XB) obj).holder);
    }

    public final int hashCode() {
        Object obj = this.holder;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.holder;
        if (obj instanceof C8532cWbN6pumKk) {
            return ((C8532cWbN6pumKk) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
