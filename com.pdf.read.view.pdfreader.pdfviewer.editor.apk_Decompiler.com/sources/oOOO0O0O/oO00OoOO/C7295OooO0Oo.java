package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.eyd3OXAZgV;
import com.ping.comed.collect.C6982Oooo;
import java.util.AbstractQueue;
import oOOO0O0O.oOo00Oo0.OooO0O0;
import oOOO0O0O.oOo00Oo0.o0000;

/* renamed from: oOOO0O0O.oO00OOOo.OooO0Oo  reason: case insensitive filesystem */
public final class C7295OooO0Oo extends OooO0O0 {
    public final /* synthetic */ AbstractQueue o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7295OooO0Oo(AbstractQueue abstractQueue, Object obj, int i) {
        super(obj);
        this.o0000OO0 = i;
        this.o0000OO = abstractQueue;
    }

    public final Object HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                OooO nextInAccessQueue = ((OooO) obj).getNextInAccessQueue();
                if (nextInAccessQueue == ((OooO0OO) ((eyd3OXAZgV) this.o0000OO).o0000OO)) {
                    return null;
                }
                return nextInAccessQueue;
            case 1:
                OooO nextInWriteQueue = ((OooO) obj).getNextInWriteQueue();
                if (nextInWriteQueue == ((OooO0OO) ((eyd3OXAZgV) this.o0000OO).o0000OO)) {
                    return null;
                }
                return nextInWriteQueue;
            case 2:
                o0000 nextEvictable = ((o0000) obj).getNextEvictable();
                if (nextEvictable == ((C6982Oooo) this.o0000OO).o0000OO) {
                    return null;
                }
                return nextEvictable;
            default:
                o0000 nextExpirable = ((o0000) obj).getNextExpirable();
                if (nextExpirable == ((C6982Oooo) this.o0000OO).o0000OO) {
                    return null;
                }
                return nextExpirable;
        }
    }
}
