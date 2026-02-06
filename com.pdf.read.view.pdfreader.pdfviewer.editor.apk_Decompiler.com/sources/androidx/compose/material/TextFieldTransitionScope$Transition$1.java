package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextFieldTransitionScope$Transition$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function6<Float, OooOO0O, OooOO0O, Float, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function3<InputPhase, C3061cWbN6pumKk, Integer, OooOO0O> $contentColor;
    final /* synthetic */ long $focusedTextStyleColor;
    final /* synthetic */ InputPhase $inputState;
    final /* synthetic */ boolean $showLabel;
    final /* synthetic */ C0340OoooOoo $tmp0_rcvr;
    final /* synthetic */ long $unfocusedTextStyleColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldTransitionScope$Transition$1(C0340OoooOoo ooooOoo, InputPhase inputPhase, long j, long j2, Function3<? super InputPhase, ? super C3061cWbN6pumKk, ? super Integer, OooOO0O> function3, boolean z, Function6<? super Float, ? super OooOO0O, ? super OooOO0O, ? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function6, int i) {
        super(2);
        this.$tmp0_rcvr = ooooOoo;
        this.$inputState = inputPhase;
        this.$focusedTextStyleColor = j;
        this.$unfocusedTextStyleColor = j2;
        this.$contentColor = function3;
        this.$showLabel = z;
        this.$content = function6;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.HISPj7KHQ7(this.$inputState, this.$focusedTextStyleColor, this.$unfocusedTextStyleColor, this.$contentColor, this.$showLabel, this.$content, cwbn6pumkk, this.$$changed | 1);
    }
}
