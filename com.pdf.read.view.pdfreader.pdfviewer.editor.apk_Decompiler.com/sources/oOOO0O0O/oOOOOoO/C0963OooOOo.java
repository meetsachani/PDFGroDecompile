package oOOO0O0O.OooooOo;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOOo  reason: case insensitive filesystem */
public final class C0963OooOOo extends C1239Oooo implements C1185OooOo0o {
    private final C1080Wja3o2vx62 horizontal;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0963OooOOo(C1080Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "horizontal");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.horizontal = wja3o2vx62;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C0975OooOoo0 oooOoo0 = obj instanceof C0975OooOoo0 ? (C0975OooOoo0) obj : null;
        if (oooOoo0 == null) {
            oooOoo0 = new C0975OooOoo0();
        }
        int i = C0959OooOOO.HISPj7KHQ7;
        C1080Wja3o2vx62 wja3o2vx62 = this.horizontal;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "horizontal");
        oooOoo0.DxDJysLV5r(new C0958OooOO0o(wja3o2vx62));
        return oooOoo0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0963OooOOo oooOOo = obj instanceof C0963OooOOo ? (C0963OooOOo) obj : null;
        if (oooOOo == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.horizontal, oooOOo.horizontal);
    }

    public final int hashCode() {
        return this.horizontal.hashCode();
    }

    public final String toString() {
        return "HorizontalAlignModifier(horizontal=" + this.horizontal + ')';
    }
}
