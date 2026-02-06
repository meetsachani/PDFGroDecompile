package androidx.navigation.serialization;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3507OooOo0O;

final class RouteSerializerKt$generateRouteWithArgs$1 extends Lambda implements Function3<Integer, String, C3507OooOo0O, Unit> {
    final /* synthetic */ Map<String, List<String>> $argMap;
    final /* synthetic */ Wja3o2vx62 $builder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RouteSerializerKt$generateRouteWithArgs$1(Map<String, ? extends List<String>> map, Wja3o2vx62 wja3o2vx62) {
        super(3);
        this.$argMap = map;
        this.$builder = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (String) obj2, (C3507OooOo0O) obj3);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str, C3507OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(str, "argName");
        C8255OooO0o0.OooOOO0(oooOo0O, "navType");
        List<String> list = this.$argMap.get(str);
        C8255OooO0o0.OooOO0(list);
        List<String> list2 = list;
        Wja3o2vx62 wja3o2vx62 = this.$builder;
        wja3o2vx62.getClass();
        int i2 = HISPj7KHQ7.HISPj7KHQ7[wja3o2vx62.DxDJysLV5r(i, oooOo0O).ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                for (String Wja3o2vx62 : list2) {
                    wja3o2vx62.Wja3o2vx62(str, Wja3o2vx62);
                }
            }
        } else if (list2.size() == 1) {
            wja3o2vx62.HISPj7KHQ7((String) OooOO0.o00000oO(list2));
        } else {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Expected one value for argument ", str, ", found ");
            OooOOO0.append(list2.size());
            OooOOO0.append("values instead.");
            throw new IllegalArgumentException(OooOOO0.toString().toString());
        }
    }
}
