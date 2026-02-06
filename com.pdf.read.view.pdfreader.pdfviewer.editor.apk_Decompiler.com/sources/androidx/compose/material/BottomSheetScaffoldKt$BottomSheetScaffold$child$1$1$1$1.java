package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class BottomSheetScaffoldKt$BottomSheetScaffold$child$1$1$1$1 extends Lambda implements Function1<C1488OyIbF7L6XB, Unit> {
    final /* synthetic */ C3036Oooo0oO $bottomSheetHeight$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffold$child$1$1$1$1(C3036Oooo0oO oooo0oO) {
        super(1);
        this.$bottomSheetHeight$delegate = oooo0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m159invokeozmzZPI(((C1488OyIbF7L6XB) obj).DxDJysLV5r());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-ozmzZPI  reason: not valid java name */
    public final void m159invokeozmzZPI(long j) {
        C3036Oooo0oO oooo0oO = this.$bottomSheetHeight$delegate;
        Float valueOf = Float.valueOf((float) ((int) (j & 4294967295L)));
        int i = OooO00o.HISPj7KHQ7;
        oooo0oO.setValue(valueOf);
    }
}
