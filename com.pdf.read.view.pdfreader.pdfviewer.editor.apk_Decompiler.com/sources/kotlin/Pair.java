package kotlin;

import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Pair<A, B> implements Serializable {
    private final A first;
    private final B second;

    public Pair(A a, B b2) {
        this.first = a;
        this.second = b2;
    }

    public static /* synthetic */ Pair copy$default(Pair pair, A a, B b2, int i, Object obj) {
        if ((i & 1) != 0) {
            a = pair.first;
        }
        if ((i & 2) != 0) {
            b2 = pair.second;
        }
        return pair.copy(a, b2);
    }

    public final A component1() {
        return this.first;
    }

    public final B component2() {
        return this.second;
    }

    @NotNull
    public final Pair<A, B> copy(A a, B b2) {
        return new Pair<>(a, b2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return C8255OooO0o0.OooO0o(this.first, pair.first) && C8255OooO0o0.OooO0o(this.second, pair.second);
    }

    public final A getFirst() {
        return this.first;
    }

    public final B getSecond() {
        return this.second;
    }

    public int hashCode() {
        A a = this.first;
        int i = 0;
        int hashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b2 = this.second;
        if (b2 != null) {
            i = b2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "(" + this.first + ", " + this.second + ')';
    }
}
