package coil.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.OooooOo.C0955OooO0oo;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oOo0o.C3151SJowARcXwM;
import oOOO0O0O.o0ooOO.OooO00o;
import oOOO0O0O.o0ooOO.OooO0O0;

final class SubcomposeAsyncImageKt$SubcomposeAsyncImage$3 extends Lambda implements Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ BsUTWEAMAI $painter;
    final /* synthetic */ C3151SJowARcXwM $sizeResolver;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubcomposeAsyncImageKt$SubcomposeAsyncImage$3(C3151SJowARcXwM sJowARcXwM, Function3<? super OooO0O0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, BsUTWEAMAI bsUTWEAMAI, String str, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i) {
        super(3);
        this.$sizeResolver = sJowARcXwM;
        this.$content = function3;
        this.$painter = bsUTWEAMAI;
        this.$contentDescription = str;
        this.$alignment = dxDJysLV5r;
        this.$contentScale = r7n8df4ovs;
        this.$alpha = f;
        this.$colorFilter = oooOO0o;
        this.$$dirty1 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0954OooO0oO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C0954OooO0oO oooO0oO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 14) == 0) {
            i |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0oO) ? 4 : 2;
        }
        if ((i & 91) == 18) {
            androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        C0955OooO0oo oooO0oo = (C0955OooO0oo) oooO0oO;
        ((SJowARcXwM) this.$sizeResolver).SJowARcXwM(oooO0oo.Wja3o2vx62());
        this.$content.invoke(new OooO00o(oooO0oo, this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter), cwbn6pumkk, Integer.valueOf(this.$$dirty1 & 112));
    }
}
