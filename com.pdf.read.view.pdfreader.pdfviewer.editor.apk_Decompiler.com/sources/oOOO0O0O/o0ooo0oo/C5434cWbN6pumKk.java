package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.Wja3o2vx62;
import java.util.Map;
import java.util.concurrent.Executor;
import oOOO0O0O.o00o0Oo.C2817cWbN6pumKk;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.C5539OooOoo0;

/* renamed from: oOOO0O0O.o0Ooo0oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5434cWbN6pumKk extends Wja3o2vx62 {
    public final /* synthetic */ Executor o0000OO;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public C5434cWbN6pumKk(Wja3o2vx62 wja3o2vx62, Executor executor) {
        this.o0000OO0 = wja3o2vx62;
        this.o0000OO = executor;
    }

    public final Object load(Object obj) {
        return this.o0000OO0.load(obj);
    }

    public final Map loadAll(Iterable iterable) {
        return this.o0000OO0.loadAll(iterable);
    }

    public final C5537OooOoOO reload(Object obj, Object obj2) {
        C5539OooOoo0 oooOoo0 = new C5539OooOoo0(new C2817cWbN6pumKk(this.o0000OO0, 1, obj, obj2));
        this.o0000OO.execute(oooOoo0);
        return oooOoo0;
    }
}
