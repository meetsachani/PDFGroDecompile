package oOOO0O0O.o0ooOO;

import coil.compose.BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o implements OooO0O0, C0953OooO0o0 {
    private final DxDJysLV5r alignment;
    private final float alpha;
    private final C1093OooOO0o colorFilter;
    private final String contentDescription;
    private final R7N8DF4OVS contentScale;
    private final BsUTWEAMAI painter;
    private final C0953OooO0o0 parentScope;

    public OooO00o(C0953OooO0o0 oooO0o0, BsUTWEAMAI bsUTWEAMAI, String str, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o) {
        this.parentScope = oooO0o0;
        this.painter = bsUTWEAMAI;
        this.contentDescription = str;
        this.alignment = dxDJysLV5r;
        this.contentScale = r7n8df4ovs;
        this.alpha = f;
        this.colorFilter = oooOO0o;
    }

    public final String BsUTWEAMAI() {
        return this.contentDescription;
    }

    public final C1093OooOO0o DxDJysLV5r() {
        return this.colorFilter;
    }

    public final OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r) {
        return this.parentScope.HISPj7KHQ7(oooO0O0, dxDJysLV5r);
    }

    public final R7N8DF4OVS R7N8DF4OVS() {
        return this.contentScale;
    }

    public final DxDJysLV5r Wja3o2vx62() {
        return this.alignment;
    }

    public final BsUTWEAMAI cWbN6pumKk() {
        return this.painter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return C8255OooO0o0.OooO0o(this.parentScope, oooO00o.parentScope) && C8255OooO0o0.OooO0o(this.painter, oooO00o.painter) && C8255OooO0o0.OooO0o(this.contentDescription, oooO00o.contentDescription) && C8255OooO0o0.OooO0o(this.alignment, oooO00o.alignment) && C8255OooO0o0.OooO0o(this.contentScale, oooO00o.contentScale) && Float.valueOf(this.alpha).equals(Float.valueOf(oooO00o.alpha)) && C8255OooO0o0.OooO0o(this.colorFilter, oooO00o.colorFilter);
    }

    public final float eyd3OXAZgV() {
        return this.alpha;
    }

    public final int hashCode() {
        int hashCode = (this.painter.hashCode() + (this.parentScope.hashCode() * 31)) * 31;
        String str = this.contentDescription;
        int i = 0;
        int hashCode2 = str == null ? 0 : str.hashCode();
        int hashCode3 = this.alignment.hashCode();
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.alpha, (this.contentScale.hashCode() + ((hashCode3 + ((hashCode + hashCode2) * 31)) * 31)) * 31, 31);
        C1093OooOO0o oooOO0o = this.colorFilter;
        if (oooOO0o != null) {
            i = oooOO0o.hashCode();
        }
        return HISPj7KHQ7 + i;
    }

    public final String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.parentScope + ", painter=" + this.painter + ", contentDescription=" + this.contentDescription + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
