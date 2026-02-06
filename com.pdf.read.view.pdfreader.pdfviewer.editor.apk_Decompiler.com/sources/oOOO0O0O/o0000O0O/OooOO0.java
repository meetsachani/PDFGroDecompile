package oOOO0O0O.o0000o0O;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o0000oOo.C1362cWbN6pumKk;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0 {
    private C1362cWbN6pumKk _developerSuppliedResourceLoader = null;
    private final long constraints;
    private final C1491Wja3o2vx62 density;
    private final C1358OyIbF7L6XB fontFamilyResolver;
    private final LayoutDirection layoutDirection;
    private final int maxLines;
    private final int overflow;
    private final List<eyd3OXAZgV> placeholders;
    private final boolean softWrap;
    private final OooOOO style;
    private final DxDJysLV5r text;

    public OooOO0(DxDJysLV5r dxDJysLV5r, OooOOO oooOOO, List list, int i, boolean z, int i2, C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection2, C1358OyIbF7L6XB oyIbF7L6XB, long j) {
        this.text = dxDJysLV5r;
        this.style = oooOOO;
        this.placeholders = list;
        this.maxLines = i;
        this.softWrap = z;
        this.overflow = i2;
        this.density = wja3o2vx62;
        this.layoutDirection = layoutDirection2;
        this.fontFamilyResolver = oyIbF7L6XB;
        this.constraints = j;
    }

    public final int BsUTWEAMAI() {
        return this.maxLines;
    }

    public final LayoutDirection DxDJysLV5r() {
        return this.layoutDirection;
    }

    public final long HISPj7KHQ7() {
        return this.constraints;
    }

    public final DxDJysLV5r OooO00o() {
        return this.text;
    }

    public final OooOOO OyIbF7L6XB() {
        return this.style;
    }

    public final int R7N8DF4OVS() {
        return this.overflow;
    }

    public final boolean SJowARcXwM() {
        return this.softWrap;
    }

    public final C1491Wja3o2vx62 Wja3o2vx62() {
        return this.density;
    }

    public final List cWbN6pumKk() {
        return this.placeholders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) obj;
        return C8255OooO0o0.OooO0o(this.text, oooOO0.text) && C8255OooO0o0.OooO0o(this.style, oooOO0.style) && C8255OooO0o0.OooO0o(this.placeholders, oooOO0.placeholders) && this.maxLines == oooOO0.maxLines && this.softWrap == oooOO0.softWrap && C1406OooO0Oo.eyd3OXAZgV(this.overflow, oooOO0.overflow) && C8255OooO0o0.OooO0o(this.density, oooOO0.density) && this.layoutDirection == oooOO0.layoutDirection && C8255OooO0o0.OooO0o(this.fontFamilyResolver, oooOO0.fontFamilyResolver) && C1483HISPj7KHQ7.eyd3OXAZgV(this.constraints, oooOO0.constraints);
    }

    public final C1358OyIbF7L6XB eyd3OXAZgV() {
        return this.fontFamilyResolver;
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.overflow, C0810OooO0o.R7N8DF4OVS((C0810OooO0o.BsUTWEAMAI((this.style.hashCode() + (this.text.hashCode() * 31)) * 31, 31, this.placeholders) + this.maxLines) * 31, 31, this.softWrap), 31);
        int hashCode = this.layoutDirection.hashCode();
        int hashCode2 = this.fontFamilyResolver.hashCode();
        return Long.hashCode(this.constraints) + ((hashCode2 + ((hashCode + ((this.density.hashCode() + Wja3o2vx62) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + this.text + ", style=" + this.style + ", placeholders=" + this.placeholders + ", maxLines=" + this.maxLines + ", softWrap=" + this.softWrap + ", overflow=" + C1406OooO0Oo.DxDJysLV5r(this.overflow) + ", density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + C1483HISPj7KHQ7.OooO0OO(this.constraints) + ')';
    }
}
