package androidx.compose.material;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2543OooO00o;
import oOOO0O0O.o00Ooo.C2576Oooo00O;
import oOOO0O0O.o00Ooo.C2605SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $body;
    final /* synthetic */ Function3<Integer, C3061cWbN6pumKk, Integer, Unit> $bottomSheet;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ o00000O $sheetOffset;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ C2543OooO00o $sheetState;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1(o00000O o00000o, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i, float f, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, C2543OooO00o oooO00o, Function3<? super Integer, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32) {
        super(2);
        this.$sheetOffset = o00000o;
        this.$topBar = function2;
        this.$floatingActionButton = function22;
        this.$floatingActionButtonPosition = i;
        this.$sheetPeekHeight = f;
        this.$snackbarHost = function23;
        this.$sheetState = oooO00o;
        this.$bottomSheet = function3;
        this.$$dirty = i2;
        this.$body = function32;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m160invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final OooOOO m160invoke0kLqBqw(C1192OooOooo oooOooo, long j) {
        int OooO0oO;
        C1192OooOooo oooOooo2 = oooOooo;
        C8255OooO0o0.OooOOO0(oooOooo2, "$this$SubcomposeLayout");
        int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
        long Wja3o2vx62 = C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 10);
        OooO oooO = (OooO) oooOooo2;
        C1186OooOoO cWbN6pumKk = ((C1178OooOO0o) oooO.DxDJysLV5r(BottomSheetScaffoldLayoutSlot.Sheet, new HISPj7KHQ7(520491296, new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$sheetPlaceable$1(this.$bottomSheet, SJowARcXwM, this.$$dirty), true)).get(0)).cWbN6pumKk(Wja3o2vx62);
        int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(((Number) this.$sheetOffset.getValue()).floatValue());
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$topBar;
        C1186OooOoO cWbN6pumKk2 = function2 != null ? ((C1178OooOO0o) oooO.DxDJysLV5r(BottomSheetScaffoldLayoutSlot.TopBar, new HISPj7KHQ7(1988456983, new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$topBarPlaceable$1$1(function2, this.$$dirty), true)).get(0)).cWbN6pumKk(Wja3o2vx62) : null;
        int OooO0oO2 = cWbN6pumKk2 != null ? cWbN6pumKk2.OooO0oO() : 0;
        final C1186OooOoO cWbN6pumKk3 = ((C1178OooOO0o) oooO.DxDJysLV5r(BottomSheetScaffoldLayoutSlot.Body, new HISPj7KHQ7(1466287989, new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$bodyPlaceable$1(this.$body, this.$sheetPeekHeight, this.$$dirty), true)).get(0)).cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(Wja3o2vx62, 0, 0, 0, SJowARcXwM - OooO0oO2, 7));
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$floatingActionButton;
        final C1186OooOoO cWbN6pumKk4 = function22 != null ? ((C1178OooOO0o) oooO.DxDJysLV5r(BottomSheetScaffoldLayoutSlot.Fab, function22).get(0)).cWbN6pumKk(Wja3o2vx62) : null;
        int OooOoOO = cWbN6pumKk4 != null ? cWbN6pumKk4.OooOoOO() : 0;
        int OooO0oO3 = cWbN6pumKk4 != null ? cWbN6pumKk4.OooO0oO() : 0;
        final int OooOo00 = this.$floatingActionButtonPosition == C2576Oooo00O.HISPj7KHQ7() ? (OyIbF7L6XB - OooOoOO) / 2 : (OyIbF7L6XB - OooOoOO) - oooOooo2.OooOo00(OooO00o.FabSpacing);
        int i = OooO0oO3 / 2;
        int OooOo002 = oooO.R7N8DF4OVS() * this.$sheetPeekHeight < ((float) i) ? (OoooOO0 - OooO0oO3) - oooOooo2.OooOo00(OooO00o.FabSpacing) : OoooOO0 - i;
        C1186OooOoO cWbN6pumKk5 = ((C1178OooOO0o) oooO.DxDJysLV5r(BottomSheetScaffoldLayoutSlot.Snackbar, this.$snackbarHost).get(0)).cWbN6pumKk(Wja3o2vx62);
        final int OooOoOO2 = (OyIbF7L6XB - cWbN6pumKk5.OooOoOO()) / 2;
        int i2 = C2605SJowARcXwM.HISPj7KHQ7[((BottomSheetValue) this.$sheetState.OooO0Oo()).ordinal()];
        if (i2 == 1) {
            OooO0oO = OooOo002 - cWbN6pumKk5.OooO0oO();
        } else if (i2 == 2) {
            OooO0oO = SJowARcXwM - cWbN6pumKk5.OooO0oO();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        final int i3 = OooO0oO;
        final int i4 = OooO0oO2;
        final C1186OooOoO oooOoO = cWbN6pumKk2;
        final C1186OooOoO oooOoO2 = cWbN6pumKk;
        final int i5 = OoooOO0;
        final int i6 = OooOo002;
        final C1186OooOoO oooOoO3 = cWbN6pumKk5;
        return oooOooo2.OooOooo(OyIbF7L6XB, SJowARcXwM, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new Function1<C1187OooOoO0, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C1187OooOoO0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(C1187OooOoO0 oooOoO0) {
                C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
                C1187OooOoO0.OooO00o(oooOoO0, cWbN6pumKk3, 0, i4);
                C1186OooOoO oooOoO = oooOoO;
                if (oooOoO != null) {
                    C1187OooOoO0.OooO00o(oooOoO0, oooOoO, 0, 0);
                }
                C1187OooOoO0.OooO00o(oooOoO0, oooOoO2, 0, i5);
                C1186OooOoO oooOoO2 = cWbN6pumKk4;
                if (oooOoO2 != null) {
                    C1187OooOoO0.OooO00o(oooOoO0, oooOoO2, OooOo00, i6);
                }
                C1187OooOoO0.OooO00o(oooOoO0, oooOoO3, OooOoOO2, i3);
            }
        });
    }
}
