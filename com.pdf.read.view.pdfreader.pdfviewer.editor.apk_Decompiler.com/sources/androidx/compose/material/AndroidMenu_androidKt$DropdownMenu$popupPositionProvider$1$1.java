package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1 extends Lambda implements Function2<C1490SJowARcXwM, C1490SJowARcXwM, Unit> {
    final /* synthetic */ C3036Oooo0oO $transformOriginState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1(C3036Oooo0oO oooo0oO) {
        super(2);
        this.$transformOriginState = oooo0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1490SJowARcXwM) obj, (C1490SJowARcXwM) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(C1490SJowARcXwM sJowARcXwM, C1490SJowARcXwM sJowARcXwM2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "parentBounds");
        C8255OooO0o0.OooOOO0(sJowARcXwM2, "menuBounds");
        this.$transformOriginState.setValue(new C1120OoooO0O(C0314OooOo0o.DxDJysLV5r(sJowARcXwM, sJowARcXwM2)));
    }
}
