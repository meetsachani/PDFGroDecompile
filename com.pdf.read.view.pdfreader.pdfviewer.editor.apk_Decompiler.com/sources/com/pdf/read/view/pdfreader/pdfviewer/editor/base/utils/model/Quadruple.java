package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class Quadruple<A, B, C, D> {
    private final A first;
    private final D fourth;
    private final B second;
    private final C third;

    public Quadruple(A a, B b2, C c, D d) {
        this.first = a;
        this.second = b2;
        this.third = c;
        this.fourth = d;
    }

    public static /* synthetic */ Quadruple copy$default(Quadruple quadruple, A a, B b2, C c, D d, int i, Object obj) {
        if ((i & 1) != 0) {
            a = quadruple.first;
        }
        if ((i & 2) != 0) {
            b2 = quadruple.second;
        }
        if ((i & 4) != 0) {
            c = quadruple.third;
        }
        if ((i & 8) != 0) {
            d = quadruple.fourth;
        }
        return quadruple.copy(a, b2, c, d);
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

    public final D component4() {
        return this.fourth;
    }

    @NotNull
    public final Quadruple<A, B, C, D> copy(A a, B b2, C c, D d) {
        return new Quadruple<>(a, b2, c, d);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quadruple)) {
            return false;
        }
        Quadruple quadruple = (Quadruple) obj;
        return C8255OooO0o0.OooO0o(this.first, quadruple.first) && C8255OooO0o0.OooO0o(this.second, quadruple.second) && C8255OooO0o0.OooO0o(this.third, quadruple.third) && C8255OooO0o0.OooO0o(this.fourth, quadruple.fourth);
    }

    public final A getFirst() {
        return this.first;
    }

    public final D getFourth() {
        return this.fourth;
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
        int hashCode3 = (hashCode2 + (c == null ? 0 : c.hashCode())) * 31;
        D d = this.fourth;
        if (d != null) {
            i = d.hashCode();
        }
        return hashCode3 + i;
    }

    @NotNull
    public String toString() {
        return "Quadruple(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ", fourth=" + this.fourth + ')';
    }
}
