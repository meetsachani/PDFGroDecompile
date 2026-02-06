package oOOO0O0O.o0000oo0;

import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooOOOo  reason: case insensitive filesystem */
public final class C1385OooOOOo {
    private final C1377OooO0oO offsetMapping;
    private final DxDJysLV5r text;

    public C1385OooOOOo(DxDJysLV5r dxDJysLV5r, C1377OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "text");
        C8255OooO0o0.OooOOO0(oooO0oO, "offsetMapping");
        this.text = dxDJysLV5r;
        this.offsetMapping = oooO0oO;
    }

    public final C1377OooO0oO HISPj7KHQ7() {
        return this.offsetMapping;
    }

    public final DxDJysLV5r Wja3o2vx62() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385OooOOOo)) {
            return false;
        }
        C1385OooOOOo oooOOOo = (C1385OooOOOo) obj;
        return C8255OooO0o0.OooO0o(this.text, oooOOOo.text) && C8255OooO0o0.OooO0o(this.offsetMapping, oooOOOo.offsetMapping);
    }

    public final int hashCode() {
        return this.offsetMapping.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + this.text + ", offsetMapping=" + this.offsetMapping + ')';
    }
}
