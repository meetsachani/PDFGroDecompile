package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.foundation.layout.OooOO0;
import androidx.compose.foundation.layout.SizeKt$requiredHeightInVpY3zN4$$inlined$debugInspectorInfo$1;
import androidx.compose.foundation.layout.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.input.nestedscroll.Wja3o2vx62;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.OooooOo.C0956OooOO0;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2543OooO00o;
import oOOO0O0O.o00Ooo.C2589OoooOOO;
import oOOO0O0O.o00Ooo.C2603OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class BottomSheetScaffoldKt$BottomSheetScaffold$child$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ int $$dirty2;
    final /* synthetic */ C3036Oooo0oO $bottomSheetHeight$delegate;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ float $peekHeightPx;
    final /* synthetic */ C2603OyIbF7L6XB $scaffoldState;
    final /* synthetic */ OooO0O0 $semantics;
    final /* synthetic */ long $sheetBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $sheetContent;
    final /* synthetic */ long $sheetContentColor;
    final /* synthetic */ float $sheetElevation;
    final /* synthetic */ boolean $sheetGesturesEnabled;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ C1113Oooo0o $sheetShape;
    final /* synthetic */ Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffold$child$1(C2603OyIbF7L6XB oyIbF7L6XB, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, float f, int i, int i2, int i3, int i4, float f2, boolean z, OooO0O0 oooO0O0, C3036Oooo0oO oooo0oO, C1113Oooo0o oooo0o, long j, long j2, float f3, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, Function3<? super C0328Oooo0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function33) {
        super(2);
        this.$scaffoldState = oyIbF7L6XB;
        this.$topBar = function2;
        this.$content = function3;
        this.$floatingActionButton = function22;
        this.$sheetPeekHeight = f;
        this.$floatingActionButtonPosition = i;
        this.$$dirty = i2;
        this.$$dirty2 = i3;
        this.$$dirty1 = i4;
        this.$peekHeightPx = f2;
        this.$sheetGesturesEnabled = z;
        this.$semantics = oooO0O0;
        this.$bottomSheetHeight$delegate = oooo0oO;
        this.$sheetShape = oooo0o;
        this.$sheetBackgroundColor = j;
        this.$sheetContentColor = j2;
        this.$sheetElevation = f3;
        this.$sheetContent = function32;
        this.$snackbarHost = function33;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk2;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        C3036Oooo0oO OooO0oo = this.$scaffoldState.HISPj7KHQ7().OooO0oo();
        C2543OooO00o HISPj7KHQ7 = this.$scaffoldState.HISPj7KHQ7();
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$topBar;
        Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        final float f = this.$peekHeightPx;
        final C2603OyIbF7L6XB oyIbF7L6XB = this.$scaffoldState;
        final boolean z = this.$sheetGesturesEnabled;
        final OooO0O0 oooO0O0 = this.$semantics;
        float f2 = this.$sheetPeekHeight;
        C3036Oooo0oO oooo0oO = this.$bottomSheetHeight$delegate;
        C1113Oooo0o oooo0o = this.$sheetShape;
        long j = this.$sheetBackgroundColor;
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function2;
        Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function32 = function3;
        long j2 = this.$sheetContentColor;
        float f3 = this.$sheetElevation;
        C2543OooO00o oooO00o = HISPj7KHQ7;
        int i2 = this.$$dirty;
        final int i3 = this.$$dirty1;
        final float f4 = f3;
        final float f5 = f2;
        final C3036Oooo0oO oooo0oO2 = oooo0oO;
        final C1113Oooo0o oooo0o2 = oooo0o;
        final long j3 = j;
        final long j4 = j2;
        final int i4 = i2;
        final Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function33 = this.$sheetContent;
        C3061cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
        HISPj7KHQ7 Wja3o2vx62 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk3, -1378534681, new Function3<Integer, C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).intValue(), (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, C3061cWbN6pumKk cwbn6pumkk, int i2) {
                OooO0O0 oooO0O0;
                Map SJowARcXwM;
                if ((i2 & 14) == 0) {
                    i2 |= ((DxDJysLV5r) cwbn6pumkk).OooO0o0(i) ? 4 : 2;
                }
                if ((i2 & 91) == 18) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                C3036Oooo0oO oooo0oO = oooo0oO2;
                int i3 = OooO00o.HISPj7KHQ7;
                Float f = (Float) oooo0oO.getValue();
                OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                if (f == null) {
                    oooO0O0 = oyIbF7L6XB;
                } else {
                    if (C8275HISPj7KHQ7.OoooOO0(f.floatValue()) == C8275HISPj7KHQ7.OoooOO0(f)) {
                        SJowARcXwM = C8190OooOoO0.eyd3OXAZgV(new Pair(Float.valueOf(((float) i) - f.floatValue()), BottomSheetValue.Collapsed));
                    } else {
                        float f2 = (float) i;
                        Float f3 = (Float) oooo0oO2.getValue();
                        C8255OooO0o0.OooOO0(f3);
                        SJowARcXwM = kotlin.collections.HISPj7KHQ7.SJowARcXwM(new Pair(Float.valueOf(f2 - f3.floatValue()), BottomSheetValue.Expanded), new Pair(Float.valueOf(f2 - f), BottomSheetValue.Collapsed));
                    }
                    oooO0O0 = DxDJysLV5r.OooO0oo(oyIbF7L6XB, oyIbF7L6XB.HISPj7KHQ7(), SJowARcXwM, Orientation.Vertical, z, false, (C0933OooO0OO) null, (Function2) null, (C2589OoooOOO) null, 0.0f, 368);
                }
                OooO0O0 R7N8DF4OVS = OooO.R7N8DF4OVS(Wja3o2vx62.HISPj7KHQ7(oyIbF7L6XB, oyIbF7L6XB.HISPj7KHQ7().OooOo0O(), (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) null).OoooO0O(oooO0O0).OoooO0O(oooO0O0));
                float f4 = f5;
                float Wja3o2vx62 = C1482DxDJysLV5r.Unspecified;
                OooO0O0 OoooO0O = R7N8DF4OVS.OoooO0O(new OooOO0(0.0f, f4, 0.0f, Wja3o2vx62, false, C0348OooO0Oo.eyd3OXAZgV() ? new SizeKt$requiredHeightInVpY3zN4$$inlined$debugInspectorInfo$1(f4, Wja3o2vx62) : C0348OooO0Oo.HISPj7KHQ7(), 5));
                C3036Oooo0oO oooo0oO2 = oooo0oO2;
                DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                dxDJysLV5r2.o0ooOO0(1157296644);
                boolean OooO0oO = dxDJysLV5r2.OooO0oO(oooo0oO2);
                Object OooooOo = dxDJysLV5r2.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new BottomSheetScaffoldKt$BottomSheetScaffold$child$1$1$1$1(oooo0oO2);
                    dxDJysLV5r2.o000000(OooooOo);
                }
                dxDJysLV5r2.OooOo(false);
                OooO0O0 OooOOoo = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOoo(OoooO0O, (Function1) OooooOo);
                C1113Oooo0o oooo0o = oooo0o2;
                long j = j3;
                long j2 = j4;
                float f5 = f4;
                final Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function3 = function33;
                final int i4 = i4;
                HISPj7KHQ7 Wja3o2vx622 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, -698903261, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                        Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                        int i2 = (i4 << 9) & 7168;
                        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                        dxDJysLV5r2.o0ooOO0(-483455358);
                        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                        OooOOO0 HISPj7KHQ7 = cWbN6pumKk.HISPj7KHQ7(androidx.compose.foundation.layout.Wja3o2vx62.R7N8DF4OVS(), C1079HISPj7KHQ7.OooO0O0(), dxDJysLV5r2);
                        dxDJysLV5r2.o0ooOO0(-1323940314);
                        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                        Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                        HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oyIbF7L6XB);
                        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r2.o0OOO0o();
                            if (dxDJysLV5r2.Oooo()) {
                                dxDJysLV5r2.OooOOOo(HISPj7KHQ72);
                            } else {
                                dxDJysLV5r2.o00000();
                            }
                            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, HISPj7KHQ7, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                            dxDJysLV5r2.OooOo0o();
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                            dxDJysLV5r2.o0ooOO0(-1163856341);
                            function3.invoke(C0956OooOO0.HISPj7KHQ7, dxDJysLV5r2, Integer.valueOf(((i2 >> 6) & 112) | 6));
                            dxDJysLV5r2.OooOo(false);
                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, true, false, false);
                            return;
                        }
                        eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                });
                int i5 = i4;
                int i6 = i3 << 6;
                DxDJysLV5r.BsUTWEAMAI(OooOOoo, oooo0o, j, j2, (C0886BsUTWEAMAI) null, f5, Wja3o2vx622, dxDJysLV5r2, ((i5 >> 21) & 112) | 1572864 | (i6 & 896) | (i6 & 7168) | ((i5 >> 12) & 458752), 16);
            }
        });
        Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$floatingActionButton;
        final Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> function34 = this.$snackbarHost;
        final C2603OyIbF7L6XB oyIbF7L6XB2 = this.$scaffoldState;
        final int i5 = this.$$dirty;
        HISPj7KHQ7 Wja3o2vx622 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk3, -486138068, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                function34.invoke(oyIbF7L6XB2.eyd3OXAZgV(), cwbn6pumkk, Integer.valueOf((i5 >> 9) & 112));
            }
        });
        float f6 = this.$sheetPeekHeight;
        int i6 = this.$floatingActionButtonPosition;
        int i7 = this.$$dirty;
        OooO00o.HISPj7KHQ7(function22, function32, Wja3o2vx62, function23, Wja3o2vx622, f6, i6, OooO0oo, oooO00o, cwbn6pumkk3, ((i7 >> 9) & 14) | 24960 | ((this.$$dirty2 >> 3) & 112) | ((i7 >> 6) & 7168) | ((this.$$dirty1 << 9) & 458752) | (i7 & 3670016));
    }
}
