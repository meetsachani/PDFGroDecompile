package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2586OoooO00;

final class ModalBottomSheetKt$rememberModalBottomSheetState$2 extends Lambda implements Function0<C2586OoooO00> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<ModalBottomSheetValue, Boolean> $confirmStateChange;
    final /* synthetic */ ModalBottomSheetValue $initialValue;
    final /* synthetic */ boolean $skipHalfExpanded;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$rememberModalBottomSheetState$2(ModalBottomSheetValue modalBottomSheetValue, C0832DxDJysLV5r dxDJysLV5r, boolean z, Function1<? super ModalBottomSheetValue, Boolean> function1) {
        super(0);
        this.$initialValue = modalBottomSheetValue;
        this.$animationSpec = dxDJysLV5r;
        this.$skipHalfExpanded = z;
        this.$confirmStateChange = function1;
    }

    public final C2586OoooO00 invoke() {
        return new C2586OoooO00(this.$initialValue, this.$animationSpec, this.$skipHalfExpanded, this.$confirmStateChange);
    }
}
