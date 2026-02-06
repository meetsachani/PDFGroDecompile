package oOOO0O0O.oO00oOOo;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.signals.SignalManager;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00oOOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7520BsUTWEAMAI extends Wja3o2vx62 {
    final /* synthetic */ SignalManager this$0;

    public C7520BsUTWEAMAI(SignalManager signalManager) {
        this.this$0 = signalManager;
    }

    public void onBackground() {
        OooO.Companion.d("SignalManager", "SignalManager#onBackground()");
        this.this$0.setEnterBackgroundTime(System.currentTimeMillis());
        SignalManager signalManager = this.this$0;
        signalManager.setSessionDuration((this.this$0.getEnterBackgroundTime() - this.this$0.getEnterForegroundTime()) + signalManager.getSessionDuration());
    }

    public void onForeground() {
        OooO.Companion.d("SignalManager", "SignalManager#onForeground()");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.this$0.getEnterBackgroundTime() > ConfigManager.INSTANCE.getSignalsSessionTimeout()) {
            this.this$0.createNewSessionData();
        }
        this.this$0.setEnterForegroundTime(currentTimeMillis);
        this.this$0.setEnterBackgroundTime(0);
    }
}
