package oOOO0O0O.o0000oOo;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOo.OooOO0  reason: case insensitive filesystem */
public final class C1346OooOO0 {
    private final C1351OooOOOO platformTypefaceResolver = new C1303OooOO0o(2);

    public final C1357OooOo00 HISPj7KHQ7(C1355OooOOoo oooOOoo, C1347OooOO0O oooOO0O, Function1 function1, Function1 function12) {
        Typeface typeface;
        C8255OooO0o0.OooOOO0(oooOOoo, "typefaceRequest");
        C8255OooO0o0.OooOOO0(oooOO0O, "platformFontLoader");
        C8255OooO0o0.OooOOO0(function1, "onAsyncCompletion");
        C8255OooO0o0.OooOOO0(function12, "createDefaultTypeface");
        C1338OooO00o Wja3o2vx62 = oooOOoo.Wja3o2vx62();
        if (Wja3o2vx62 == null ? true : Wja3o2vx62 instanceof C1359R7N8DF4OVS) {
            typeface = this.platformTypefaceResolver.OooO0O0(oooOOoo.DxDJysLV5r(), oooOOoo.eyd3OXAZgV());
        } else if (!(Wja3o2vx62 instanceof C1337OooO)) {
            return null;
        } else {
            typeface = this.platformTypefaceResolver.BsUTWEAMAI((C1337OooO) oooOOoo.Wja3o2vx62(), oooOOoo.DxDJysLV5r(), oooOOoo.eyd3OXAZgV());
        }
        return new C1357OooOo00(typeface, true);
    }
}
