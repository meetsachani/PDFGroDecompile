package androidx.compose.material;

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
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class TextFieldMeasurePolicy$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ int $effectiveLabelBaseline;
    final /* synthetic */ int $height;
    final /* synthetic */ C1186OooOoO $labelPlaceable;
    final /* synthetic */ int $lastBaseline;
    final /* synthetic */ C1186OooOoO $leadingPlaceable;
    final /* synthetic */ C1186OooOoO $placeholderPlaceable;
    final /* synthetic */ C1186OooOoO $textFieldPlaceable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ int $topPadding;
    final /* synthetic */ int $topPaddingValue;
    final /* synthetic */ C1186OooOoO $trailingPlaceable;
    final /* synthetic */ int $width;
    final /* synthetic */ C0338OoooOo0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldMeasurePolicy$measure$1(C1186OooOoO oooOoO, int i, int i2, int i3, int i4, C1186OooOoO oooOoO2, C1186OooOoO oooOoO3, C1186OooOoO oooOoO4, C1186OooOoO oooOoO5, C0338OoooOo0 ooooOo0, int i5, int i6, C1179OooOOOo oooOOOo) {
        super(1);
        this.$labelPlaceable = oooOoO;
        this.$topPaddingValue = i;
        this.$lastBaseline = i2;
        this.$width = i3;
        this.$height = i4;
        this.$textFieldPlaceable = oooOoO2;
        this.$placeholderPlaceable = oooOoO3;
        this.$leadingPlaceable = oooOoO4;
        this.$trailingPlaceable = oooOoO5;
        this.this$0 = ooooOo0;
        this.$effectiveLabelBaseline = i5;
        this.$topPadding = i6;
        this.$this_measure = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        int i;
        int i2;
        C1187OooOoO0 oooOoO02 = oooOoO0;
        C8255OooO0o0.OooOOO0(oooOoO02, "$this$layout");
        C1186OooOoO oooOoO = this.$labelPlaceable;
        if (oooOoO != null) {
            int i3 = this.$topPaddingValue - this.$lastBaseline;
            if (i3 < 0) {
                i3 = 0;
            }
            int i4 = this.$width;
            int i5 = this.$height;
            C1186OooOoO oooOoO2 = this.$textFieldPlaceable;
            C1186OooOoO oooOoO3 = this.$placeholderPlaceable;
            C1186OooOoO oooOoO4 = this.$leadingPlaceable;
            C1186OooOoO oooOoO5 = this.$trailingPlaceable;
            boolean SJowARcXwM = this.this$0.singleLine;
            int i6 = this.$effectiveLabelBaseline + this.$topPadding;
            float R7N8DF4OVS = this.this$0.animationProgress;
            float R7N8DF4OVS2 = this.$this_measure.R7N8DF4OVS();
            int i7 = C0337OoooOOo.HISPj7KHQ7;
            if (oooOoO4 != null) {
                C1187OooOoO0.OooO00o(oooOoO02, oooOoO4, 0, ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO4.OooO0oO(), i5));
            }
            if (oooOoO5 != null) {
                C1187OooOoO0.OooO00o(oooOoO02, oooOoO5, i4 - oooOoO5.OooOoOO(), ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO5.OooO0oO(), i5));
            }
            if (SJowARcXwM) {
                i2 = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO.OooO0oO(), i5);
            } else {
                i2 = C8275HISPj7KHQ7.OoooOO0(C0336OoooOOO.R7N8DF4OVS() * R7N8DF4OVS2);
            }
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO, C0336OoooOOO.OyIbF7L6XB(oooOoO4), i2 - C8275HISPj7KHQ7.OoooOO0(((float) (i2 - i3)) * R7N8DF4OVS));
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO2, C0336OoooOOO.OyIbF7L6XB(oooOoO4), i6);
            if (oooOoO3 != null) {
                C1187OooOoO0.OooO00o(oooOoO02, oooOoO3, C0336OoooOOO.OyIbF7L6XB(oooOoO4), i6);
                return;
            }
            return;
        }
        int i8 = this.$width;
        int i9 = this.$height;
        C1186OooOoO oooOoO6 = this.$textFieldPlaceable;
        C1186OooOoO oooOoO7 = this.$placeholderPlaceable;
        C1186OooOoO oooOoO8 = this.$leadingPlaceable;
        C1186OooOoO oooOoO9 = this.$trailingPlaceable;
        boolean SJowARcXwM2 = this.this$0.singleLine;
        float R7N8DF4OVS3 = this.$this_measure.R7N8DF4OVS();
        C0971OooOoO cWbN6pumKk = this.this$0.paddingValues;
        int i10 = C0337OoooOOo.HISPj7KHQ7;
        int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(((C0973OooOoOO) cWbN6pumKk).DxDJysLV5r() * R7N8DF4OVS3);
        if (oooOoO8 != null) {
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO8, 0, ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO8.OooO0oO(), i9));
        }
        if (oooOoO9 != null) {
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO9, i8 - oooOoO9.OooOoOO(), ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO9.OooO0oO(), i9));
        }
        if (SJowARcXwM2) {
            i = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO6.OooO0oO(), i9);
        } else {
            i = OoooOO0;
        }
        C1187OooOoO0.OooO00o(oooOoO02, oooOoO6, C0336OoooOOO.OyIbF7L6XB(oooOoO8), i);
        if (oooOoO7 != null) {
            if (SJowARcXwM2) {
                OoooOO0 = ((R7N8DF4OVS) C1079HISPj7KHQ7.OyIbF7L6XB()).HISPj7KHQ7(oooOoO7.OooO0oO(), i9);
            }
            C1187OooOoO0.OooO00o(oooOoO02, oooOoO7, C0336OoooOOO.OyIbF7L6XB(oooOoO8), OoooOO0);
        }
    }
}
