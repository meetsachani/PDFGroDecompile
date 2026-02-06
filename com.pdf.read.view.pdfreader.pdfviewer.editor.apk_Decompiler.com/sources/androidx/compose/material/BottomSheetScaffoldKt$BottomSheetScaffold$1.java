package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.o00Ooo.C2603OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BottomSheetScaffoldKt$BottomSheetScaffold$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $child;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ boolean $drawerGesturesEnabled;
    final /* synthetic */ long $drawerScrimColor;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ C2603OyIbF7L6XB $scaffoldState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffold$1(Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, C2603OyIbF7L6XB oyIbF7L6XB, boolean z, C1113Oooo0o oooo0o, float f, long j, long j2, long j3, int i) {
        super(2);
        this.$drawerContent = function3;
        this.$child = function2;
        this.$scaffoldState = oyIbF7L6XB;
        this.$drawerGesturesEnabled = z;
        this.$drawerShape = oooo0o;
        this.$drawerElevation = f;
        this.$drawerBackgroundColor = j;
        this.$drawerContentColor = j2;
        this.$drawerScrimColor = j3;
        this.$$dirty1 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        if (this.$drawerContent == null) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(-249544858);
            this.$child.invoke(dxDJysLV5r2, 6);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r3.o0ooOO0(-249544821);
        Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$drawerContent;
        C2567OooOoO0 Wja3o2vx62 = this.$scaffoldState.Wja3o2vx62();
        boolean z = this.$drawerGesturesEnabled;
        C1113Oooo0o oooo0o = this.$drawerShape;
        float f = this.$drawerElevation;
        long j = this.$drawerBackgroundColor;
        long j2 = this.$drawerContentColor;
        long j3 = this.$drawerScrimColor;
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$child;
        int i2 = this.$$dirty1;
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function2;
        C0308OooOOOo.HISPj7KHQ7(function3, (OooO0O0) null, Wja3o2vx62, z, oooo0o, f, j, j2, j3, function22, dxDJysLV5r3, ((i2 >> 9) & 14) | 805306368 | ((i2 >> 3) & 7168) | ((i2 >> 3) & 57344) | ((i2 >> 3) & 458752) | ((i2 >> 3) & 3670016) | ((i2 >> 3) & 29360128) | ((i2 >> 3) & 234881024), 2);
        dxDJysLV5r3.OooOo(false);
    }
}
