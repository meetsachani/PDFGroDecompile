package com.facebook.bolts;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.sdk.controller.f;
import java.util.concurrent.Executor;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements Executor {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public final void execute(Runnable runnable) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(runnable, f.b.g);
                new Handler(Looper.getMainLooper()).post(runnable);
                return;
            case 1:
                oOOO0O0O.DxDJysLV5r.HISPj7KHQ7.DxDJysLV5r().Wja3o2vx62(runnable);
                return;
            case 2:
                oOOO0O0O.DxDJysLV5r.HISPj7KHQ7.DxDJysLV5r().HISPj7KHQ7(runnable);
                return;
            case 3:
                new Thread(runnable).start();
                return;
            case 4:
                runnable.run();
                return;
            case 5:
                OooO0o.R7N8DF4OVS().post(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
