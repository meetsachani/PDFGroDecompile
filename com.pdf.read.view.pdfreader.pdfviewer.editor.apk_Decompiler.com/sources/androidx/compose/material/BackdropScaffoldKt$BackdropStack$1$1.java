package androidx.compose.material;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BackdropScaffoldKt$BackdropStack$1$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $backLayer;
    final /* synthetic */ Function1<C1483HISPj7KHQ7, C1483HISPj7KHQ7> $calculateBackLayerConstraints;
    final /* synthetic */ Function4<C1483HISPj7KHQ7, Float, C3061cWbN6pumKk, Integer, Unit> $frontLayer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackdropScaffoldKt$BackdropStack$1$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function1<? super C1483HISPj7KHQ7, C1483HISPj7KHQ7> function1, Function4<? super C1483HISPj7KHQ7, ? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, int i) {
        super(2);
        this.$backLayer = function2;
        this.$calculateBackLayerConstraints = function1;
        this.$frontLayer = function4;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m157invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final OooOOO m157invoke0kLqBqw(C1192OooOooo oooOooo, long j) {
        C8255OooO0o0.OooOOO0(oooOooo, "$this$SubcomposeLayout");
        OooO oooO = (OooO) oooOooo;
        final C1186OooOoO cWbN6pumKk = ((C1178OooOO0o) OooOO0.o00000oO(oooO.DxDJysLV5r(BackdropLayers.Back, this.$backLayer))).cWbN6pumKk(this.$calculateBackLayerConstraints.invoke(new C1483HISPj7KHQ7(j)).OooO0Oo());
        List DxDJysLV5r = oooO.DxDJysLV5r(BackdropLayers.Front, new HISPj7KHQ7(-1222642649, new BackdropScaffoldKt$BackdropStack$1$1$placeables$1(this.$frontLayer, j, (float) cWbN6pumKk.OooO0oO(), this.$$dirty), true));
        final ArrayList arrayList = new ArrayList(DxDJysLV5r.size());
        int size = DxDJysLV5r.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((C1178OooOO0o) DxDJysLV5r.get(i)).cWbN6pumKk(j));
        }
        int max = Math.max(C1483HISPj7KHQ7.OooO0O0(j), cWbN6pumKk.OooOoOO());
        int max2 = Math.max(C1483HISPj7KHQ7.OooO00o(j), cWbN6pumKk.OooO0oO());
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C1186OooOoO oooOoO = (C1186OooOoO) arrayList.get(i2);
            max = Math.max(max, oooOoO.OooOoOO());
            max2 = Math.max(max2, oooOoO.OooO0oO());
        }
        return oooOooo.OooOooo(max, max2, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new Function1<C1187OooOoO0, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C1187OooOoO0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(C1187OooOoO0 oooOoO0) {
                C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
                C1187OooOoO0.OooO00o(oooOoO0, cWbN6pumKk, 0, 0);
                List<C1186OooOoO> list = arrayList;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C1187OooOoO0.OooO00o(oooOoO0, list.get(i), 0, 0);
                }
            }
        });
    }
}
