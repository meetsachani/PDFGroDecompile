package coil.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3468DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;
import oOOO0O0O.o0ooOO.OooO0O0;

final class SubcomposeAsyncImageKt$SubcomposeAsyncImage$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ Function4<OooO0O0, C3473Wja3o2vx62, C3061cWbN6pumKk, Integer, Unit> $error;
    final /* synthetic */ int $filterQuality;
    final /* synthetic */ cWbN6pumKk $imageLoader;
    final /* synthetic */ Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> $loading;
    final /* synthetic */ Object $model;
    final /* synthetic */ oOOO0O0O.o000000o.OooO0O0 $modifier;
    final /* synthetic */ Function1<C3473Wja3o2vx62, Unit> $onError;
    final /* synthetic */ Function1<C3475eyd3OXAZgV, Unit> $onLoading;
    final /* synthetic */ Function1<C3468DxDJysLV5r, Unit> $onSuccess;
    final /* synthetic */ Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> $success;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubcomposeAsyncImageKt$SubcomposeAsyncImage$1(Object obj, String str, cWbN6pumKk cwbn6pumkk, oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function4<? super OooO0O0, ? super C3475eyd3OXAZgV, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, Function4<? super OooO0O0, ? super C3468DxDJysLV5r, ? super C3061cWbN6pumKk, ? super Integer, Unit> function42, Function4<? super OooO0O0, ? super C3473Wja3o2vx62, ? super C3061cWbN6pumKk, ? super Integer, Unit> function43, Function1<? super C3475eyd3OXAZgV, Unit> function1, Function1<? super C3468DxDJysLV5r, Unit> function12, Function1<? super C3473Wja3o2vx62, Unit> function13, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        super(2);
        this.$model = obj;
        this.$contentDescription = str;
        this.$imageLoader = cwbn6pumkk;
        this.$modifier = oooO0O0;
        this.$loading = function4;
        this.$success = function42;
        this.$error = function43;
        this.$onLoading = function1;
        this.$onSuccess = function12;
        this.$onError = function13;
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
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Object obj = this.$model;
        Object obj2 = obj;
        Wja3o2vx62.BsUTWEAMAI(obj2, this.$contentDescription, this.$imageLoader, this.$modifier, this.$loading, this.$success, this.$error, this.$onLoading, this.$onSuccess, this.$onError, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, cwbn6pumkk2, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
