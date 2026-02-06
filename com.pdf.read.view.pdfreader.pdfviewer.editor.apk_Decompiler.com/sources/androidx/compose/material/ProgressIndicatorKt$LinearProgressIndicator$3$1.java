package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ProgressIndicatorKt$LinearProgressIndicator$3$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $color;
    final /* synthetic */ o00000O $firstLineHead$delegate;
    final /* synthetic */ o00000O $firstLineTail$delegate;
    final /* synthetic */ o00000O $secondLineHead$delegate;
    final /* synthetic */ o00000O $secondLineTail$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$3$1(long j, long j2, o00000O o00000o, o00000O o00000o2, o00000O o00000o3, o00000O o00000o4) {
        super(1);
        this.$backgroundColor = j;
        this.$color = j2;
        this.$firstLineHead$delegate = o00000o;
        this.$firstLineTail$delegate = o00000o2;
        this.$secondLineHead$delegate = o00000o3;
        this.$secondLineTail$delegate = o00000o4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM());
        C0318OooOoo.OooO0OO(sJowARcXwM, 0.0f, 1.0f, this.$backgroundColor, BsUTWEAMAI);
        if (((Number) this.$firstLineHead$delegate.getValue()).floatValue() - ((Number) this.$firstLineTail$delegate.getValue()).floatValue() > 0.0f) {
            C0318OooOoo.OooO0OO(sJowARcXwM, ((Number) this.$firstLineHead$delegate.getValue()).floatValue(), ((Number) this.$firstLineTail$delegate.getValue()).floatValue(), this.$color, BsUTWEAMAI);
        }
        if (((Number) this.$secondLineHead$delegate.getValue()).floatValue() - ((Number) this.$secondLineTail$delegate.getValue()).floatValue() > 0.0f) {
            C0318OooOoo.OooO0OO(sJowARcXwM, ((Number) this.$secondLineHead$delegate.getValue()).floatValue(), ((Number) this.$secondLineTail$delegate.getValue()).floatValue(), this.$color, BsUTWEAMAI);
        }
    }
}
