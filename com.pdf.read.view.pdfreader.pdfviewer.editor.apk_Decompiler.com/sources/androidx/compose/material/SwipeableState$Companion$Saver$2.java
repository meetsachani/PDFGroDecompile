package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SwipeableState$Companion$Saver$2 extends Lambda implements Function1<Object, C0333OoooO00> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<Object, Boolean> $confirmStateChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableState$Companion$Saver$2(C0832DxDJysLV5r dxDJysLV5r, Function1<Object, Boolean> function1) {
        super(1);
        this.$animationSpec = dxDJysLV5r;
        this.$confirmStateChange = function1;
    }

    public final C0333OoooO00 invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        return new C0333OoooO00(obj, this.$animationSpec, this.$confirmStateChange);
    }
}
