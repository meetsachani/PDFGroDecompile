package androidx.compose.ui.text.font;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000oOo.C1341OooO0Oo;
import oOOO0O0O.o0000oOo.C1347OooOO0O;
import oOOO0O0O.o0000oOo.C1355OooOOoo;
import oOOO0O0O.o0000oOo.C1356OooOo0;
import oOOO0O0O.o0000oOo.C1357OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FontFamilyResolverImpl$preload$2 extends Lambda implements Function1<C1355OooOOoo, C1356OooOo0> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FontFamilyResolverImpl$preload$2(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.this$0 = wja3o2vx62;
    }

    public final C1356OooOo0 invoke(C1355OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(oooOOoo, "typeRequest");
        C1341OooO0Oo Wja3o2vx62 = this.this$0.fontListFontFamilyTypefaceAdapter;
        C1347OooOO0O DxDJysLV5r = this.this$0.DxDJysLV5r();
        AnonymousClass1 r2 = AnonymousClass1.INSTANCE;
        Function1 HISPj7KHQ7 = this.this$0.createDefaultTypeface;
        Wja3o2vx62.getClass();
        C8255OooO0o0.OooOOO0(DxDJysLV5r, "platformFontLoader");
        C8255OooO0o0.OooOOO0(r2, "onAsyncCompletion");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "createDefaultTypeface");
        C1357OooOo00 HISPj7KHQ72 = this.this$0.platformFamilyTypefaceAdapter.HISPj7KHQ7(oooOOoo, this.this$0.DxDJysLV5r(), AnonymousClass2.INSTANCE, this.this$0.createDefaultTypeface);
        if (HISPj7KHQ72 != null) {
            return HISPj7KHQ72;
        }
        throw new IllegalStateException("Could not load font");
    }
}
