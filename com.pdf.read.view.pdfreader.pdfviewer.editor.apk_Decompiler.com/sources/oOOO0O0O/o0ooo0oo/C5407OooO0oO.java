package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.eyd3OXAZgV;
import java.util.AbstractQueue;
import oOOO0O0O.o0Ooo.C5173OooO0o0;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooO0oO  reason: case insensitive filesystem */
public final class C5407OooO0oO extends C5173OooO0o0 {
    public final /* synthetic */ AbstractQueue o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5407OooO0oO(AbstractQueue abstractQueue, C5426OooOoOO oooOoOO, int i) {
        super(oooOoOO);
        this.o0000OO0 = i;
        this.o0000OO = abstractQueue;
    }

    public final Object HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C5426OooOoOO nextInAccessQueue = ((C5426OooOoOO) obj).getNextInAccessQueue();
                if (nextInAccessQueue == ((C5405OooO0o) ((eyd3OXAZgV) this.o0000OO).o0000OO)) {
                    return null;
                }
                return nextInAccessQueue;
            default:
                C5426OooOoOO nextInWriteQueue = ((C5426OooOoOO) obj).getNextInWriteQueue();
                if (nextInWriteQueue == ((C5405OooO0o) ((eyd3OXAZgV) this.o0000OO).o0000OO)) {
                    return null;
                }
                return nextInWriteQueue;
        }
    }
}
