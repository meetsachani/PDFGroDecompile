package oOOO0O0O.o0000oOo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1361Wja3o2vx62 implements C1349OooOOO {
    private final int fontWeightAdjustment;

    public C1361Wja3o2vx62(int i) {
        this.fontWeightAdjustment = i;
    }

    public final C1345OooO0oo HISPj7KHQ7(C1345OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        int i = this.fontWeightAdjustment;
        return (i == 0 || i == Integer.MAX_VALUE) ? oooO0oo : new C1345OooO0oo(C6676OooO0o.OoooO00(oooO0oo.cWbN6pumKk() + this.fontWeightAdjustment, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1361Wja3o2vx62) && this.fontWeightAdjustment == ((C1361Wja3o2vx62) obj).fontWeightAdjustment;
    }

    public final int hashCode() {
        return Integer.hashCode(this.fontWeightAdjustment);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.fontWeightAdjustment, ')');
    }
}
