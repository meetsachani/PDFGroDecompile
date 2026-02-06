package oOOO0O0O.o00O0O;

import androidx.compose.ui.text.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000o0O.R7N8DF4OVS;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class OooO0O0 {
    private final C1491Wja3o2vx62 density;
    private final C1358OyIbF7L6XB fontFamilyResolver;
    private LayoutDirection intrinsicsLayoutDirection;
    private final int maxLines;
    private final int overflow;
    private HISPj7KHQ7 paragraphIntrinsics;
    private final List<eyd3OXAZgV> placeholders;
    private final boolean softWrap;
    private final OooOOO style;
    private final DxDJysLV5r text;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OooO0O0(DxDJysLV5r dxDJysLV5r, OooOOO oooOOO, int i, boolean z, int i2, C1491Wja3o2vx62 wja3o2vx62, C1358OyIbF7L6XB oyIbF7L6XB, int i3) {
        this(dxDJysLV5r, oooOOO, (i3 & 4) != 0 ? Integer.MAX_VALUE : i, z, (i3 & 16) != 0 ? C1406OooO0Oo.Clip : i2, wja3o2vx62, oyIbF7L6XB, (List) EmptyList.INSTANCE);
    }

    public final int BsUTWEAMAI() {
        return this.overflow;
    }

    public final HISPj7KHQ7 DxDJysLV5r() {
        HISPj7KHQ7 hISPj7KHQ7 = this.paragraphIntrinsics;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    public final C1491Wja3o2vx62 HISPj7KHQ7() {
        return this.density;
    }

    public final OooOO0O OooO00o(long j, LayoutDirection layoutDirection, OooOO0O oooOO0O) {
        long j2 = j;
        LayoutDirection layoutDirection2 = layoutDirection;
        OooOO0O oooOO0O2 = oooOO0O;
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        if (oooOO0O2 != null) {
            DxDJysLV5r dxDJysLV5r = this.text;
            OooOOO oooOOO = this.style;
            List<eyd3OXAZgV> list = this.placeholders;
            int i = this.maxLines;
            boolean z = this.softWrap;
            int i2 = this.overflow;
            C1491Wja3o2vx62 wja3o2vx62 = this.density;
            C1358OyIbF7L6XB oyIbF7L6XB = this.fontFamilyResolver;
            C8255OooO0o0.OooOOO0(dxDJysLV5r, "text");
            C8255OooO0o0.OooOOO0(oooOOO, "style");
            C8255OooO0o0.OooOOO0(list, "placeholders");
            C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fontFamilyResolver");
            OooOO0 OyIbF7L6XB = oooOO0O.OyIbF7L6XB();
            if (!oooOO0O.OooOO0O().SJowARcXwM().HISPj7KHQ7() && C8255OooO0o0.OooO0o(OyIbF7L6XB.OooO00o(), dxDJysLV5r) && OyIbF7L6XB.OyIbF7L6XB().OooOO0O(oooOOO) && C8255OooO0o0.OooO0o(OyIbF7L6XB.cWbN6pumKk(), list) && OyIbF7L6XB.BsUTWEAMAI() == i && OyIbF7L6XB.SJowARcXwM() == z && C1406OooO0Oo.eyd3OXAZgV(OyIbF7L6XB.R7N8DF4OVS(), i2) && C8255OooO0o0.OooO0o(OyIbF7L6XB.Wja3o2vx62(), wja3o2vx62) && OyIbF7L6XB.DxDJysLV5r() == layoutDirection2 && C8255OooO0o0.OooO0o(OyIbF7L6XB.eyd3OXAZgV(), oyIbF7L6XB) && C1483HISPj7KHQ7.OooO0O0(j) == C1483HISPj7KHQ7.OooO0O0(OyIbF7L6XB.HISPj7KHQ7()) && ((!z && !C1406OooO0Oo.eyd3OXAZgV(i2, C1406OooO0Oo.Ellipsis)) || (C1483HISPj7KHQ7.OyIbF7L6XB(j) == C1483HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB.HISPj7KHQ7()) && C1483HISPj7KHQ7.SJowARcXwM(j) == C1483HISPj7KHQ7.SJowARcXwM(OyIbF7L6XB.HISPj7KHQ7())))) {
                OooOO0 oooOO0 = r1;
                OooOO0 oooOO02 = new OooOO0(oooOO0O.OyIbF7L6XB().OooO00o(), this.style, oooOO0O.OyIbF7L6XB().cWbN6pumKk(), oooOO0O.OyIbF7L6XB().BsUTWEAMAI(), oooOO0O.OyIbF7L6XB().SJowARcXwM(), oooOO0O.OyIbF7L6XB().R7N8DF4OVS(), oooOO0O.OyIbF7L6XB().Wja3o2vx62(), oooOO0O.OyIbF7L6XB().DxDJysLV5r(), oooOO0O.OyIbF7L6XB().eyd3OXAZgV(), j);
                return oooOO0O2.HISPj7KHQ7(oooOO0, C8275HISPj7KHQ7.OooOOOO(j2, C9591OooOO0o.eyd3OXAZgV((int) ((float) Math.ceil((double) oooOO0O.OooOO0O().OooOOOO())), (int) ((float) Math.ceil((double) oooOO0O.OooOO0O().R7N8DF4OVS())))));
            }
        }
        OooO0O0(layoutDirection2);
        int OooO0O0 = C1483HISPj7KHQ7.OooO0O0(j);
        int OyIbF7L6XB2 = ((this.softWrap || C1406OooO0Oo.eyd3OXAZgV(this.overflow, C1406OooO0Oo.Ellipsis)) && C1483HISPj7KHQ7.BsUTWEAMAI(j)) ? C1483HISPj7KHQ7.OyIbF7L6XB(j) : Integer.MAX_VALUE;
        int i3 = (this.softWrap || !C1406OooO0Oo.eyd3OXAZgV(this.overflow, C1406OooO0Oo.Ellipsis)) ? this.maxLines : 1;
        if (OooO0O0 != OyIbF7L6XB2) {
            OyIbF7L6XB2 = C6676OooO0o.OoooO00((int) ((float) Math.ceil((double) DxDJysLV5r().Wja3o2vx62())), OooO0O0, OyIbF7L6XB2);
        }
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(DxDJysLV5r(), C8275HISPj7KHQ7.Wja3o2vx62(OyIbF7L6XB2, C1483HISPj7KHQ7.SJowARcXwM(j), 5), i3, C1406OooO0Oo.eyd3OXAZgV(this.overflow, C1406OooO0Oo.Ellipsis));
        long OooOOOO = C8275HISPj7KHQ7.OooOOOO(j2, C9591OooOO0o.eyd3OXAZgV((int) ((float) Math.ceil((double) r7n8df4ovs.OooOOOO())), (int) ((float) Math.ceil((double) r7n8df4ovs.R7N8DF4OVS()))));
        OooOO0 oooOO03 = r1;
        OooOO0 oooOO04 = new OooOO0(this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, j);
        return new OooOO0O(oooOO03, r7n8df4ovs, OooOOOO);
    }

    public final void OooO0O0(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        HISPj7KHQ7 hISPj7KHQ7 = this.paragraphIntrinsics;
        if (hISPj7KHQ7 == null || layoutDirection != this.intrinsicsLayoutDirection || hISPj7KHQ7.HISPj7KHQ7()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            hISPj7KHQ7 = new HISPj7KHQ7(this.text, Wja3o2vx62.OoooO00(this.style, layoutDirection), this.placeholders, this.density, this.fontFamilyResolver);
        }
        this.paragraphIntrinsics = hISPj7KHQ7;
    }

    public final DxDJysLV5r OyIbF7L6XB() {
        return this.text;
    }

    public final List R7N8DF4OVS() {
        return this.placeholders;
    }

    public final OooOOO SJowARcXwM() {
        return this.style;
    }

    public final C1358OyIbF7L6XB Wja3o2vx62() {
        return this.fontFamilyResolver;
    }

    public final boolean cWbN6pumKk() {
        return this.softWrap;
    }

    public final int eyd3OXAZgV() {
        return this.maxLines;
    }

    public OooO0O0(DxDJysLV5r dxDJysLV5r, OooOOO oooOOO, int i, boolean z, int i2, C1491Wja3o2vx62 wja3o2vx62, C1358OyIbF7L6XB oyIbF7L6XB, List list) {
        this.text = dxDJysLV5r;
        this.style = oooOOO;
        this.maxLines = i;
        this.softWrap = z;
        this.overflow = i2;
        this.density = wja3o2vx62;
        this.fontFamilyResolver = oyIbF7L6XB;
        this.placeholders = list;
        if (i <= 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
}
