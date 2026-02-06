package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DrawEntity$Companion$onCommitAffectingDrawEntity$1 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    public static final DrawEntity$Companion$onCommitAffectingDrawEntity$1 INSTANCE = new DrawEntity$Companion$onCommitAffectingDrawEntity$1();

    public DrawEntity$Companion$onCommitAffectingDrawEntity$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "drawEntity");
        if (eyd3oxazgv.OooOoo0()) {
            eyd3oxazgv.invalidateCache = true;
            eyd3oxazgv.Wja3o2vx62().o00000OO();
        }
    }
}
