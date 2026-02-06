package oOOO0O0O.o00O00oO;

import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O000o.DxDJysLV5r;
import oOOO0O0O.o00O000o.cWbN6pumKk;
import oOOO0O0O.o00O000o.eyd3OXAZgV;

public final class Oooo000 implements DxDJysLV5r {
    private final eyd3OXAZgV[] audioProcessors;
    private final C2050OoooO silenceSkippingAudioProcessor;
    private final cWbN6pumKk sonicAudioProcessor;

    public Oooo000(eyd3OXAZgV... eyd3oxazgvArr) {
        C2050OoooO ooooO = new C2050OoooO();
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
        eyd3OXAZgV[] eyd3oxazgvArr2 = new eyd3OXAZgV[(eyd3oxazgvArr.length + 2)];
        this.audioProcessors = eyd3oxazgvArr2;
        System.arraycopy(eyd3oxazgvArr, 0, eyd3oxazgvArr2, 0, eyd3oxazgvArr.length);
        this.silenceSkippingAudioProcessor = ooooO;
        this.sonicAudioProcessor = cwbn6pumkk;
        eyd3oxazgvArr2[eyd3oxazgvArr.length] = ooooO;
        eyd3oxazgvArr2[eyd3oxazgvArr.length + 1] = cwbn6pumkk;
    }

    public final long BsUTWEAMAI() {
        return this.silenceSkippingAudioProcessor.OyIbF7L6XB();
    }

    public final long DxDJysLV5r(long j) {
        return this.sonicAudioProcessor.isActive() ? this.sonicAudioProcessor.Wja3o2vx62(j) : j;
    }

    public final C1887Oooo00o HISPj7KHQ7(C1887Oooo00o oooo00o) {
        this.sonicAudioProcessor.DxDJysLV5r(oooo00o.HISPj7KHQ7);
        this.sonicAudioProcessor.eyd3OXAZgV(oooo00o.Wja3o2vx62);
        return oooo00o;
    }

    public final boolean Wja3o2vx62(boolean z) {
        this.silenceSkippingAudioProcessor.OooO0OO(z);
        return z;
    }

    public final eyd3OXAZgV[] eyd3OXAZgV() {
        return this.audioProcessors;
    }
}
