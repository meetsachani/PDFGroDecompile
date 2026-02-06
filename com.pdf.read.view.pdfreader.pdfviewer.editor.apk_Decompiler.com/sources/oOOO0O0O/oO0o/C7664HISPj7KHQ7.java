package oOOO0O0O.oO0O;

import java.util.concurrent.locks.LockSupport;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7664HISPj7KHQ7 implements DxDJysLV5r {
    public static final C7664HISPj7KHQ7 Wja3o2vx62 = new C7664HISPj7KHQ7(0);
    public static final C7664HISPj7KHQ7 eyd3OXAZgV = new C7664HISPj7KHQ7(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C7664HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void HISPj7KHQ7(long j) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (j >= 0) {
                    LockSupport.parkNanos(j);
                    return;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            default:
                throw new UnsupportedOperationException("Parking is prohibited on this thread. Most likely you are using blocking operation on the wrong thread/dispatcher that doesn't allow blocking. Consider wrapping you blocking code withContext(Dispatchers.IO) {...}.");
        }
    }

    public final void Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Thread thread = (Thread) obj;
                C8255OooO0o0.OooOOO0(thread, "token");
                LockSupport.unpark(thread);
                return;
            default:
                Thread thread2 = (Thread) obj;
                C8255OooO0o0.OooOOO0(thread2, "token");
                LockSupport.unpark(thread2);
                return;
        }
    }
}
