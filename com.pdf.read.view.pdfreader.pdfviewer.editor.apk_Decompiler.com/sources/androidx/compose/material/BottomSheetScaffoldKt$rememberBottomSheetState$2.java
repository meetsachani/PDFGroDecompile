package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2543OooO00o;

final class BottomSheetScaffoldKt$rememberBottomSheetState$2 extends Lambda implements Function0<C2543OooO00o> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<BottomSheetValue, Boolean> $confirmStateChange;
    final /* synthetic */ BottomSheetValue $initialValue;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$rememberBottomSheetState$2(BottomSheetValue bottomSheetValue, C0832DxDJysLV5r dxDJysLV5r, Function1<? super BottomSheetValue, Boolean> function1) {
        super(0);
        this.$initialValue = bottomSheetValue;
        this.$animationSpec = dxDJysLV5r;
        this.$confirmStateChange = function1;
    }

    public final C2543OooO00o invoke() {
        return new C2543OooO00o(this.$initialValue, this.$animationSpec, this.$confirmStateChange);
    }
}
