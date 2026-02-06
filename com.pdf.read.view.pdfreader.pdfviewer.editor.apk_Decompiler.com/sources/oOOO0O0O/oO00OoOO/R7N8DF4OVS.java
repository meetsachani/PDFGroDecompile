package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.Wja3o2vx62;
import java.util.Map;
import java.util.concurrent.Executor;
import oOOO0O0O.o00ooO0O.OooOo;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00OOoo.C7324OooO0O0;

public final class R7N8DF4OVS extends Wja3o2vx62 {
    public final /* synthetic */ Wja3o2vx62 o0000OO;
    public final /* synthetic */ Executor o0000OO0;

    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, Executor executor) {
        this.o0000OO = wja3o2vx62;
        this.o0000OO0 = executor;
    }

    public final Object load(Object obj) {
        return this.o0000OO.load(obj);
    }

    public final Map loadAll(Iterable iterable) {
        return this.o0000OO.loadAll(iterable);
    }

    public final C7323OooO00o reload(Object obj, Object obj2) {
        C7324OooO0O0 oooO0O0 = new C7324OooO0O0(new OooOo(this, 4, obj, obj2));
        this.o0000OO0.execute(oooO0O0);
        return oooO0O0;
    }
}
