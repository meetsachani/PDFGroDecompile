package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2543OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BottomSheetState$Companion$Saver$2 extends Lambda implements Function1<BottomSheetValue, C2543OooO00o> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<BottomSheetValue, Boolean> $confirmStateChange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetState$Companion$Saver$2(C0832DxDJysLV5r dxDJysLV5r, Function1<? super BottomSheetValue, Boolean> function1) {
        super(1);
        this.$animationSpec = dxDJysLV5r;
        this.$confirmStateChange = function1;
    }

    public final C2543OooO00o invoke(BottomSheetValue bottomSheetValue) {
        C8255OooO0o0.OooOOO0(bottomSheetValue, "it");
        return new C2543OooO00o(bottomSheetValue, this.$animationSpec, this.$confirmStateChange);
    }
}
