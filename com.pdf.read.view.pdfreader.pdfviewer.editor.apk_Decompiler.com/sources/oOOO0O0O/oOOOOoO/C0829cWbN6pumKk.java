package oOOO0O0O.OoooOoo;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0829cWbN6pumKk {
    private final DxDJysLV5r alignment;
    private final C0844OooOO0O animationSpec;
    private final boolean clip;
    private final Function1<C1488OyIbF7L6XB, C1488OyIbF7L6XB> size;

    public C0829cWbN6pumKk(Function1 function1, C0844OooOO0O oooOO0O, DxDJysLV5r dxDJysLV5r, boolean z) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "alignment");
        C8255OooO0o0.OooOOO0(function1, "size");
        C8255OooO0o0.OooOOO0(oooOO0O, "animationSpec");
        this.alignment = dxDJysLV5r;
        this.size = function1;
        this.animationSpec = oooOO0O;
        this.clip = z;
    }

    public final Function1 DxDJysLV5r() {
        return this.size;
    }

    public final DxDJysLV5r HISPj7KHQ7() {
        return this.alignment;
    }

    public final C0844OooOO0O Wja3o2vx62() {
        return this.animationSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0829cWbN6pumKk)) {
            return false;
        }
        C0829cWbN6pumKk cwbn6pumkk = (C0829cWbN6pumKk) obj;
        return C8255OooO0o0.OooO0o(this.alignment, cwbn6pumkk.alignment) && C8255OooO0o0.OooO0o(this.size, cwbn6pumkk.size) && C8255OooO0o0.OooO0o(this.animationSpec, cwbn6pumkk.animationSpec) && this.clip == cwbn6pumkk.clip;
    }

    public final boolean eyd3OXAZgV() {
        return this.clip;
    }

    public final int hashCode() {
        int hashCode = this.size.hashCode();
        int hashCode2 = (this.animationSpec.hashCode() + ((hashCode + (this.alignment.hashCode() * 31)) * 31)) * 31;
        boolean z = this.clip;
        if (z) {
            z = true;
        }
        return hashCode2 + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeSize(alignment=");
        sb.append(this.alignment);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", animationSpec=");
        sb.append(this.animationSpec);
        sb.append(", clip=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.clip, ')');
    }
}
