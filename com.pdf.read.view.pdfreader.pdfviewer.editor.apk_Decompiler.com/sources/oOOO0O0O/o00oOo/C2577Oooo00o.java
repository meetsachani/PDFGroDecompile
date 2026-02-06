package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.Oooo00o  reason: case insensitive filesystem */
public final class C2577Oooo00o {
    private final Object key;
    private final Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, C3061cWbN6pumKk, Integer, Unit> transition;

    public C2577Oooo00o(C2594Ooooo00 ooooo00, HISPj7KHQ7 hISPj7KHQ7) {
        this.key = ooooo00;
        this.transition = hISPj7KHQ7;
    }

    public final Object HISPj7KHQ7() {
        return this.key;
    }

    public final Function3 Wja3o2vx62() {
        return this.transition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2577Oooo00o)) {
            return false;
        }
        C2577Oooo00o oooo00o = (C2577Oooo00o) obj;
        return C8255OooO0o0.OooO0o(this.key, oooo00o.key) && C8255OooO0o0.OooO0o(this.transition, oooo00o.transition);
    }

    public final Object eyd3OXAZgV() {
        return this.key;
    }

    public final int hashCode() {
        Object obj = this.key;
        return this.transition.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.key + ", transition=" + this.transition + ')';
    }
}
