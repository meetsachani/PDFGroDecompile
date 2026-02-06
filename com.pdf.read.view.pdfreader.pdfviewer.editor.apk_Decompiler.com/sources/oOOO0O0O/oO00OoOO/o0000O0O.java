package oOOO0O0O.oO00ooOo;

import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class o0000O0O implements Runnable {
    public final /* synthetic */ Runnable o0000OO;
    public final /* synthetic */ o000OO o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ o0000OO0 o0000OOo;

    public o0000O0O(o0000OO0 o0000oo0, o000OO o000oo, OooO00o oooO00o, long j) {
        this.o0000OOo = o0000oo0;
        this.o0000OO0 = o000oo;
        this.o0000OO = oooO00o;
        this.o0000OOO = j;
    }

    public final void run() {
        this.o0000OOo.execute(this.o0000OO0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.o0000OO.toString());
        sb.append("(scheduled in SynchronizationContext with delay of ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000OOO, ")");
    }
}
