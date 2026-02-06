package coil.compose;

import androidx.compose.runtime.C0346OooO0Oo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.OooO0O0;

final class SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ int $filterQuality;
    final /* synthetic */ Object $model;
    final /* synthetic */ oOOO0O0O.o000000o.OooO0O0 $modifier;
    final /* synthetic */ Function1<C3467BsUTWEAMAI, Unit> $onState;
    final /* synthetic */ Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> $transform;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2(Object obj, String str, oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function1<? super C3467BsUTWEAMAI, ? extends C3467BsUTWEAMAI> function1, Function1<? super C3467BsUTWEAMAI, Unit> function12, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, Function3<? super OooO0O0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i2, int i3, int i4) {
        super(2);
        this.$model = obj;
        this.$contentDescription = str;
        this.$modifier = oooO0O0;
        this.$transform = function1;
        this.$onState = function12;
        this.$alignment = dxDJysLV5r;
        this.$contentScale = r7n8df4ovs;
        this.$alpha = f;
        this.$colorFilter = oooOO0o;
        this.$filterQuality = i;
        this.$content = function3;
        this.$$changed = i2;
        this.$$changed1 = i3;
        this.$$default = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> function1;
        int i2;
        int i3;
        Object obj = this.$model;
        String str = this.$contentDescription;
        oOOO0O0O.o000000o.OooO0O0 oooO0O0 = this.$modifier;
        Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> function12 = this.$transform;
        Function1<C3467BsUTWEAMAI, Unit> function13 = this.$onState;
        DxDJysLV5r dxDJysLV5r = this.$alignment;
        R7N8DF4OVS r7n8df4ovs = this.$contentScale;
        float f = this.$alpha;
        C1093OooOO0o oooOO0o = this.$colorFilter;
        int i4 = this.$filterQuality;
        Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        int i5 = this.$$changed | 1;
        int i6 = this.$$changed1;
        int i7 = this.$$default;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOOo(1571662781);
        oOOO0O0O.o000000o.OooO0O0 oooO0O02 = (i7 & 4) != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O0;
        if ((i7 & 8) != 0) {
            i2 = i5 & -7169;
            function1 = BsUTWEAMAI.DefaultTransform;
        } else {
            function1 = function12;
            i2 = i5;
        }
        Function1<C3467BsUTWEAMAI, Unit> function14 = (i7 & 16) != 0 ? null : function13;
        DxDJysLV5r BsUTWEAMAI = (i7 & 32) != 0 ? C1079HISPj7KHQ7.BsUTWEAMAI() : dxDJysLV5r;
        R7N8DF4OVS HISPj7KHQ7 = (i7 & 64) != 0 ? BsUTWEAMAI.HISPj7KHQ7() : r7n8df4ovs;
        float f2 = (i7 & 128) != 0 ? 1.0f : f;
        C1093OooOO0o oooOO0o2 = (i7 & 256) != 0 ? null : oooOO0o;
        if ((i7 & 512) != 0) {
            C1286SJowARcXwM.SJowARcXwM.getClass();
            i2 &= -1879048193;
            i3 = C1288cWbN6pumKk.Wja3o2vx62();
        } else {
            i3 = i4;
        }
        int i8 = i2 << 3;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r2;
        int i9 = i7;
        int i10 = i6;
        int i11 = i5;
        Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> function32 = function3;
        String str2 = str;
        Object obj2 = obj;
        Wja3o2vx62.R7N8DF4OVS(obj, str, Wja3o2vx62.OooOoO(OooO00o.HISPj7KHQ7(), dxDJysLV5r2), oooO0O02, function1, function14, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i3, function3, dxDJysLV5r3, (i2 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (i8 & 1879048192), ((i2 >> 27) & 14) | ((i6 << 3) & 112), 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r3.OooOoo0();
        if (OooOoo0 != null) {
            SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2 singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2 = r1;
            SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2 singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$22 = new SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2(obj2, str2, oooO0O02, function1, function14, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i3, function32, i11, i10, i9);
            OooOoo0.OooOoO0(singletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2);
        }
    }
}
