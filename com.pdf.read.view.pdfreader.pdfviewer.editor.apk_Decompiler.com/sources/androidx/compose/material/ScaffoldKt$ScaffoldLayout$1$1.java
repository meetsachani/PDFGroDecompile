package androidx.compose.material;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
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
import oOOO0O0O.o00Ooo.C2575Oooo000;
import oOOO0O0O.o00Ooo.C2576Oooo00O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ScaffoldKt$ScaffoldLayout$1$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $bottomBar;
    final /* synthetic */ Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $fab;
    final /* synthetic */ int $fabPosition;
    final /* synthetic */ boolean $isFabDocked;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $snackbar;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $topBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$ScaffoldLayout$1$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, int i, boolean z, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, int i2, Function3<? super C0971OooOoO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(2);
        this.$topBar = function2;
        this.$snackbar = function22;
        this.$fab = function23;
        this.$fabPosition = i;
        this.$isFabDocked = z;
        this.$bottomBar = function24;
        this.$$dirty = i2;
        this.$content = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m173invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final OooOOO m173invoke0kLqBqw(C1192OooOooo oooOooo, long j) {
        C1192OooOooo oooOooo2 = oooOooo;
        C8255OooO0o0.OooOOO0(oooOooo2, "$this$SubcomposeLayout");
        int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
        final long Wja3o2vx62 = C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 10);
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$topBar;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$snackbar;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function23 = this.$fab;
        final int i = this.$fabPosition;
        final boolean z = this.$isFabDocked;
        Function2<C3061cWbN6pumKk, Integer, Unit> function24 = this.$bottomBar;
        int i2 = this.$$dirty;
        Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        final C1192OooOooo oooOooo3 = oooOooo;
        int i3 = i2;
        final int i4 = OyIbF7L6XB;
        Function2<C3061cWbN6pumKk, Integer, Unit> function25 = function24;
        final int i5 = SJowARcXwM;
        AnonymousClass1 r0 = r1;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function26 = function25;
        int i6 = SJowARcXwM;
        final int i7 = i3;
        int i8 = OyIbF7L6XB;
        final Function3<C0971OooOoO, C3061cWbN6pumKk, Integer, Unit> function32 = function3;
        AnonymousClass1 r1 = new Function1<C1187OooOoO0, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C1187OooOoO0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(C1187OooOoO0 oooOoO0) {
                Object obj;
                Object obj2;
                C2575Oooo000 oooo000;
                Object obj3;
                Integer num;
                int i;
                int i2;
                int HISPj7KHQ7;
                int OooOo00;
                Object obj4;
                Object obj5;
                int i3;
                C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
                List DxDJysLV5r = ((OooO) oooOooo3).DxDJysLV5r(ScaffoldLayoutContent.TopBar, function2);
                long j = Wja3o2vx62;
                ArrayList arrayList = new ArrayList(DxDJysLV5r.size());
                int size = DxDJysLV5r.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((C1178OooOO0o) DxDJysLV5r.get(i4)).cWbN6pumKk(j));
                }
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int OooO0oO = ((C1186OooOoO) obj).OooO0oO();
                    int o00Oo0 = OooOO0O.o00Oo0(arrayList);
                    if (1 <= o00Oo0) {
                        int i5 = 1;
                        while (true) {
                            Object obj6 = arrayList.get(i5);
                            int OooO0oO2 = ((C1186OooOoO) obj6).OooO0oO();
                            if (OooO0oO < OooO0oO2) {
                                obj = obj6;
                                OooO0oO = OooO0oO2;
                            }
                            if (i5 == o00Oo0) {
                                break;
                            }
                            i5++;
                        }
                    }
                }
                C1186OooOoO oooOoO = (C1186OooOoO) obj;
                int OooO0oO3 = oooOoO != null ? oooOoO.OooO0oO() : 0;
                List DxDJysLV5r2 = ((OooO) oooOooo3).DxDJysLV5r(ScaffoldLayoutContent.Snackbar, function22);
                long j2 = Wja3o2vx62;
                ArrayList arrayList2 = new ArrayList(DxDJysLV5r2.size());
                int size2 = DxDJysLV5r2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList2.add(((C1178OooOO0o) DxDJysLV5r2.get(i6)).cWbN6pumKk(j2));
                }
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    obj2 = arrayList2.get(0);
                    int OooO0oO4 = ((C1186OooOoO) obj2).OooO0oO();
                    int o00Oo02 = OooOO0O.o00Oo0(arrayList2);
                    if (1 <= o00Oo02) {
                        int i7 = 1;
                        while (true) {
                            Object obj7 = arrayList2.get(i7);
                            int OooO0oO5 = ((C1186OooOoO) obj7).OooO0oO();
                            if (OooO0oO4 < OooO0oO5) {
                                obj2 = obj7;
                                OooO0oO4 = OooO0oO5;
                            }
                            if (i7 == o00Oo02) {
                                break;
                            }
                            i7++;
                        }
                    }
                }
                C1186OooOoO oooOoO2 = (C1186OooOoO) obj2;
                int OooO0oO6 = oooOoO2 != null ? oooOoO2.OooO0oO() : 0;
                long j3 = Wja3o2vx62;
                ArrayList arrayList3 = new ArrayList();
                for (C1178OooOO0o cWbN6pumKk : ((OooO) oooOooo3).DxDJysLV5r(ScaffoldLayoutContent.Fab, function23)) {
                    C1186OooOoO cWbN6pumKk2 = cWbN6pumKk.cWbN6pumKk(j3);
                    if (cWbN6pumKk2.OooO0oO() == 0 || cWbN6pumKk2.OooOoOO() == 0) {
                        cWbN6pumKk2 = null;
                    }
                    if (cWbN6pumKk2 != null) {
                        arrayList3.add(cWbN6pumKk2);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        obj4 = null;
                    } else {
                        obj4 = arrayList3.get(0);
                        int OooOoOO = ((C1186OooOoO) obj4).OooOoOO();
                        int o00Oo03 = OooOO0O.o00Oo0(arrayList3);
                        if (1 <= o00Oo03) {
                            int i8 = 1;
                            while (true) {
                                Object obj8 = arrayList3.get(i8);
                                int OooOoOO2 = ((C1186OooOoO) obj8).OooOoOO();
                                if (OooOoOO < OooOoOO2) {
                                    obj4 = obj8;
                                    OooOoOO = OooOoOO2;
                                }
                                if (i8 == o00Oo03) {
                                    break;
                                }
                                i8++;
                            }
                        }
                    }
                    C8255OooO0o0.OooOO0(obj4);
                    int OooOoOO3 = ((C1186OooOoO) obj4).OooOoOO();
                    if (arrayList3.isEmpty()) {
                        obj5 = null;
                    } else {
                        obj5 = arrayList3.get(0);
                        int OooO0oO7 = ((C1186OooOoO) obj5).OooO0oO();
                        int o00Oo04 = OooOO0O.o00Oo0(arrayList3);
                        if (1 <= o00Oo04) {
                            int i9 = 1;
                            while (true) {
                                Object obj9 = arrayList3.get(i9);
                                int OooO0oO8 = ((C1186OooOoO) obj9).OooO0oO();
                                if (OooO0oO7 < OooO0oO8) {
                                    obj5 = obj9;
                                    OooO0oO7 = OooO0oO8;
                                }
                                if (i9 == o00Oo04) {
                                    break;
                                }
                                i9++;
                            }
                        }
                    }
                    C8255OooO0o0.OooOO0(obj5);
                    int OooO0oO9 = ((C1186OooOoO) obj5).OooO0oO();
                    if (i != C2576Oooo00O.End) {
                        i3 = (i4 - OooOoOO3) / 2;
                    } else if (((OooO) oooOooo3).getLayoutDirection() == LayoutDirection.Ltr) {
                        i3 = (i4 - oooOooo3.OooOo00(Oooo000.FabSpacing)) - OooOoOO3;
                    } else {
                        i3 = oooOooo3.OooOo00(Oooo000.FabSpacing);
                    }
                    oooo000 = new C2575Oooo000(z, i3, OooOoOO3, OooO0oO9);
                } else {
                    oooo000 = null;
                }
                List DxDJysLV5r3 = ((OooO) oooOooo3).DxDJysLV5r(ScaffoldLayoutContent.BottomBar, new HISPj7KHQ7(1529070963, new ScaffoldKt$ScaffoldLayout$1$1$1$bottomBarPlaceables$1(oooo000, function26, i7), true));
                long j4 = Wja3o2vx62;
                ArrayList arrayList4 = new ArrayList(DxDJysLV5r3.size());
                int size3 = DxDJysLV5r3.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    arrayList4.add(((C1178OooOO0o) DxDJysLV5r3.get(i10)).cWbN6pumKk(j4));
                }
                if (arrayList4.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList4.get(0);
                    int OooO0oO10 = ((C1186OooOoO) obj3).OooO0oO();
                    int o00Oo05 = OooOO0O.o00Oo0(arrayList4);
                    if (1 <= o00Oo05) {
                        int i11 = 1;
                        while (true) {
                            Object obj10 = arrayList4.get(i11);
                            int OooO0oO11 = ((C1186OooOoO) obj10).OooO0oO();
                            if (OooO0oO10 < OooO0oO11) {
                                obj3 = obj10;
                                OooO0oO10 = OooO0oO11;
                            }
                            if (i11 == o00Oo05) {
                                break;
                            }
                            i11++;
                        }
                    }
                }
                C1186OooOoO oooOoO3 = (C1186OooOoO) obj3;
                int OooO0oO12 = oooOoO3 != null ? oooOoO3.OooO0oO() : 0;
                if (oooo000 != null) {
                    C1192OooOooo oooOooo = oooOooo3;
                    boolean z = z;
                    if (OooO0oO12 == 0) {
                        HISPj7KHQ7 = oooo000.HISPj7KHQ7();
                        OooOo00 = oooOooo.OooOo00(Oooo000.FabSpacing);
                    } else if (z) {
                        i2 = (oooo000.HISPj7KHQ7() / 2) + OooO0oO12;
                        num = Integer.valueOf(i2);
                    } else {
                        HISPj7KHQ7 = oooo000.HISPj7KHQ7() + OooO0oO12;
                        OooOo00 = oooOooo.OooOo00(Oooo000.FabSpacing);
                    }
                    i2 = OooOo00 + HISPj7KHQ7;
                    num = Integer.valueOf(i2);
                } else {
                    num = null;
                }
                if (OooO0oO6 != 0) {
                    i = OooO0oO6 + (num != null ? num.intValue() : OooO0oO12);
                } else {
                    i = 0;
                }
                int i12 = i5 - OooO0oO3;
                C1192OooOooo oooOooo2 = oooOooo3;
                Integer num2 = num;
                List DxDJysLV5r4 = ((OooO) oooOooo2).DxDJysLV5r(ScaffoldLayoutContent.MainContent, new HISPj7KHQ7(-1132241596, new ScaffoldKt$ScaffoldLayout$1$1$1$bodyContentPlaceables$1(oooOooo2, OooO0oO12, function32, i7), true));
                long j5 = Wja3o2vx62;
                ArrayList arrayList5 = new ArrayList(DxDJysLV5r4.size());
                int i13 = 0;
                for (int size4 = DxDJysLV5r4.size(); i13 < size4; size4 = size4) {
                    arrayList5.add(((C1178OooOO0o) DxDJysLV5r4.get(i13)).cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j5, 0, 0, 0, i12, 7)));
                    i13++;
                    DxDJysLV5r4 = DxDJysLV5r4;
                }
                int size5 = arrayList5.size();
                for (int i14 = 0; i14 < size5; i14++) {
                    C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) arrayList5.get(i14), 0, OooO0oO3, 0.0f);
                }
                int i15 = 0;
                int size6 = arrayList.size();
                int i16 = 0;
                while (i16 < size6) {
                    C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) arrayList.get(i16), i15, i15, 0.0f);
                    i16++;
                    i15 = 0;
                }
                int i17 = i5;
                int size7 = arrayList2.size();
                for (int i18 = 0; i18 < size7; i18++) {
                    C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) arrayList2.get(i18), 0, i17 - i, 0.0f);
                }
                int i19 = i5;
                int size8 = arrayList4.size();
                for (int i20 = 0; i20 < size8; i20++) {
                    C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) arrayList4.get(i20), 0, i19 - OooO0oO12, 0.0f);
                }
                if (oooo000 != null) {
                    int i21 = i5;
                    int size9 = arrayList3.size();
                    for (int i22 = 0; i22 < size9; i22++) {
                        int Wja3o2vx62 = oooo000.Wja3o2vx62();
                        C8255OooO0o0.OooOO0(num2);
                        C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) arrayList3.get(i22), Wja3o2vx62, i21 - num2.intValue(), 0.0f);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        };
        return oooOooo2.OooOooo(i8, i6, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), r0);
    }
}
