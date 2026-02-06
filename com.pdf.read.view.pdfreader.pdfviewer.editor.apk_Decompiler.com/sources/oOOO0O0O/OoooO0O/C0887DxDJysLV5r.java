package oOOO0O0O.Ooooo0o;

import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o0000Ooo.C1289eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0887DxDJysLV5r {
    private C1101OooOoO borderPath = null;
    /* access modifiers changed from: private */
    public OooO0o canvas = null;
    /* access modifiers changed from: private */
    public C1289eyd3OXAZgV canvasDrawScope = null;
    /* access modifiers changed from: private */
    public C1096OooOOo0 imageBitmap = null;

    public final C1101OooOoO cWbN6pumKk() {
        C1101OooOoO oooOoO = this.borderPath;
        if (oooOoO != null) {
            return oooOoO;
        }
        cWbN6pumKk HISPj7KHQ7 = C3595DxDJysLV5r.HISPj7KHQ7();
        this.borderPath = HISPj7KHQ7;
        return HISPj7KHQ7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0887DxDJysLV5r)) {
            return false;
        }
        C0887DxDJysLV5r dxDJysLV5r = (C0887DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.imageBitmap, dxDJysLV5r.imageBitmap) && C8255OooO0o0.OooO0o(this.canvas, dxDJysLV5r.canvas) && C8255OooO0o0.OooO0o(this.canvasDrawScope, dxDJysLV5r.canvasDrawScope) && C8255OooO0o0.OooO0o(this.borderPath, dxDJysLV5r.borderPath);
    }

    public final int hashCode() {
        C1096OooOOo0 oooOOo0 = this.imageBitmap;
        int i = 0;
        int hashCode = (oooOOo0 == null ? 0 : oooOOo0.hashCode()) * 31;
        OooO0o oooO0o = this.canvas;
        int hashCode2 = (hashCode + (oooO0o == null ? 0 : oooO0o.hashCode())) * 31;
        C1289eyd3OXAZgV eyd3oxazgv = this.canvasDrawScope;
        int hashCode3 = (hashCode2 + (eyd3oxazgv == null ? 0 : eyd3oxazgv.hashCode())) * 31;
        C1101OooOoO oooOoO = this.borderPath;
        if (oooOoO != null) {
            i = oooOoO.hashCode();
        }
        return hashCode3 + i;
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.imageBitmap + ", canvas=" + this.canvas + ", canvasDrawScope=" + this.canvasDrawScope + ", borderPath=" + this.borderPath + ')';
    }
}
