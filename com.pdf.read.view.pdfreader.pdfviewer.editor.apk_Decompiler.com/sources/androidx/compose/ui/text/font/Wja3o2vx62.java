package androidx.compose.ui.text.font;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000oOo.C1336HISPj7KHQ7;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1339OooO0O0;
import oOOO0O0O.o0000oOo.C1341OooO0Oo;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o0000oOo.C1346OooOO0;
import oOOO0O0O.o0000oOo.C1347OooOO0O;
import oOOO0O0O.o0000oOo.C1349OooOOO;
import oOOO0O0O.o0000oOo.C1355OooOOoo;
import oOOO0O0O.o0000oOo.C1356OooOo0;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o0000oOo.C1361Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements C1358OyIbF7L6XB {
    /* access modifiers changed from: private */
    public final Function1<C1355OooOOoo, Object> createDefaultTypeface = new FontFamilyResolverImpl$createDefaultTypeface$1(this);
    /* access modifiers changed from: private */
    public final C1341OooO0Oo fontListFontFamilyTypefaceAdapter;
    /* access modifiers changed from: private */
    public final C1346OooOO0 platformFamilyTypefaceAdapter;
    private final C1347OooOO0O platformFontLoader;
    private final C1349OooOOO platformResolveInterceptor;
    private final eyd3OXAZgV typefaceRequestCache;

    public Wja3o2vx62(C1336HISPj7KHQ7 hISPj7KHQ7, C1361Wja3o2vx62 wja3o2vx62) {
        eyd3OXAZgV Wja3o2vx62 = C1339OooO0O0.Wja3o2vx62();
        C1341OooO0Oo oooO0Oo = new C1341OooO0Oo(C1339OooO0O0.HISPj7KHQ7());
        C1346OooOO0 oooOO0 = new C1346OooOO0();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "typefaceRequestCache");
        this.platformFontLoader = hISPj7KHQ7;
        this.platformResolveInterceptor = wja3o2vx62;
        this.typefaceRequestCache = Wja3o2vx62;
        this.fontListFontFamilyTypefaceAdapter = oooO0Oo;
        this.platformFamilyTypefaceAdapter = oooOO0;
    }

    public final C1356OooOo0 BsUTWEAMAI(C1355OooOOoo oooOOoo) {
        return this.typefaceRequestCache.eyd3OXAZgV(oooOOoo, new FontFamilyResolverImpl$resolve$result$1(this, oooOOoo));
    }

    public final C1347OooOO0O DxDJysLV5r() {
        return this.platformFontLoader;
    }

    public final C1356OooOo0 R7N8DF4OVS(C1338OooO00o oooO00o, C1345OooO0oo oooO0oo, int i, int i2) {
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        this.platformResolveInterceptor.getClass();
        C1345OooO0oo HISPj7KHQ7 = this.platformResolveInterceptor.HISPj7KHQ7(oooO0oo);
        this.platformResolveInterceptor.getClass();
        this.platformResolveInterceptor.getClass();
        return BsUTWEAMAI(new C1355OooOOoo(oooO00o, HISPj7KHQ7, i, i2, ((C1336HISPj7KHQ7) this.platformFontLoader).HISPj7KHQ7()));
    }
}
