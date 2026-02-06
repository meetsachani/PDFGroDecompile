package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o00Ooo.C2543OooO00o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

final class BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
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
    public BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function3<? super Integer, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, float f, int i, o00000O o00000o, C2543OooO00o oooO00o, int i2) {
        super(2);
        this.$topBar = function2;
        this.$body = function3;
        this.$bottomSheet = function32;
        this.$floatingActionButton = function22;
        this.$snackbarHost = function23;
        this.$sheetPeekHeight = f;
        this.$floatingActionButtonPosition = i;
        this.$sheetOffset = o00000o;
        this.$sheetState = oooO00o;
        this.$$changed = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO00o.HISPj7KHQ7(this.$topBar, this.$body, this.$bottomSheet, this.$floatingActionButton, this.$snackbarHost, this.$sheetPeekHeight, this.$floatingActionButtonPosition, this.$sheetOffset, this.$sheetState, cwbn6pumkk, this.$$changed | 1);
    }
}
