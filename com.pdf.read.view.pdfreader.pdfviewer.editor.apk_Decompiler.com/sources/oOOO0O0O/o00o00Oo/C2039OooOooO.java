package oOOO0O0O.o00O00oO;

import android.content.Context;
import oOOO0O0O.o00O000o.DxDJysLV5r;
import oOOO0O0O.o00O000o.eyd3OXAZgV;
import oOOO0O0O.o00O00o0.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00oO.OooOooO  reason: case insensitive filesystem */
public final class C2039OooOooO {
    /* access modifiers changed from: private */
    public C2010BsUTWEAMAI audioCapabilities = C2010BsUTWEAMAI.HISPj7KHQ7;
    /* access modifiers changed from: private */
    public OooO audioOffloadListener;
    /* access modifiers changed from: private */
    public C2038OooOoo0 audioOffloadSupportProvider;
    /* access modifiers changed from: private */
    public DxDJysLV5r audioProcessorChain;
    /* access modifiers changed from: private */
    public C2037OooOoo audioTrackBufferSizeProvider = C2037OooOoo.HISPj7KHQ7;
    private boolean buildCalled;
    /* access modifiers changed from: private */
    public final Context context;
    /* access modifiers changed from: private */
    public boolean enableAudioTrackPlaybackParams;
    /* access modifiers changed from: private */
    public boolean enableFloatOutput;

    public C2039OooOooO(Context context2) {
        this.context = context2;
    }

    public final void OooO00o(boolean z) {
        this.enableAudioTrackPlaybackParams = z;
    }

    public final void OooO0O0(boolean z) {
        this.enableFloatOutput = z;
    }

    public final C2048Oooo0oO OyIbF7L6XB() {
        C8253OooO0Oo.OooOOO0(!this.buildCalled);
        this.buildCalled = true;
        if (this.audioProcessorChain == null) {
            this.audioProcessorChain = new Oooo000(new eyd3OXAZgV[0]);
        }
        if (this.audioOffloadSupportProvider == null) {
            this.audioOffloadSupportProvider = new C2033OooOo0o(this.context);
        }
        return new C2048Oooo0oO(this);
    }
}
