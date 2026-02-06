package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2590OoooOOo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ScaffoldKt$Scaffold$child$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $bottomBar;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ boolean $isFloatingActionButtonDocked;
    final /* synthetic */ C2590OoooOOo $scaffoldState;
    final /* synthetic */ Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$child$1(long j, long j2, int i, boolean z, int i2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, int i3, Function3<? super C0328Oooo0o0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, C2590OoooOOo ooooOOo) {
        super(3);
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$$dirty1 = i;
        this.$isFloatingActionButtonDocked = z;
        this.$floatingActionButtonPosition = i2;
        this.$topBar = function2;
        this.$content = function3;
        this.$floatingActionButton = function22;
        this.$bottomBar = function23;
        this.$$dirty = i3;
        this.$snackbarHost = function32;
        this.$scaffoldState = ooooOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooO0O0 oooO0O02 = oooO0O0;
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        C8255OooO0o0.OooOOO0(oooO0O02, "childModifier");
        if ((i & 14) == 0) {
            i2 = i | (((DxDJysLV5r) cwbn6pumkk2).OooO0oO(oooO0O02) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk2;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        long j = this.$backgroundColor;
        long j2 = this.$contentColor;
        final boolean z = this.$isFloatingActionButtonDocked;
        final int i3 = this.$floatingActionButtonPosition;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$topBar;
        final Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$floatingActionButton;
        Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$bottomBar;
        int i4 = this.$$dirty;
        final int i5 = i4;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function24 = function22;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function25 = function23;
        final int i6 = this.$$dirty1;
        final Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> function32 = this.$snackbarHost;
        final C2590OoooOOo ooooOOo = this.$scaffoldState;
        HISPj7KHQ7 Wja3o2vx62 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk2, -1128984656, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                boolean z = z;
                int i2 = i3;
                Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function2;
                Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function3 = function3;
                final Function3<C0328Oooo0o0, C3061cWbN6pumKk, Integer, Unit> function32 = function32;
                final C2590OoooOOo ooooOOo = ooooOOo;
                final int i3 = i5;
                HISPj7KHQ7 Wja3o2vx62 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 533782017, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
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
                        function32.invoke(ooooOOo.Wja3o2vx62(), cwbn6pumkk, Integer.valueOf((i3 >> 9) & 112));
                    }
                });
                Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function24;
                Function2<C3061cWbN6pumKk, Integer, Unit> function23 = function25;
                int i4 = i5;
                Oooo000.HISPj7KHQ7(z, i2, function2, function3, Wja3o2vx62, function22, function23, cwbn6pumkk, ((i4 >> 21) & 14) | 24576 | ((i4 >> 15) & 112) | (i4 & 896) | ((i6 >> 12) & 7168) | (458752 & i4) | ((i4 << 9) & 3670016));
            }
        });
        int i7 = 1572864 | (i2 & 14);
        int i8 = this.$$dirty1 >> 9;
        DxDJysLV5r.BsUTWEAMAI(oooO0O0, (C1113Oooo0o) null, j, j2, (C0886BsUTWEAMAI) null, 0.0f, Wja3o2vx62, cwbn6pumkk, i7 | (i8 & 896) | (i8 & 7168), 50);
    }
}
