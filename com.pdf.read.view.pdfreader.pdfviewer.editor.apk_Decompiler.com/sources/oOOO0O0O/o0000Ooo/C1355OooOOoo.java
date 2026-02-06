package oOOO0O0O.o0000oOo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOo.OooOOoo  reason: case insensitive filesystem */
public final class C1355OooOOoo {
    private final C1338OooO00o fontFamily;
    private final int fontStyle;
    private final int fontSynthesis;
    private final C1345OooO0oo fontWeight;
    private final Object resourceLoaderCacheKey;

    public C1355OooOOoo(C1338OooO00o oooO00o, C1345OooO0oo oooO0oo, int i, int i2, Object obj) {
        this.fontFamily = oooO00o;
        this.fontWeight = oooO0oo;
        this.fontStyle = i;
        this.fontSynthesis = i2;
        this.resourceLoaderCacheKey = obj;
    }

    public static C1355OooOOoo HISPj7KHQ7(C1355OooOOoo oooOOoo) {
        C1345OooO0oo oooO0oo = oooOOoo.fontWeight;
        int i = oooOOoo.fontStyle;
        int i2 = oooOOoo.fontSynthesis;
        Object obj = oooOOoo.resourceLoaderCacheKey;
        oooOOoo.getClass();
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        return new C1355OooOOoo((C1338OooO00o) null, oooO0oo, i, i2, obj);
    }

    public final C1345OooO0oo DxDJysLV5r() {
        return this.fontWeight;
    }

    public final C1338OooO00o Wja3o2vx62() {
        return this.fontFamily;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355OooOOoo)) {
            return false;
        }
        C1355OooOOoo oooOOoo = (C1355OooOOoo) obj;
        return C8255OooO0o0.OooO0o(this.fontFamily, oooOOoo.fontFamily) && C8255OooO0o0.OooO0o(this.fontWeight, oooOOoo.fontWeight) && C1342OooO0o.eyd3OXAZgV(this.fontStyle, oooOOoo.fontStyle) && C1344OooO0oO.BsUTWEAMAI(this.fontSynthesis, oooOOoo.fontSynthesis) && C8255OooO0o0.OooO0o(this.resourceLoaderCacheKey, oooOOoo.resourceLoaderCacheKey);
    }

    public final int eyd3OXAZgV() {
        return this.fontStyle;
    }

    public final int hashCode() {
        C1338OooO00o oooO00o = this.fontFamily;
        int i = 0;
        int hashCode = oooO00o == null ? 0 : oooO00o.hashCode();
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.fontSynthesis, C0810OooO0o.Wja3o2vx62(this.fontStyle, (this.fontWeight.hashCode() + (hashCode * 31)) * 31, 31), 31);
        Object obj = this.resourceLoaderCacheKey;
        if (obj != null) {
            i = obj.hashCode();
        }
        return Wja3o2vx62 + i;
    }

    public final String toString() {
        return "TypefaceRequest(fontFamily=" + this.fontFamily + ", fontWeight=" + this.fontWeight + ", fontStyle=" + C1342OooO0o.DxDJysLV5r(this.fontStyle) + ", fontSynthesis=" + C1344OooO0oO.R7N8DF4OVS(this.fontSynthesis) + ", resourceLoaderCacheKey=" + this.resourceLoaderCacheKey + ')';
    }
}
