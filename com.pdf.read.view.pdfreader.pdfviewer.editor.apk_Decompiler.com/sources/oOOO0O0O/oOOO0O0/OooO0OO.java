package oOOO0O0O.Oooo0o0;

import android.content.Context;
import com.applovin.impl.c1;
import com.inmobi.media.C5740aa;
import com.inmobi.media.Tc;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00OoO0o.DxDJysLV5r;

public final /* synthetic */ class OooO0OO implements Runnable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0OO(Context context, int i) {
        this.o0000OO0 = i;
        this.o0000OO = context;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C0621OooO0oO.HISPj7KHQ7(this.o0000OO);
                return;
            case 1:
                C0621OooO0oO.OooOo0(this.o0000OO);
                return;
            case 2:
                new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new OooO0OO(this.o0000OO, 3));
                return;
            case 3:
                DxDJysLV5r.Wja3o2vx62(this.o0000OO);
                return;
            case 4:
                c1.b(this.o0000OO);
                return;
            case 5:
                Tc.d(this.o0000OO);
                return;
            case 6:
                Tc.b(this.o0000OO);
                return;
            default:
                C5740aa.a(this.o0000OO);
                return;
        }
    }
}
