package oOOO0O0O.o0OOoOo0;

import com.inmobi.commons.core.configs.CrashConfig;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4454HISPj7KHQ7 implements C4333OooOo0O {
    public final /* synthetic */ C4463Wja3o2vx62 HISPj7KHQ7;

    public C4454HISPj7KHQ7(C4463Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final long getDurationUs() {
        C4463Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        return wja3o2vx62.streamReader.HISPj7KHQ7(wja3o2vx62.totalGranules);
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        C4463Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        long Wja3o2vx62 = wja3o2vx62.streamReader.Wja3o2vx62(j);
        C4334OooOo0o oooOo0o = new C4334OooOo0o(j, C4650Oooo0o0.OooO00o(((((wja3o2vx62.payloadEndPosition - wja3o2vx62.payloadStartPosition) * Wja3o2vx62) / wja3o2vx62.totalGranules) + wja3o2vx62.payloadStartPosition) - CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, wja3o2vx62.payloadStartPosition, wja3o2vx62.payloadEndPosition - 1));
        return new C4332OooOo00(oooOo0o, oooOo0o);
    }

    public final boolean isSeekable() {
        return true;
    }
}
