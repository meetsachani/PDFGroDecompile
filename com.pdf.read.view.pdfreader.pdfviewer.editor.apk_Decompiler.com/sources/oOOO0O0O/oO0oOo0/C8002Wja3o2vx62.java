package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.schedulers.HISPj7KHQ7;
import java.util.concurrent.ThreadFactory;

/* renamed from: oOOO0O0O.oO0Ooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8002Wja3o2vx62 {
    public final int HISPj7KHQ7;
    public final C8004eyd3OXAZgV[] Wja3o2vx62;
    public long eyd3OXAZgV;

    public C8002Wja3o2vx62(int i, ThreadFactory threadFactory) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = new C8004eyd3OXAZgV[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.Wja3o2vx62[i2] = new HISPj7KHQ7(threadFactory);
        }
    }

    public final C8004eyd3OXAZgV HISPj7KHQ7() {
        int i = this.HISPj7KHQ7;
        if (i == 0) {
            return C7988DxDJysLV5r.o0000OoO;
        }
        long j = this.eyd3OXAZgV;
        this.eyd3OXAZgV = 1 + j;
        return this.Wja3o2vx62[(int) (j % ((long) i))];
    }
}
