package oOOO0O0O.OoooooO;

import androidx.compose.runtime.saveable.BsUTWEAMAI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000OOo.C1441HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1056R7N8DF4OVS {
    private long constraintsOfCachedLambdas = C8275HISPj7KHQ7.Wja3o2vx62(0, 0, 15);
    private C1491Wja3o2vx62 densityOfCachedLambdas = new C1493eyd3OXAZgV(0.0f, 0.0f);
    private final Function0<C1059cWbN6pumKk> itemProvider;
    private final Map<Object, C1044BsUTWEAMAI> lambdasCache = new LinkedHashMap();
    private final C1441HISPj7KHQ7 saveableStateHolder;

    public C1056R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, Function0 function0) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "saveableStateHolder");
        this.saveableStateHolder = bsUTWEAMAI;
        this.itemProvider = function0;
    }

    public final Object HISPj7KHQ7(Object obj) {
        C1044BsUTWEAMAI bsUTWEAMAI = this.lambdasCache.get(obj);
        C1059cWbN6pumKk invoke = this.itemProvider.invoke();
        Integer num = (Integer) invoke.Wja3o2vx62().get(obj);
        if (num == null) {
            return null;
        }
        invoke.HISPj7KHQ7(num.intValue());
        throw null;
    }

    public final Function0 Wja3o2vx62() {
        return this.itemProvider;
    }

    public final void eyd3OXAZgV(C1491Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        if (!wja3o2vx62.equals(this.densityOfCachedLambdas) || !C1483HISPj7KHQ7.eyd3OXAZgV(j, this.constraintsOfCachedLambdas)) {
            this.densityOfCachedLambdas = wja3o2vx62;
            this.constraintsOfCachedLambdas = j;
            this.lambdasCache.clear();
        }
    }
}
