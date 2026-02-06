package oOOO0O0O.o0oooO00;

import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0oooO00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6853HISPj7KHQ7 {
    private List segments = new ArrayList(5);

    public final void HISPj7KHQ7(C6854Wja3o2vx62 wja3o2vx62) {
        this.segments.add(wja3o2vx62);
    }

    public final C6854Wja3o2vx62 Wja3o2vx62(int i) {
        return (C6854Wja3o2vx62) this.segments.get(i);
    }

    public final int eyd3OXAZgV() {
        return this.segments.size();
    }

    public final String toString() {
        int Wja3o2vx62;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 1; i < this.segments.size(); i++) {
            stringBuffer.append(Wja3o2vx62(i));
            if (i < this.segments.size() - 1 && ((Wja3o2vx62 = Wja3o2vx62(i + 1).Wja3o2vx62()) == 1 || Wja3o2vx62 == 2)) {
                stringBuffer.append('/');
            }
        }
        return stringBuffer.toString();
    }
}
