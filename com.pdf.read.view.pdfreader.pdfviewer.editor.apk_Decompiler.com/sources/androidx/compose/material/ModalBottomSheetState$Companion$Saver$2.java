package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2586OoooO00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ModalBottomSheetState$Companion$Saver$2 extends Lambda implements Function1<ModalBottomSheetValue, C2586OoooO00> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<ModalBottomSheetValue, Boolean> $confirmStateChange;
    final /* synthetic */ boolean $skipHalfExpanded;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetState$Companion$Saver$2(C0832DxDJysLV5r dxDJysLV5r, boolean z, Function1<? super ModalBottomSheetValue, Boolean> function1) {
        super(1);
        this.$animationSpec = dxDJysLV5r;
        this.$skipHalfExpanded = z;
        this.$confirmStateChange = function1;
    }

    public final C2586OoooO00 invoke(ModalBottomSheetValue modalBottomSheetValue) {
        C8255OooO0o0.OooOOO0(modalBottomSheetValue, "it");
        return new C2586OoooO00(modalBottomSheetValue, this.$animationSpec, this.$skipHalfExpanded, this.$confirmStateChange);
    }
}
