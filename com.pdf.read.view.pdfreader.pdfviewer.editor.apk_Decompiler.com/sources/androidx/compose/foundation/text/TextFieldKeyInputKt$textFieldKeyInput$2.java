package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.input.key.HISPj7KHQ7;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.OooOOO0;
import oOOO0O0O.o00Oo0.OooOOO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldKeyInputKt$textFieldKeyInput$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $editable;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $onValueChange;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ OooOOO0 $undoManager;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldKeyInputKt$textFieldKeyInput$2(OooO0o oooO0o, SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62, boolean z, boolean z2, C1377OooO0oO oooO0oO, OooOOO0 oooOOO0, Function1<? super Wja3o2vx62, Unit> function1) {
        super(3);
        this.$state = oooO0o;
        this.$manager = sJowARcXwM;
        this.$value = wja3o2vx62;
        this.$editable = z;
        this.$singleLine = z2;
        this.$offsetMapping = oooO0oO;
        this.$undoManager = oooOOO0;
        this.$onValueChange = function1;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 58482146, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new Object();
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(OyIbF7L6XB.o0000OO0, new Function1<oOOO0O0O.o0000O0.Wja3o2vx62, Boolean>(new C0299OooO0Oo(this.$state, this.$manager, this.$value, this.$editable, this.$singleLine, (OooOOO) cWbN6pumKk, this.$offsetMapping, this.$undoManager, this.$onValueChange)) {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m118invokeZmokQxo(((oOOO0O0O.o0000O0.Wja3o2vx62) obj).HISPj7KHQ7());
            }

            /* renamed from: invoke-ZmokQxo  reason: not valid java name */
            public final Boolean m118invokeZmokQxo(KeyEvent keyEvent) {
                C8255OooO0o0.OooOOO0(keyEvent, "p0");
                return Boolean.valueOf(((C0299OooO0Oo) this.receiver).R7N8DF4OVS(keyEvent));
            }
        });
        dxDJysLV5r.OooOo(false);
        return Wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
