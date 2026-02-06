package oOOO0O0O.o0OOOO0o;

import com.five_corp.ad.internal.hub.global.d;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o0OO0ooo.C4011SJowARcXwM;
import oOOO0O0O.o0OOOOoO.C4037HISPj7KHQ7;

public final class Wja3o2vx62 implements d {
    public final Object HISPj7KHQ7 = new Object();
    public C1947OooOO0 Wja3o2vx62;

    public Wja3o2vx62(int i, C4037HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62 = new C1947OooOO0(i, hISPj7KHQ7.Wja3o2vx62 ? 2 : 3);
    }

    public final C1947OooOO0 HISPj7KHQ7() {
        C1947OooOO0 oooOO0;
        synchronized (this.HISPj7KHQ7) {
            oooOO0 = this.Wja3o2vx62;
        }
        return oooOO0;
    }

    public final void a(C4011SJowARcXwM sJowARcXwM) {
        int i = sJowARcXwM.HISPj7KHQ7.Wja3o2vx62 ? 2 : 3;
        synchronized (this.HISPj7KHQ7) {
            this.Wja3o2vx62 = new C1947OooOO0(this.Wja3o2vx62.HISPj7KHQ7, i);
        }
    }
}
