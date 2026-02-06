package oOOO0O0O.oO0;

import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o00oOO.C5569OooO0oO;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7615cWbN6pumKk;

public abstract class HISPj7KHQ7 {
    private final C7611OyIbF7L6XB callOptions;
    private final C7553OooO00o channel;

    public HISPj7KHQ7(C7553OooO00o oooO00o, C7611OyIbF7L6XB oyIbF7L6XB) {
        C5505OooOOO0.OoooO0O(oooO00o, "channel");
        this.channel = oooO00o;
        this.callOptions = oyIbF7L6XB;
    }

    public final C7611OyIbF7L6XB HISPj7KHQ7() {
        return this.callOptions;
    }

    public final C7553OooO00o Wja3o2vx62() {
        return this.channel;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0.HISPj7KHQ7, oOOO0O0O.o0o00oOO.OooO0oO] */
    public final C5569OooO0oO eyd3OXAZgV(TimeUnit timeUnit) {
        C7553OooO00o oooO00o = this.channel;
        C7611OyIbF7L6XB oyIbF7L6XB = this.callOptions;
        oyIbF7L6XB.getClass();
        C7575OooOo0o HISPj7KHQ7 = C7575OooOo0o.HISPj7KHQ7(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, timeUnit);
        C7615cWbN6pumKk OooO0O0 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB);
        OooO0O0.HISPj7KHQ7 = HISPj7KHQ7;
        return new HISPj7KHQ7(oooO00o, new C7611OyIbF7L6XB(OooO0O0));
    }
}
