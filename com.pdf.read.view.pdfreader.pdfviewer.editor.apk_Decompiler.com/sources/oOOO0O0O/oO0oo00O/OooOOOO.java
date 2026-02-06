package oOOO0O0O.oO0OO00O;

import android.os.CountDownTimer;
import com.vungle.ads.internal.util.SuspendableTimer;

public final class OooOOOO extends CountDownTimer {
    final /* synthetic */ SuspendableTimer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOOO(long j, SuspendableTimer suspendableTimer) {
        super(j, j);
        this.this$0 = suspendableTimer;
    }

    public void onFinish() {
        SuspendableTimer suspendableTimer = this.this$0;
        suspendableTimer.onFinish.invoke();
        if (!suspendableTimer.repeats || suspendableTimer.isCanceled) {
            suspendableTimer.cancel();
            return;
        }
        suspendableTimer.setNextDurationSecs$vungle_ads_release(suspendableTimer.durationSecs);
        suspendableTimer.start();
    }

    public void onTick(long j) {
        this.this$0.onTick.invoke();
    }
}
