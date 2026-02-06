package androidx.navigation.serialization;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OOOoO.C2325HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOooo0o.C3507OooOo0O;

public abstract class eyd3OXAZgV {
    public static final int HISPj7KHQ7(KSerializer kSerializer) {
        int hashCode = kSerializer.getDescriptor().SJowARcXwM().hashCode();
        int DxDJysLV5r = kSerializer.getDescriptor().DxDJysLV5r();
        for (int i = 0; i < DxDJysLV5r; i++) {
            hashCode = (hashCode * 31) + kSerializer.getDescriptor().BsUTWEAMAI(i).hashCode();
        }
        return hashCode;
    }

    public static final String Wja3o2vx62(Object obj, LinkedHashMap linkedHashMap) {
        C8255OooO0o0.OooOOO0(obj, "route");
        KSerializer OoooOoO = C8368OooOo0o.OoooOoO(C8256OooO0oO.Wja3o2vx62(obj.getClass()));
        Map o0000O0 = new C2325HISPj7KHQ7(OoooOoO, linkedHashMap).o0000O0(obj);
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(OoooOoO);
        RouteSerializerKt$generateRouteWithArgs$1 routeSerializerKt$generateRouteWithArgs$1 = new RouteSerializerKt$generateRouteWithArgs$1(o0000O0, wja3o2vx62);
        int DxDJysLV5r = OoooOoO.getDescriptor().DxDJysLV5r();
        int i = 0;
        while (i < DxDJysLV5r) {
            String BsUTWEAMAI = OoooOoO.getDescriptor().BsUTWEAMAI(i);
            C3507OooOo0O oooOo0O = (C3507OooOo0O) linkedHashMap.get(BsUTWEAMAI);
            if (oooOo0O != null) {
                routeSerializerKt$generateRouteWithArgs$1.invoke(Integer.valueOf(i), BsUTWEAMAI, oooOo0O);
                i++;
            } else {
                throw new IllegalStateException(OooOOO0.eyd3OXAZgV(']', "Cannot locate NavType for argument [", BsUTWEAMAI).toString());
            }
        }
        return wja3o2vx62.eyd3OXAZgV();
    }
}
