package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000oOo.C1341OooO0Oo;
import oOOO0O0O.o0000oOo.C1347OooOO0O;
import oOOO0O0O.o0000oOo.C1355OooOOoo;
import oOOO0O0O.o0000oOo.C1356OooOo0;
import oOOO0O0O.o0000oOo.C1357OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FontFamilyResolverImpl$resolve$result$1 extends Lambda implements Function1<Function1<? super C1356OooOo0, ? extends Unit>, C1356OooOo0> {
    final /* synthetic */ C1355OooOOoo $typefaceRequest;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FontFamilyResolverImpl$resolve$result$1(Wja3o2vx62 wja3o2vx62, C1355OooOOoo oooOOoo) {
        super(1);
        this.this$0 = wja3o2vx62;
        this.$typefaceRequest = oooOOoo;
    }

    public final C1356OooOo0 invoke(Function1<? super C1356OooOo0, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "onAsyncCompletion");
        C1341OooO0Oo Wja3o2vx62 = this.this$0.fontListFontFamilyTypefaceAdapter;
        C1355OooOOoo oooOOoo = this.$typefaceRequest;
        C1347OooOO0O DxDJysLV5r = this.this$0.DxDJysLV5r();
        Function1 HISPj7KHQ7 = this.this$0.createDefaultTypeface;
        Wja3o2vx62.getClass();
        C8255OooO0o0.OooOOO0(oooOOoo, "typefaceRequest");
        C8255OooO0o0.OooOOO0(DxDJysLV5r, "platformFontLoader");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "createDefaultTypeface");
        C1357OooOo00 HISPj7KHQ72 = this.this$0.platformFamilyTypefaceAdapter.HISPj7KHQ7(this.$typefaceRequest, this.this$0.DxDJysLV5r(), function1, this.this$0.createDefaultTypeface);
        if (HISPj7KHQ72 != null) {
            return HISPj7KHQ72;
        }
        throw new IllegalStateException("Could not load font");
    }
}
