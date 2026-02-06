package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.R7N8DF4OVS;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class OutlinedTextFieldMeasurePolicy$measure$2 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $borderPlaceable;
    final /* synthetic */ int $height;
    final /* synthetic */ C1186OooOoO $labelPlaceable;
    final /* synthetic */ C1186OooOoO $leadingPlaceable;
    final /* synthetic */ C1186OooOoO $placeholderPlaceable;
    final /* synthetic */ C1186OooOoO $textFieldPlaceable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ C1186OooOoO $trailingPlaceable;
    final /* synthetic */ int $width;
    final /* synthetic */ C0319OooOoo0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OutlinedTextFieldMeasurePolicy$measure$2(int i, int i2, C1186OooOoO oooOoO, C1186OooOoO oooOoO2, C1186OooOoO oooOoO3, C1186OooOoO oooOoO4, C1186OooOoO oooOoO5, C1186OooOoO oooOoO6, C0319OooOoo0 oooOoo0, C1179OooOOOo oooOOOo) {
        super(1);
        this.$height = i;
        this.$width = i2;
        this.$leadingPlaceable = oooOoO;
        this.$trailingPlaceable = oooOoO2;
        this.$textFieldPlaceable = oooOoO3;
        this.$labelPlaceable = oooOoO4;
        this.$placeholderPlaceable = oooOoO5;
        this.$borderPlaceable = oooOoO6;
        this.this$0 = oooOoo0;
        this.$this_measure = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        int i;
        int i2;
        float f;
        C1187OooOoO0 oooOoO02 = oooOoO0;
        C8255OooO0o0.OooOOO0(oooOoO02, "$this$layout");
        int i3 = this.$height;
        int i4 = this.$width;
        C1186OooOoO oooOoO = this.$leadingPlaceable;
        C1186OooOoO oooOoO2 = this.$trailingPlaceable;
        C1186OooOoO oooOoO3 = this.$textFieldPlaceable;
        C1186OooOoO oooOoO4 = this.$labelPlaceable;
        C1186OooOoO oooOoO5 = this.$placeholderPlaceable;
        C1186OooOoO oooOoO6 = this.$borderPlaceable;
        float R7N8DF4OVS = this.this$0.animationProgress;
        boolean SJowARcXwM = this.this$0.singleLine;
        float R7N8DF4OVS2 = this.$this_measure.R7N8DF4OVS();
        LayoutDirection layoutDirection = this.$this_measure.getLayoutDirection();
        C0971OooOoO cWbN6pumKk = this.this$0.paddingValues;
        int i5 = C0317OooOoOO.HISPj7KHQ7;
        C0973OooOoOO oooOoOO = (C0973OooOoOO) cWbN6pumKk;
        int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(oooOoOO.DxDJysLV5r() * R7N8DF4OVS2);
        int OoooOO02 = C8275HISPj7KHQ7.OoooOO0(C8368OooOo0o.OooOO0(oooOoOO, layoutDirection) * R7N8DF4OVS2);
        float eyd3OXAZgV = C0336OoooOOO.eyd3OXAZgV() * R7N8DF4OVS2;
        if (oooOoO != null) {
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO, 0, ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO.OooO0oO(), i3));
        }
        if (oooOoO2 != null) {
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO2, i4 - oooOoO2.OooOoOO(), ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO2.OooO0oO(), i3));
        }
        if (oooOoO4 != null) {
            if (SJowARcXwM) {
                i2 = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO4.OooO0oO(), i3);
            } else {
                i2 = OoooOO0;
            }
            float f2 = ((float) 1) - R7N8DF4OVS;
            float OooO0oO = (((float) i2) * f2) - (((float) (oooOoO4.OooO0oO() / 2)) * R7N8DF4OVS);
            if (oooOoO == null) {
                f = 0.0f;
            } else {
                f = (((float) C0336OoooOOO.OyIbF7L6XB(oooOoO)) - eyd3OXAZgV) * f2;
            }
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO4, C8275HISPj7KHQ7.OoooOO0(f) + OoooOO02, C8275HISPj7KHQ7.OoooOO0(OooO0oO));
        }
        if (SJowARcXwM) {
            i = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO3.OooO0oO(), i3);
        } else {
            i = OoooOO0;
        }
        C1187OooOoO0.OooO00o(oooOoO02, oooOoO3, C0336OoooOOO.OyIbF7L6XB(oooOoO), Math.max(i, C0336OoooOOO.SJowARcXwM(oooOoO4) / 2));
        if (oooOoO5 != null) {
            if (SJowARcXwM) {
                OoooOO0 = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO5.OooO0oO(), i3);
            }
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO5, C0336OoooOOO.OyIbF7L6XB(oooOoO), OoooOO0);
        }
        C1187OooOoO0.SJowARcXwM(oooOoO6, C1492cWbN6pumKk.Zero, 0.0f);
    }
}
