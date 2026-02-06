package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.relocation.eyd3OXAZgV;
import androidx.compose.foundation.text.selection.HISPj7KHQ7;
import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.R7N8DF4OVS;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.text.input.Wja3o2vx62;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooooo.C1062DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.C2063OooO0oO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class CoreTextFieldKt$CoreTextField$5 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C1062DxDJysLV5r $bringIntoViewRequester;
    final /* synthetic */ OooO0O0 $cursorModifier;
    final /* synthetic */ Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, C3061cWbN6pumKk, Integer, Unit> $decorationBox;
    final /* synthetic */ OooO0O0 $drawModifier;
    final /* synthetic */ OooO0O0 $magnifierModifier;
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooO0O0 $onPositionedModifier;
    final /* synthetic */ Function1<OooOO0O, Unit> $onTextLayout;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ C0300OooO0o0 $scrollerPosition;
    final /* synthetic */ boolean $showHandleAndMagnifier;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ OooOOO $textStyle;
    final /* synthetic */ Wja3o2vx62 $value;
    final /* synthetic */ C1386OooOOo $visualTransformation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$5(Function3<? super Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2, OooOOO oooOOO, C0300OooO0o0 oooO0o0, Wja3o2vx62 wja3o2vx62, C1386OooOOo oooOOo, OooO0O0 oooO0O0, OooO0O0 oooO0O02, OooO0O0 oooO0O03, OooO0O0 oooO0O04, C1062DxDJysLV5r dxDJysLV5r, OooO0o oooO0o, SJowARcXwM sJowARcXwM, boolean z, boolean z2, Function1<? super OooOO0O, Unit> function1) {
        super(2);
        this.$decorationBox = function3;
        this.$$dirty1 = i;
        this.$maxLines = i2;
        this.$textStyle = oooOOO;
        this.$scrollerPosition = oooO0o0;
        this.$value = wja3o2vx62;
        this.$visualTransformation = oooOOo;
        this.$cursorModifier = oooO0O0;
        this.$drawModifier = oooO0O02;
        this.$onPositionedModifier = oooO0O03;
        this.$magnifierModifier = oooO0O04;
        this.$bringIntoViewRequester = dxDJysLV5r;
        this.$state = oooO0o;
        this.$manager = sJowARcXwM;
        this.$showHandleAndMagnifier = z;
        this.$readOnly = z2;
        this.$onTextLayout = function1;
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
        Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, C3061cWbN6pumKk, Integer, Unit> function3 = this.$decorationBox;
        final int i2 = this.$maxLines;
        final OooOOO oooOOO = this.$textStyle;
        final C0300OooO0o0 oooO0o0 = this.$scrollerPosition;
        final Wja3o2vx62 wja3o2vx62 = this.$value;
        final C1386OooOOo oooOOo = this.$visualTransformation;
        final OooO0O0 oooO0O0 = this.$cursorModifier;
        final OooO0O0 oooO0O02 = this.$drawModifier;
        final OooO0O0 oooO0O03 = this.$onPositionedModifier;
        final OooO0O0 oooO0O04 = this.$magnifierModifier;
        final C1062DxDJysLV5r dxDJysLV5r2 = this.$bringIntoViewRequester;
        final OooO0o oooO0o = this.$state;
        SJowARcXwM sJowARcXwM = this.$manager;
        Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>, C3061cWbN6pumKk, Integer, Unit> function32 = function3;
        boolean z = this.$showHandleAndMagnifier;
        final boolean z2 = this.$readOnly;
        Function1<OooOO0O, Unit> function1 = this.$onTextLayout;
        AnonymousClass1 r0 = r3;
        final SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        final boolean z3 = z;
        final Function1<OooOO0O, Unit> function12 = function1;
        AnonymousClass1 r3 = new Function2<C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                OooO0O0 oooO0O0;
                if ((i & 11) == 2) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                int i2 = i2;
                OooOOO oooOOO = oooOOO;
                C8255OooO0o0.OooOOO0(oooOOO, "textStyle");
                OooO0O0 HISPj7KHQ7 = androidx.compose.ui.Wja3o2vx62.HISPj7KHQ7(oyIbF7L6XB, C0348OooO0Oo.eyd3OXAZgV() ? new MaxLinesHeightModifierKt$maxLinesHeight$$inlined$debugInspectorInfo$1(i2, oooOOO) : C0348OooO0Oo.HISPj7KHQ7(), new MaxLinesHeightModifierKt$maxLinesHeight$2(i2, oooOOO));
                C0300OooO0o0 oooO0o0 = oooO0o0;
                Wja3o2vx62 wja3o2vx62 = wja3o2vx62;
                C1386OooOOo oooOOo = oooOOo;
                CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1 coreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1 = new CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1(oooO0o);
                C8255OooO0o0.OooOOO0(oooO0o0, "scrollerPosition");
                C8255OooO0o0.OooOOO0(wja3o2vx62, "textFieldValue");
                C8255OooO0o0.OooOOO0(oooOOo, "visualTransformation");
                Orientation BsUTWEAMAI = oooO0o0.BsUTWEAMAI();
                int DxDJysLV5r = oooO0o0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI());
                oooO0o0.cWbN6pumKk(wja3o2vx62.BsUTWEAMAI());
                C1385OooOOOo Wja3o2vx62 = ((com.facebook.OyIbF7L6XB) oooOOo).Wja3o2vx62(wja3o2vx62.eyd3OXAZgV());
                int i3 = C2063OooO0oO.HISPj7KHQ7[BsUTWEAMAI.ordinal()];
                if (i3 == 1) {
                    oooO0O0 = new C0302OooO0oo(oooO0o0, DxDJysLV5r, Wja3o2vx62, coreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1);
                } else if (i3 == 2) {
                    oooO0O0 = new OyIbF7L6XB(oooO0o0, DxDJysLV5r, Wja3o2vx62, coreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                OooO0O0 OoooO0O = C8368OooOo0o.OooOo00(HISPj7KHQ7).OoooO0O(oooO0O0).OoooO0O(oooO0O0).OoooO0O(oooO0O02);
                OooOOO oooOOO2 = oooOOO;
                C8255OooO0o0.OooOOO0(oooOOO2, "style");
                OooO0O0 HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7(androidx.compose.ui.Wja3o2vx62.HISPj7KHQ7(OoooO0O, C0348OooO0Oo.HISPj7KHQ7(), new TextFieldSizeKt$textFieldMinSize$1(oooOOO2)).OoooO0O(oooO0O03).OoooO0O(oooO0O04), dxDJysLV5r2);
                final SJowARcXwM sJowARcXwM = sJowARcXwM2;
                final OooO0o oooO0o = oooO0o;
                final boolean z = z3;
                final boolean z2 = z2;
                final Function1<OooOO0O, Unit> function1 = function12;
                HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ72, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 19580180, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO0o, function1);
                        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                        dxDJysLV5r2.o0ooOO0(-1323940314);
                        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
                        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
                        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
                        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
                        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oyIbF7L6XB);
                        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
                            dxDJysLV5r2.o0OOO0o();
                            if (dxDJysLV5r2.Oooo()) {
                                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
                            } else {
                                dxDJysLV5r2.o00000();
                            }
                            dxDJysLV5r2.OooOOoo();
                            BsUTWEAMAI.OooO00o(r7n8df4ovs, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(wja3o2vx62, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(layoutDirection, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r2);
                            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
                            dxDJysLV5r2.OooOo0o();
                            boolean z = false;
                            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
                            dxDJysLV5r2.o0ooOO0(1714611517);
                            dxDJysLV5r2.OooOo(false);
                            dxDJysLV5r2.OooOo(false);
                            dxDJysLV5r2.OooOo(true);
                            dxDJysLV5r2.OooOo(false);
                            SJowARcXwM sJowARcXwM = sJowARcXwM;
                            if (oooO0o.eyd3OXAZgV() == HandleState.Selection && oooO0o.R7N8DF4OVS() != null) {
                                C1174OooO0Oo R7N8DF4OVS = oooO0o.R7N8DF4OVS();
                                C8255OooO0o0.OooOO0(R7N8DF4OVS);
                                if (((R7N8DF4OVS) R7N8DF4OVS).o00000Oo() && z) {
                                    z = true;
                                }
                            }
                            Wja3o2vx62.OooO00o(sJowARcXwM, z, dxDJysLV5r2, 8);
                            if (oooO0o.eyd3OXAZgV() == HandleState.Cursor && !z2 && z) {
                                Wja3o2vx62.OyIbF7L6XB(sJowARcXwM, dxDJysLV5r2, 8);
                                return;
                            }
                            return;
                        }
                        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                        throw null;
                    }
                }), cwbn6pumkk, 48, 0);
            }
        };
        C3061cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
        function32.invoke(oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk3, 207445534, r0), cwbn6pumkk3, Integer.valueOf(((this.$$dirty1 >> 9) & 112) | 6));
    }
}
