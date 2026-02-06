package oOOO0O0O.oOo0000O;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO00ooo0.C7651OooOO0o;
import oOOO0O0O.oO00ooo0.OooOOO0;

public final class o000O0 extends OutputStream {
    /* access modifiers changed from: private */
    public final List<o00oOOo> bufferList = new ArrayList();
    private o00oOOo current;
    public final /* synthetic */ o000O0O0 o0000OO0;

    public o000O0(o000O0O0 o000o0o0) {
        this.o0000OO0 = o000o0o0;
    }

    public static int Wja3o2vx62(o000O0 o000o0) {
        Iterator<o00oOOo> it2 = o000o0.bufferList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((C7651OooOO0o) it2.next()).Wja3o2vx62();
        }
        return i;
    }

    public final void write(int i) {
        o00oOOo o00oooo = this.current;
        if (o00oooo == null || ((C7651OooOO0o) o00oooo).eyd3OXAZgV() <= 0) {
            write(new byte[]{(byte) i}, 0, 1);
            return;
        }
        ((C7651OooOO0o) this.current).DxDJysLV5r((byte) i);
    }

    public final void write(byte[] bArr, int i, int i2) {
        o00oOOo o00oooo = this.current;
        o000O0O0 o000o0o0 = this.o0000OO0;
        if (o00oooo == null) {
            C7651OooOO0o HISPj7KHQ7 = ((OooOOO0) o000o0o0.bufferAllocator).HISPj7KHQ7(i2);
            this.current = HISPj7KHQ7;
            this.bufferList.add(HISPj7KHQ7);
        }
        while (i2 > 0) {
            int min = Math.min(i2, ((C7651OooOO0o) this.current).eyd3OXAZgV());
            if (min == 0) {
                C7651OooOO0o HISPj7KHQ72 = ((OooOOO0) o000o0o0.bufferAllocator).HISPj7KHQ7(Math.max(i2, ((C7651OooOO0o) this.current).Wja3o2vx62() * 2));
                this.current = HISPj7KHQ72;
                this.bufferList.add(HISPj7KHQ72);
            } else {
                ((C7651OooOO0o) this.current).BsUTWEAMAI(bArr, i, min);
                i += min;
                i2 -= min;
            }
        }
    }
}
