package kotlin;

import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Triple<A, B, C> implements Serializable {
    private final A first;
    private final B second;
    private final C third;

    public Triple(A a, B b2, C c) {
        this.first = a;
        this.second = b2;
        this.third = c;
    }

    public static /* synthetic */ Triple copy$default(Triple triple, A a, B b2, C c, int i, Object obj) {
        if ((i & 1) != 0) {
            a = triple.first;
        }
        if ((i & 2) != 0) {
            b2 = triple.second;
        }
        if ((i & 4) != 0) {
            c = triple.third;
        }
        return triple.copy(a, b2, c);
    }

    public final A component1() {
        return this.first;
    }

    public final B component2() {
        return this.second;
    }

    public final C component3() {
        return this.third;
    }

    @NotNull
    public final Triple<A, B, C> copy(A a, B b2, C c) {
        return new Triple<>(a, b2, c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return C8255OooO0o0.OooO0o(this.first, triple.first) && C8255OooO0o0.OooO0o(this.second, triple.second) && C8255OooO0o0.OooO0o(this.third, triple.third);
    }

    public final A getFirst() {
        return this.first;
    }

    public final B getSecond() {
        return this.second;
    }

    public final C getThird() {
        return this.third;
    }

    public int hashCode() {
        A a = this.first;
        int i = 0;
        int hashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b2 = this.second;
        int hashCode2 = (hashCode + (b2 == null ? 0 : b2.hashCode())) * 31;
        C c = this.third;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "(" + this.first + ", " + this.second + ", " + this.third + ')';
    }
}
