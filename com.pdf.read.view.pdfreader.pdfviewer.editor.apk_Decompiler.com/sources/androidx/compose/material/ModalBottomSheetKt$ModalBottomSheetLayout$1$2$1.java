package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00Ooo.C2586OoooO00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class ModalBottomSheetKt$ModalBottomSheetLayout$1$2$1 extends Lambda implements Function1<C1491Wja3o2vx62, C1492cWbN6pumKk> {
    final /* synthetic */ float $fullHeight;
    final /* synthetic */ C2586OoooO00 $sheetState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetLayout$1$2$1(C2586OoooO00 ooooO00, float f) {
        super(1);
        this.$sheetState = ooooO00;
        this.$fullHeight = f;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return new C1492cWbN6pumKk(m171invokeBjo55l4((C1491Wja3o2vx62) obj));
    }

    /* renamed from: invoke-Bjo55l4  reason: not valid java name */
    public final long m171invokeBjo55l4(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$offset");
        return Wja3o2vx62.HISPj7KHQ7(0, this.$sheetState.OooO00o().isEmpty() ? C8275HISPj7KHQ7.OoooOO0(this.$fullHeight) : C8275HISPj7KHQ7.OoooOO0(((Number) this.$sheetState.OooO0oo().getValue()).floatValue()));
    }
}
