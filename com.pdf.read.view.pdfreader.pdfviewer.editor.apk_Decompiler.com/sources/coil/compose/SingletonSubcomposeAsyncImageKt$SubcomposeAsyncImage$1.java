package coil.compose;

import androidx.compose.runtime.C0346OooO0Oo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.BsUTWEAMAI;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1288cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3468DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;
import oOOO0O0O.o0ooOO.OooO0O0;

final class SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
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
    final /* synthetic */ Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> $loading;
    final /* synthetic */ Object $model;
    final /* synthetic */ oOOO0O0O.o000000o.OooO0O0 $modifier;
    final /* synthetic */ Function1<C3473Wja3o2vx62, Unit> $onError;
    final /* synthetic */ Function1<C3475eyd3OXAZgV, Unit> $onLoading;
    final /* synthetic */ Function1<C3468DxDJysLV5r, Unit> $onSuccess;
    final /* synthetic */ Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> $success;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1(Object obj, String str, oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function4<? super OooO0O0, ? super C3475eyd3OXAZgV, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, Function4<? super OooO0O0, ? super C3468DxDJysLV5r, ? super C3061cWbN6pumKk, ? super Integer, Unit> function42, Function4<? super OooO0O0, ? super C3473Wja3o2vx62, ? super C3061cWbN6pumKk, ? super Integer, Unit> function43, Function1<? super C3475eyd3OXAZgV, Unit> function1, Function1<? super C3468DxDJysLV5r, Unit> function12, Function1<? super C3473Wja3o2vx62, Unit> function13, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        super(2);
        this.$model = obj;
        this.$contentDescription = str;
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
        int i2;
        int i3;
        Object obj = this.$model;
        String str = this.$contentDescription;
        oOOO0O0O.o000000o.OooO0O0 oooO0O0 = this.$modifier;
        Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> function4 = this.$loading;
        Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> function42 = this.$success;
        Function4<OooO0O0, C3473Wja3o2vx62, C3061cWbN6pumKk, Integer, Unit> function43 = this.$error;
        Function1<C3475eyd3OXAZgV, Unit> function1 = this.$onLoading;
        Function1<C3468DxDJysLV5r, Unit> function12 = this.$onSuccess;
        Function1<C3473Wja3o2vx62, Unit> function13 = this.$onError;
        DxDJysLV5r dxDJysLV5r = this.$alignment;
        R7N8DF4OVS r7n8df4ovs = this.$contentScale;
        float f = this.$alpha;
        C1093OooOO0o oooOO0o = this.$colorFilter;
        int i4 = this.$filterQuality;
        int i5 = this.$$changed | 1;
        int i6 = this.$$changed1;
        int i7 = i4;
        int i8 = this.$$default;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        oOOO0O0O.o000000o.OooO0O0 oooO0O02 = oooO0O0;
        dxDJysLV5r2.o0ooOOo(1047090393);
        OyIbF7L6XB oyIbF7L6XB = (i8 & 4) != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O02;
        Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> function44 = (i8 & 8) != 0 ? null : function4;
        Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> function45 = (i8 & 16) != 0 ? null : function42;
        Function4<OooO0O0, C3473Wja3o2vx62, C3061cWbN6pumKk, Integer, Unit> function46 = (i8 & 32) != 0 ? null : function43;
        Function1<C3475eyd3OXAZgV, Unit> function14 = (i8 & 64) != 0 ? null : function1;
        Function1<C3468DxDJysLV5r, Unit> function15 = (i8 & 128) != 0 ? null : function12;
        Function1<C3473Wja3o2vx62, Unit> function16 = (i8 & 256) != 0 ? null : function13;
        DxDJysLV5r BsUTWEAMAI = (i8 & 512) != 0 ? C1079HISPj7KHQ7.BsUTWEAMAI() : dxDJysLV5r;
        R7N8DF4OVS HISPj7KHQ7 = (i8 & 1024) != 0 ? BsUTWEAMAI.HISPj7KHQ7() : r7n8df4ovs;
        float f2 = (i8 & 2048) != 0 ? 1.0f : f;
        C1093OooOO0o oooOO0o2 = (i8 & 4096) != 0 ? null : oooOO0o;
        if ((i8 & 8192) != 0) {
            C1286SJowARcXwM.SJowARcXwM.getClass();
            i3 = i6 & -7169;
            i2 = C1288cWbN6pumKk.Wja3o2vx62();
        } else {
            i3 = i6;
            i2 = i7;
        }
        int i9 = i5 << 3;
        int i10 = i3 << 3;
        int i11 = i8;
        int i12 = i6;
        String str2 = str;
        Object obj2 = obj;
        Wja3o2vx62.BsUTWEAMAI(obj, str, Wja3o2vx62.OooOoO(OooO00o.HISPj7KHQ7(), dxDJysLV5r2), oyIbF7L6XB, function44, function45, function46, function14, function15, function16, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i2, dxDJysLV5r2, (i5 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i9 & 7168) | (i9 & 57344) | (458752 & i9) | (3670016 & i9) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), ((i5 >> 27) & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344), 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r2.OooOoo0();
        if (OooOoo0 != null) {
            SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1 singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1 = r1;
            SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1 singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$12 = new SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1(obj2, str2, oyIbF7L6XB, function44, function45, function46, function14, function15, function16, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i2, i5, i12, i11);
            OooOoo0.OooOoO0(singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1);
        }
    }
}
