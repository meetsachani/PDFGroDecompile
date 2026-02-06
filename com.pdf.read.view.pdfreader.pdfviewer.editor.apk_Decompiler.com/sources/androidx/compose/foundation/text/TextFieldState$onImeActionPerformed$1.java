package androidx.compose.foundation.text;

import androidx.compose.ui.focus.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.BsUTWEAMAI;
import oOOO0O0O.o00000O.HISPj7KHQ7;
import oOOO0O0O.o0000oo0.C1388OyIbF7L6XB;
import oOOO0O0O.o00O0O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldState$onImeActionPerformed$1 extends Lambda implements Function1<C1388OyIbF7L6XB, Unit> {
    final /* synthetic */ OooO0o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldState$onImeActionPerformed$1(OooO0o oooO0o) {
        super(1);
        this.this$0 = oooO0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m123invokeKlQnJC8(((C1388OyIbF7L6XB) obj).OooO0O0());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-KlQnJC8  reason: not valid java name */
    public final void m123invokeKlQnJC8(int i) {
        Function1 function1;
        Unit unit;
        DxDJysLV5r HISPj7KHQ7 = this.this$0.keyboardActionRunner;
        HISPj7KHQ7.getClass();
        if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Done)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().Wja3o2vx62();
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Go)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().eyd3OXAZgV();
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Next)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().DxDJysLV5r();
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Previous)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().BsUTWEAMAI();
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Search)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().R7N8DF4OVS();
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Send)) {
            function1 = HISPj7KHQ7.HISPj7KHQ7().cWbN6pumKk();
        } else {
            if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Default) ? true : C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.None)) {
                function1 = null;
            } else {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
        }
        if (function1 != null) {
            function1.invoke(HISPj7KHQ7);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Next)) {
            BsUTWEAMAI bsUTWEAMAI = HISPj7KHQ7.Wja3o2vx62;
            if (bsUTWEAMAI != null) {
                ((eyd3OXAZgV) bsUTWEAMAI).BsUTWEAMAI(HISPj7KHQ7.Next);
            } else {
                C8255OooO0o0.Ooooo00("focusManager");
                throw null;
            }
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(i, C1388OyIbF7L6XB.Previous)) {
            BsUTWEAMAI bsUTWEAMAI2 = HISPj7KHQ7.Wja3o2vx62;
            if (bsUTWEAMAI2 != null) {
                ((eyd3OXAZgV) bsUTWEAMAI2).BsUTWEAMAI(HISPj7KHQ7.Previous);
            } else {
                C8255OooO0o0.Ooooo00("focusManager");
                throw null;
            }
        }
    }
}
