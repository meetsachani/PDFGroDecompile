package oOOO0O0O.o00o0Oo;

import com.google.common.cache.Wja3o2vx62;
import com.inmobi.media.C5810f5;
import com.inmobi.media.Fd;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import oOOO0O0O.o00o0oO.C2902OooOO0;

/* renamed from: oOOO0O0O.o00o0Oo.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C2817cWbN6pumKk implements Callable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C2817cWbN6pumKk(Fd fd, String str, C5810f5 f5Var) {
        this.o0000OO0 = 2;
        this.o0000OO = fd;
        this.o0000OOo = str;
        this.o0000OOO = f5Var;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                return ((ArrayList) this.o0000OOO).addAll(((C2902OooOO0) ((OooO00o) this.o0000OO).mWorkDatabase.OooOoo()).HISPj7KHQ7((String) this.o0000OOo));
            case 1:
                return ((Wja3o2vx62) this.o0000OO).reload(this.o0000OOO, this.o0000OOo).get();
            default:
                return Fd.a((Fd) this.o0000OO, (String) this.o0000OOo, (C5810f5) this.o0000OOO);
        }
    }

    public /* synthetic */ C2817cWbN6pumKk(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }
}
