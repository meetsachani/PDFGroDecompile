package oOOO0O0O.o0OOo0Oo;

import oOOO0O0O.o0OOo0O.o00Ooo;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOoO  reason: case insensitive filesystem */
public final class C4245OooOoO implements C4234OooO0o0 {
    private final C4232OooO0Oo[] audioProcessors;
    private final C4260Oooo0oo silenceSkippingAudioProcessor;
    private final C4262OoooO00 sonicAudioProcessor;

    public C4245OooOoO(C4232OooO0Oo... oooO0OoArr) {
        C4260Oooo0oo oooo0oo = new C4260Oooo0oo();
        C4262OoooO00 ooooO00 = new C4262OoooO00();
        C4232OooO0Oo[] oooO0OoArr2 = new C4232OooO0Oo[(oooO0OoArr.length + 2)];
        this.audioProcessors = oooO0OoArr2;
        System.arraycopy(oooO0OoArr, 0, oooO0OoArr2, 0, oooO0OoArr.length);
        this.silenceSkippingAudioProcessor = oooo0oo;
        this.sonicAudioProcessor = ooooO00;
        oooO0OoArr2[oooO0OoArr.length] = oooo0oo;
        oooO0OoArr2[oooO0OoArr.length + 1] = ooooO00;
    }

    public final long BsUTWEAMAI() {
        return this.silenceSkippingAudioProcessor.OyIbF7L6XB();
    }

    public final long DxDJysLV5r(long j) {
        return this.sonicAudioProcessor.Wja3o2vx62(j);
    }

    public final o00Ooo HISPj7KHQ7(o00Ooo o00ooo) {
        this.sonicAudioProcessor.DxDJysLV5r(o00ooo.o0000OO0);
        this.sonicAudioProcessor.eyd3OXAZgV(o00ooo.o0000OO);
        return o00ooo;
    }

    public final boolean Wja3o2vx62(boolean z) {
        this.silenceSkippingAudioProcessor.OooO0O0(z);
        return z;
    }

    public final C4232OooO0Oo[] eyd3OXAZgV() {
        return this.audioProcessors;
    }
}
