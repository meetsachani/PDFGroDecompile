package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.R7N8DF4OVS;
import androidx.compose.ui.input.nestedscroll.Wja3o2vx62;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2589OoooOOO;
import oOOO0O0O.o00Ooo.C2608eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class BackdropScaffoldKt$BackdropScaffold$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $backLayer;
    final /* synthetic */ Function1<C1483HISPj7KHQ7, C1483HISPj7KHQ7> $calculateBackLayerConstraints;
    final /* synthetic */ long $frontLayerBackgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $frontLayerContent;
    final /* synthetic */ long $frontLayerContentColor;
    final /* synthetic */ float $frontLayerElevation;
    final /* synthetic */ long $frontLayerScrimColor;
    final /* synthetic */ C1113Oooo0o $frontLayerShape;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ float $headerHeight;
    final /* synthetic */ float $headerHeightPx;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $peekHeight;
    final /* synthetic */ float $peekHeightPx;
    final /* synthetic */ C2608eyd3OXAZgV $scaffoldState;
    final /* synthetic */ Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ boolean $stickyFrontLayer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackdropScaffoldKt$BackdropScaffold$1(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function1<? super C1483HISPj7KHQ7, C1483HISPj7KHQ7> function1, float f, boolean z, boolean z2, C2608eyd3OXAZgV eyd3oxazgv, float f2, int i, C1113Oooo0o oooo0o, long j, long j2, float f3, int i2, float f4, float f5, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, long j3, Function3<? super C0328Oooo0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(2);
        this.$modifier = oooO0O0;
        this.$backLayer = function2;
        this.$calculateBackLayerConstraints = function1;
        this.$headerHeightPx = f;
        this.$stickyFrontLayer = z;
        this.$gesturesEnabled = z2;
        this.$scaffoldState = eyd3oxazgv;
        this.$peekHeightPx = f2;
        this.$$dirty = i;
        this.$frontLayerShape = oooo0o;
        this.$frontLayerBackgroundColor = j;
        this.$frontLayerContentColor = j2;
        this.$frontLayerElevation = f3;
        this.$$dirty1 = i2;
        this.$headerHeight = f4;
        this.$peekHeight = f5;
        this.$frontLayerContent = function22;
        this.$frontLayerScrimColor = j3;
        this.$snackbarHost = function3;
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
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r2, 773894976, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = C2371HISPj7KHQ7.DxDJysLV5r(C3017OooOo.SJowARcXwM(EmptyCoroutineContext.INSTANCE, dxDJysLV5r2), dxDJysLV5r2);
        }
        dxDJysLV5r2.OooOo(false);
        final C8365OooOo0 eyd3OXAZgV = ((R7N8DF4OVS) cWbN6pumKk).eyd3OXAZgV();
        dxDJysLV5r2.OooOo(false);
        OooO0O0 BsUTWEAMAI = OooO.BsUTWEAMAI(this.$modifier);
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$backLayer;
        Function1<C1483HISPj7KHQ7, C1483HISPj7KHQ7> function1 = this.$calculateBackLayerConstraints;
        final float f = this.$headerHeightPx;
        final boolean z = this.$stickyFrontLayer;
        final boolean z2 = this.$gesturesEnabled;
        final C2608eyd3OXAZgV eyd3oxazgv = this.$scaffoldState;
        final float f2 = this.$peekHeightPx;
        final int i2 = this.$$dirty;
        final C1113Oooo0o oooo0o = this.$frontLayerShape;
        final long j = this.$frontLayerBackgroundColor;
        final long j2 = this.$frontLayerContentColor;
        final float f3 = this.$frontLayerElevation;
        final int i3 = this.$$dirty1;
        final float f4 = this.$headerHeight;
        final float f5 = this.$peekHeight;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$frontLayerContent;
        final long j3 = this.$frontLayerScrimColor;
        final Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> function3 = this.$snackbarHost;
        R7N8DF4OVS.Wja3o2vx62(BsUTWEAMAI, function2, function1, HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 1800047509, new Function4<C1483HISPj7KHQ7, Float, C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                m154invokejYbf7pk(((C1483HISPj7KHQ7) obj).OooO0Oo(), ((Number) obj2).floatValue(), (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            /* renamed from: invoke-jYbf7pk  reason: not valid java name */
            public final void m154invokejYbf7pk(long j, float f, C3061cWbN6pumKk cwbn6pumkk, int i) {
                int i2;
                float f2 = f;
                if ((i & 14) == 0) {
                    i2 = i | (((DxDJysLV5r) cwbn6pumkk).OooO0o(j) ? 4 : 2);
                } else {
                    long j2 = j;
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= ((DxDJysLV5r) cwbn6pumkk).OooO0Oo(f2) ? 32 : 16;
                }
                if ((i2 & 731) == 146) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                float SJowARcXwM = (float) C1483HISPj7KHQ7.SJowARcXwM(j);
                float f3 = SJowARcXwM - f;
                if (z) {
                    f3 = Math.min(f3, f2);
                }
                boolean z = z2;
                OooO0O0 oooO0O0 = OyIbF7L6XB.o0000OO0;
                OooO0O0 HISPj7KHQ7 = z ? Wja3o2vx62.HISPj7KHQ7(oooO0O0, eyd3oxazgv.OooOo0O(), (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) null) : oooO0O0;
                C8255OooO0o0.OooOOO0(HISPj7KHQ7, "other");
                C2608eyd3OXAZgV eyd3oxazgv = eyd3oxazgv;
                Pair pair = new Pair(Float.valueOf(f2), BackdropValue.Concealed);
                Float valueOf = Float.valueOf(f3);
                BackdropValue backdropValue = BackdropValue.Revealed;
                BackdropValue backdropValue2 = backdropValue;
                OooO0O0 Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(DxDJysLV5r.OooO0oo(HISPj7KHQ7, eyd3oxazgv, kotlin.collections.HISPj7KHQ7.SJowARcXwM(pair, new Pair(valueOf, backdropValue)), Orientation.Vertical, z2, false, (C0933OooO0OO) null, (Function2) null, (C2589OoooOOO) null, 0.0f, 496), false, new BackdropScaffoldKt$BackdropScaffold$1$1$swipeable$1(eyd3oxazgv, eyd3OXAZgV));
                C2608eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
                DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                dxDJysLV5r2.o0ooOO0(1157296644);
                boolean OooO0oO = dxDJysLV5r2.OooO0oO(eyd3oxazgv2);
                Object OooooOo = dxDJysLV5r2.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new BackdropScaffoldKt$BackdropScaffold$1$1$1$1(eyd3oxazgv2);
                    dxDJysLV5r2.o000000(OooooOo);
                }
                dxDJysLV5r2.OooOo(false);
                OooO0O0 OoooO0O = C8275HISPj7KHQ7.Oooo0oo(oooO0O0, (Function1) OooooOo).OoooO0O(Wja3o2vx62);
                C1113Oooo0o oooo0o = oooo0o;
                long j3 = j;
                long j4 = j2;
                float f4 = f3;
                float f5 = f5;
                Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function22;
                OooO0O0 oooO0O02 = oooO0O0;
                float f6 = SJowARcXwM;
                float f7 = f3;
                BackdropValue backdropValue3 = backdropValue2;
                float f8 = f4;
                final float f9 = f5;
                final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function2;
                final int i3 = i2;
                final long j5 = j3;
                final C2608eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv;
                final int i4 = i3;
                final boolean z2 = z2;
                final C8365OooOo0 oooOo0 = eyd3OXAZgV;
                androidx.compose.runtime.internal.HISPj7KHQ7 Wja3o2vx622 = HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, -1065299503, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                        OooO0O0 OoooO00 = C8368OooOo0o.OoooO00(OyIbF7L6XB.o0000OO0, 0.0f, 0.0f, 0.0f, f9, 7);
                        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function22;
                        int i2 = i3;
                        long j = j5;
                        C2608eyd3OXAZgV eyd3oxazgv = eyd3oxazgv3;
                        int i3 = i4;
                        boolean z = z2;
                        C8365OooOo0 oooOo0 = oooOo0;
                        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, 733328855, false, dxDJysLV5r2, -1323940314);
                        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO00);
                        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r2.o0OOO0o();
                            if (dxDJysLV5r2.Oooo()) {
                                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
                            } else {
                                dxDJysLV5r2.o00000();
                            }
                            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                            dxDJysLV5r2.OooOo0o();
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                            dxDJysLV5r2.o0ooOO0(-2137368960);
                            dxDJysLV5r2.o0ooOO0(-1889954677);
                            function2.invoke(dxDJysLV5r2, Integer.valueOf((i2 >> 6) & 14));
                            R7N8DF4OVS.eyd3OXAZgV(j, new BackdropScaffoldKt$BackdropScaffold$1$1$2$1$1(z, eyd3oxazgv, oooOo0), eyd3oxazgv.OooOO0() == BackdropValue.Revealed, dxDJysLV5r2, (i3 >> 18) & 14);
                            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, false, true);
                            dxDJysLV5r2.OooOo(false);
                            dxDJysLV5r2.OooOo(false);
                            return;
                        }
                        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                });
                int i5 = i3;
                int i6 = i5 >> 6;
                DxDJysLV5r.BsUTWEAMAI(OoooO0O, oooo0o, j3, j4, (C0886BsUTWEAMAI) null, f8, Wja3o2vx622, dxDJysLV5r2, ((i5 >> 3) & 112) | 1572864 | (i6 & 896) | (i6 & 7168) | ((i5 << 6) & 458752), 16);
                DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r2;
                OooO0O0 OoooO00 = C8368OooOo0o.OoooO00(oooO0O02, 0.0f, 0.0f, 0.0f, (eyd3oxazgv.OooO0Oo() == backdropValue3 && f7 == f6 - f) ? f4 : (float) 0, 7);
                oOOO0O0O.o000000o.DxDJysLV5r Wja3o2vx623 = C1079HISPj7KHQ7.Wja3o2vx62();
                Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                C2608eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv;
                int i7 = i3;
                dxDJysLV5r3.o0ooOO0(733328855);
                OooOOO0 eyd3OXAZgV = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(Wja3o2vx623, false, dxDJysLV5r3);
                C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r3, -1323940314);
                LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r3.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                o00O0O o00o0o = (o00O0O) dxDJysLV5r3.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OoooO00);
                if (dxDJysLV5r3.Oooo00O() instanceof C2996DxDJysLV5r) {
                    dxDJysLV5r3.o0OOO0o();
                    if (dxDJysLV5r3.Oooo()) {
                        dxDJysLV5r3.OooOOOo(HISPj7KHQ72);
                    } else {
                        dxDJysLV5r3.o00000();
                    }
                    BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r3, dxDJysLV5r3, eyd3OXAZgV, dxDJysLV5r3, wja3o2vx62), dxDJysLV5r3);
                    BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r3);
                    dxDJysLV5r3.OooOo0o();
                    C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r3), dxDJysLV5r3, 2058660585);
                    dxDJysLV5r3.o0ooOO0(-2137368960);
                    dxDJysLV5r3.o0ooOO0(1815906203);
                    function3.invoke(eyd3oxazgv4.OooOo0o(), dxDJysLV5r3, Integer.valueOf((i7 >> 18) & 112));
                    dxDJysLV5r3.OooOo(false);
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r3, false, false, true, false);
                    dxDJysLV5r3.OooOo(false);
                    return;
                }
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        }), dxDJysLV5r2, 3120);
    }
}
