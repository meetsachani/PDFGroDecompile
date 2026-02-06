package androidx.navigation.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3507OooOo0O;

final class RouteSerializerKt$generateRoutePattern$2 extends Lambda implements Function3<Integer, String, C3507OooOo0O, Unit> {
    final /* synthetic */ Wja3o2vx62 $builder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RouteSerializerKt$generateRoutePattern$2(Wja3o2vx62 wja3o2vx62) {
        super(3);
        this.$builder = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (String) obj2, (C3507OooOo0O) obj3);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str, C3507OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(str, "argName");
        C8255OooO0o0.OooOOO0(oooOo0O, "navType");
        Wja3o2vx62 wja3o2vx62 = this.$builder;
        wja3o2vx62.getClass();
        int i2 = HISPj7KHQ7.HISPj7KHQ7[wja3o2vx62.DxDJysLV5r(i, oooOo0O).ordinal()];
        if (i2 == 1) {
            wja3o2vx62.HISPj7KHQ7("{" + str + '}');
        } else if (i2 == 2) {
            wja3o2vx62.Wja3o2vx62(str, "{" + str + '}');
        }
    }
}
