package oOOO0O0O.o0O0O0o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OoO00O.C4727OooO00o;

public final class OyIbF7L6XB {
    private final List<SJowARcXwM> encoders = new ArrayList();

    public final synchronized void HISPj7KHQ7(Class cls, C4727OooO00o oooO00o) {
        this.encoders.add(new SJowARcXwM(cls, oooO00o));
    }

    public final synchronized C4727OooO00o Wja3o2vx62(Class cls) {
        int size = this.encoders.size();
        for (int i = 0; i < size; i++) {
            SJowARcXwM sJowARcXwM = this.encoders.get(i);
            if (sJowARcXwM.HISPj7KHQ7(cls)) {
                return sJowARcXwM.HISPj7KHQ7;
            }
        }
        return null;
    }
}
