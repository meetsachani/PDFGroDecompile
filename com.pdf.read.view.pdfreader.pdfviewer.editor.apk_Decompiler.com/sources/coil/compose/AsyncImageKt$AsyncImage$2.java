package coil.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;

final class AsyncImageKt$AsyncImage$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ int $filterQuality;
    final /* synthetic */ cWbN6pumKk $imageLoader;
    final /* synthetic */ Object $model;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<C3467BsUTWEAMAI, Unit> $onState;
    final /* synthetic */ Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> $transform;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AsyncImageKt$AsyncImage$2(Object obj, String str, cWbN6pumKk cwbn6pumkk, OooO0O0 oooO0O0, Function1<? super C3467BsUTWEAMAI, ? extends C3467BsUTWEAMAI> function1, Function1<? super C3467BsUTWEAMAI, Unit> function12, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        super(2);
        this.$model = obj;
        this.$contentDescription = str;
        this.$imageLoader = cwbn6pumkk;
        this.$modifier = oooO0O0;
        this.$transform = function1;
        this.$onState = function12;
        this.$alignment = dxDJysLV5r;
        this.$contentScale = r7n8df4ovs;
        this.$alpha = f;
        this.$colorFilter = oooOO0o;
        this.$filterQuality = i;
        this.$$changed = i2;
        this.$$changed1 = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.Wja3o2vx62(this.$model, this.$contentDescription, this.$imageLoader, this.$modifier, this.$transform, this.$onState, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, cwbn6pumkk, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
