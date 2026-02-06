package oOOO0O0O.o00OO0OO;

import com.inmobi.commons.core.configs.CrashConfig;
import java.math.BigInteger;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;

public final class HISPj7KHQ7 implements C2203Oooo0OO {
    public final /* synthetic */ Wja3o2vx62 HISPj7KHQ7;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final long getDurationUs() {
        Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        return wja3o2vx62.streamReader.HISPj7KHQ7(wja3o2vx62.totalGranules);
    }

    public final Oooo0 getSeekPoints(long j) {
        Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        long Wja3o2vx62 = wja3o2vx62.streamReader.Wja3o2vx62(j);
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j, C1919OooOo0o.OyIbF7L6XB((BigInteger.valueOf(Wja3o2vx62).multiply(BigInteger.valueOf(wja3o2vx62.payloadEndPosition - wja3o2vx62.payloadStartPosition)).divide(BigInteger.valueOf(wja3o2vx62.totalGranules)).longValue() + wja3o2vx62.payloadStartPosition) - CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, wja3o2vx62.payloadStartPosition, wja3o2vx62.payloadEndPosition - 1));
        return new Oooo0(oooo0o0, oooo0o0);
    }

    public final boolean isSeekable() {
        return true;
    }
}
