package oOOO0O0O.OoooO0O;

import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.Executor;

/* renamed from: oOOO0O0O.OoooO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C0758HISPj7KHQ7 implements Executor {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0758HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    private final void HISPj7KHQ7(Runnable runnable) {
    }

    public final void execute(Runnable runnable) {
        switch (this.o0000OO0) {
            case 0:
                C0759Wja3o2vx62.BsUTWEAMAI().eyd3OXAZgV(runnable);
                return;
            case 1:
                C0759Wja3o2vx62.BsUTWEAMAI().HISPj7KHQ7(runnable);
                return;
            case 2:
                runnable.run();
                return;
            case 3:
                AppLovinSdkUtils.runOnUiThread(runnable);
                return;
            default:
                return;
        }
    }
}
