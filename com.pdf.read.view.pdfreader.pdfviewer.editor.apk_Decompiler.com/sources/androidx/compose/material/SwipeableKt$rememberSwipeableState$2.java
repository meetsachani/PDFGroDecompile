package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;

final class SwipeableKt$rememberSwipeableState$2 extends Lambda implements Function0<C0333OoooO00> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<Object, Boolean> $confirmStateChange;
    final /* synthetic */ Object $initialValue;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableKt$rememberSwipeableState$2(Object obj, C0832DxDJysLV5r dxDJysLV5r, Function1<Object, Boolean> function1) {
        super(0);
        this.$initialValue = obj;
        this.$animationSpec = dxDJysLV5r;
        this.$confirmStateChange = function1;
    }

    public final C0333OoooO00 invoke() {
        return new C0333OoooO00(this.$initialValue, this.$animationSpec, this.$confirmStateChange);
    }
}
