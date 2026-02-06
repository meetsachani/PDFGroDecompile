package oOOO0O0O.o0OOo0Oo;

import androidx.annotation.Nullable;

public final class OooOo {
    public final Oooo000 HISPj7KHQ7 = C4244OooOo0o.HISPj7KHQ7;
    /* access modifiers changed from: private */
    public C4230OooO0O0 audioCapabilities = C4230OooO0O0.HISPj7KHQ7;
    /* access modifiers changed from: private */
    @Nullable
    public C4234OooO0o0 audioProcessorChain;
    /* access modifiers changed from: private */
    public boolean enableAudioTrackPlaybackParams;
    /* access modifiers changed from: private */
    public boolean enableFloatOutput;
    /* access modifiers changed from: private */
    public int offloadMode = 0;

    public final void OooO00o(int i) {
        this.offloadMode = i;
    }

    public final void OyIbF7L6XB(boolean z) {
        this.enableFloatOutput = z;
    }

    public final C4250OooOooO R7N8DF4OVS() {
        if (this.audioProcessorChain == null) {
            this.audioProcessorChain = new C4245OooOoO(new C4232OooO0Oo[0]);
        }
        return new C4250OooOooO(this);
    }

    public final void SJowARcXwM(boolean z) {
        this.enableAudioTrackPlaybackParams = z;
    }

    public final void cWbN6pumKk(C4230OooO0O0 oooO0O0) {
        oooO0O0.getClass();
        this.audioCapabilities = oooO0O0;
    }
}
