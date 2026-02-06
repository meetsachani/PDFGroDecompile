package oOOO0O0O.o000oo0o;

import java.util.concurrent.ThreadPoolExecutor;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public final class OooOO0 extends C4651Wja3o2vx62 {
    public final /* synthetic */ C4651Wja3o2vx62 HISPj7KHQ7;
    public final /* synthetic */ ThreadPoolExecutor Wja3o2vx62;

    public OooOO0(C4651Wja3o2vx62 wja3o2vx62, ThreadPoolExecutor threadPoolExecutor) {
        this.HISPj7KHQ7 = wja3o2vx62;
        this.Wja3o2vx62 = threadPoolExecutor;
    }

    public final void OoooO0(C1786OooOoo0 oooOoo0) {
        ThreadPoolExecutor threadPoolExecutor = this.Wja3o2vx62;
        try {
            this.HISPj7KHQ7.OoooO0(oooOoo0);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    public final void OoooO00(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.Wja3o2vx62;
        try {
            this.HISPj7KHQ7.OoooO00(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
