package coil.compose;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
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

final class SingletonAsyncImageKt$AsyncImage$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ HISPj7KHQ7 $error;
    final /* synthetic */ HISPj7KHQ7 $fallback;
    final /* synthetic */ int $filterQuality;
    final /* synthetic */ Object $model;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<C3473Wja3o2vx62, Unit> $onError;
    final /* synthetic */ Function1<C3475eyd3OXAZgV, Unit> $onLoading;
    final /* synthetic */ Function1<C3468DxDJysLV5r, Unit> $onSuccess;
    final /* synthetic */ HISPj7KHQ7 $placeholder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingletonAsyncImageKt$AsyncImage$1(Object obj, String str, OooO0O0 oooO0O0, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, HISPj7KHQ7 hISPj7KHQ73, Function1<? super C3475eyd3OXAZgV, Unit> function1, Function1<? super C3468DxDJysLV5r, Unit> function12, Function1<? super C3473Wja3o2vx62, Unit> function13, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        super(2);
        this.$model = obj;
        this.$contentDescription = str;
        this.$modifier = oooO0O0;
        this.$placeholder = hISPj7KHQ7;
        this.$error = hISPj7KHQ72;
        this.$fallback = hISPj7KHQ73;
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
        HISPj7KHQ7 hISPj7KHQ7;
        int i2;
        int i3;
        int i4;
        Object obj = this.$model;
        String str = this.$contentDescription;
        OooO0O0 oooO0O0 = this.$modifier;
        HISPj7KHQ7 hISPj7KHQ72 = this.$placeholder;
        HISPj7KHQ7 hISPj7KHQ73 = this.$error;
        HISPj7KHQ7 hISPj7KHQ74 = this.$fallback;
        Function1<C3475eyd3OXAZgV, Unit> function1 = this.$onLoading;
        Function1<C3468DxDJysLV5r, Unit> function12 = this.$onSuccess;
        Function1<C3473Wja3o2vx62, Unit> function13 = this.$onError;
        DxDJysLV5r dxDJysLV5r = this.$alignment;
        R7N8DF4OVS r7n8df4ovs = this.$contentScale;
        float f = this.$alpha;
        C1093OooOO0o oooOO0o = this.$colorFilter;
        int i5 = this.$filterQuality;
        int i6 = this.$$changed | 1;
        int i7 = this.$$changed1;
        int i8 = i5;
        int i9 = this.$$default;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        OooO0O0 oooO0O02 = oooO0O0;
        dxDJysLV5r2.o0ooOOo(2027616330);
        OyIbF7L6XB oyIbF7L6XB = (i9 & 4) != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O02;
        HISPj7KHQ7 hISPj7KHQ75 = (i9 & 8) != 0 ? null : hISPj7KHQ72;
        HISPj7KHQ7 hISPj7KHQ76 = (i9 & 16) != 0 ? null : hISPj7KHQ73;
        if ((i9 & 32) != 0) {
            i2 = i6 & -458753;
            hISPj7KHQ7 = hISPj7KHQ76;
        } else {
            hISPj7KHQ7 = hISPj7KHQ74;
            i2 = i6;
        }
        Function1<C3475eyd3OXAZgV, Unit> function14 = (i9 & 64) != 0 ? null : function1;
        Function1<C3468DxDJysLV5r, Unit> function15 = (i9 & 128) != 0 ? null : function12;
        Function1<C3473Wja3o2vx62, Unit> function16 = (i9 & 256) != 0 ? null : function13;
        DxDJysLV5r BsUTWEAMAI = (i9 & 512) != 0 ? C1079HISPj7KHQ7.BsUTWEAMAI() : dxDJysLV5r;
        R7N8DF4OVS HISPj7KHQ7 = (i9 & 1024) != 0 ? BsUTWEAMAI.HISPj7KHQ7() : r7n8df4ovs;
        float f2 = (i9 & 2048) != 0 ? 1.0f : f;
        C1093OooOO0o oooOO0o2 = (i9 & 4096) != 0 ? null : oooOO0o;
        if ((i9 & 8192) != 0) {
            C1286SJowARcXwM.SJowARcXwM.getClass();
            i3 = C1288cWbN6pumKk.Wja3o2vx62();
            i4 = i7 & -7169;
        } else {
            i4 = i7;
            i3 = i8;
        }
        int i10 = i2 << 3;
        int i11 = i4 << 3;
        int i12 = i9;
        int i13 = i7;
        String str2 = str;
        Object obj2 = obj;
        Wja3o2vx62.eyd3OXAZgV(obj, str, Wja3o2vx62.OooOoO(OooO00o.HISPj7KHQ7(), dxDJysLV5r2), oyIbF7L6XB, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ7, function14, function15, function16, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i3, dxDJysLV5r2, (i2 & 112) | 2392584 | (i10 & 7168) | (29360128 & i10) | (234881024 & i10) | (i10 & 1879048192), ((i2 >> 27) & 14) | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11 & 57344), 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r2.OooOoo0();
        if (OooOoo0 != null) {
            SingletonAsyncImageKt$AsyncImage$1 singletonAsyncImageKt$AsyncImage$1 = r1;
            SingletonAsyncImageKt$AsyncImage$1 singletonAsyncImageKt$AsyncImage$12 = new SingletonAsyncImageKt$AsyncImage$1(obj2, str2, oyIbF7L6XB, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ7, function14, function15, function16, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i3, i6, i13, i12);
            OooOoo0.OooOoO0(singletonAsyncImageKt$AsyncImage$1);
        }
    }
}
