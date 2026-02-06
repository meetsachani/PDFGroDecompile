package oOOO0O0O.o0Oo0;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0oOoo00.OooO;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0Oo0.OooOO0o  reason: case insensitive filesystem */
public final class C4510OooOO0o implements C4513OooOOo0, C4511OooOOOo {
    private final C4678Wja3o2vx62 allocator;
    @Nullable
    private C4511OooOOOo callback;
    @Nullable
    private OooOO0O listener;
    private C4513OooOOo0 mediaPeriod;
    private C4516OooOo0O mediaSource;
    private boolean notifiedPrepareError;
    public final OooOo00 o0000OO0;
    private long preparePositionOverrideUs = C.TIME_UNSET;
    private final long preparePositionUs;

    public C4510OooOO0o(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        this.o0000OO0 = oooOo00;
        this.allocator = wja3o2vx62;
        this.preparePositionUs = j;
    }

    public final void BsUTWEAMAI(OooOo00 oooOo00) {
        long j = this.preparePositionUs;
        long j2 = this.preparePositionOverrideUs;
        if (j2 != C.TIME_UNSET) {
            j = j2;
        }
        C4516OooOo0O oooOo0O = this.mediaSource;
        oooOo0O.getClass();
        C4513OooOOo0 BsUTWEAMAI = oooOo0O.BsUTWEAMAI(oooOo00, this.allocator, j);
        this.mediaPeriod = BsUTWEAMAI;
        if (this.callback != null) {
            BsUTWEAMAI.DxDJysLV5r(this, j);
        }
    }

    public final void DxDJysLV5r(C4511OooOOOo oooOOOo, long j) {
        this.callback = oooOOOo;
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        if (oooOOo0 != null) {
            long j2 = this.preparePositionUs;
            long j3 = this.preparePositionOverrideUs;
            if (j3 != C.TIME_UNSET) {
                j2 = j3;
            }
            oooOOo0.DxDJysLV5r(this, j2);
        }
    }

    public final void HISPj7KHQ7(C4542OoooOoO ooooOoO) {
        C4513OooOOo0 oooOOo0 = (C4513OooOOo0) ooooOoO;
        C4511OooOOOo oooOOOo = this.callback;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        oooOOOo.HISPj7KHQ7(this);
    }

    public final void OooO00o() {
        if (this.mediaPeriod != null) {
            C4516OooOo0O oooOo0O = this.mediaSource;
            oooOo0O.getClass();
            oooOo0O.DxDJysLV5r(this.mediaPeriod);
        }
    }

    public final void OooO0O0(C4516OooOo0O oooOo0O) {
        C3607eyd3OXAZgV.OooO0Oo(this.mediaSource == null);
        this.mediaSource = oooOo0O;
    }

    public final void OyIbF7L6XB(long j) {
        this.preparePositionOverrideUs = j;
    }

    public final long R7N8DF4OVS() {
        return this.preparePositionOverrideUs;
    }

    public final long SJowARcXwM() {
        return this.preparePositionUs;
    }

    public final void Wja3o2vx62(C4513OooOOo0 oooOOo0) {
        Handler handler = null;
        C4511OooOOOo oooOOOo = this.callback;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        oooOOOo.Wja3o2vx62(this);
        OooOO0O oooOO0O = this.listener;
        if (oooOO0O != null) {
            C9591OooOO0o oooOO0o = (C9591OooOO0o) oooOO0O;
            oooOO0o.getClass();
            handler.getClass();
            handler.post(new C6600OooOo00(oooOO0o, this.o0000OO0));
        }
    }

    public final long cWbN6pumKk(long j, o000000O o000000o) {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.cWbN6pumKk(j, o000000o);
    }

    public final boolean continueLoading(long j) {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        return oooOOo0 != null && oooOOo0.continueLoading(j);
    }

    public final void discardBuffer(long j, boolean z) {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        oooOOo0.discardBuffer(j, z);
    }

    public final long eyd3OXAZgV(OooO[] oooOArr, boolean[] zArr, C4541OoooOo0[] ooooOo0Arr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.preparePositionOverrideUs;
        if (j3 == C.TIME_UNSET || j != this.preparePositionUs) {
            j2 = j;
        } else {
            this.preparePositionOverrideUs = C.TIME_UNSET;
            j2 = j3;
        }
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.eyd3OXAZgV(oooOArr, zArr, ooooOo0Arr, zArr2, j2);
    }

    public final long getBufferedPositionUs() {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.getBufferedPositionUs();
    }

    public final long getNextLoadPositionUs() {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.getNextLoadPositionUs();
    }

    public final o0OoOo0 getTrackGroups() {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.getTrackGroups();
    }

    public final boolean isLoading() {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        return oooOOo0 != null && oooOOo0.isLoading();
    }

    public final void maybeThrowPrepareError() {
        try {
            C4513OooOOo0 oooOOo0 = this.mediaPeriod;
            if (oooOOo0 != null) {
                oooOOo0.maybeThrowPrepareError();
                return;
            }
            C4516OooOo0O oooOo0O = this.mediaSource;
            if (oooOo0O != null) {
                oooOo0O.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e) {
            OooOO0O oooOO0O = this.listener;
            if (oooOO0O == null) {
                throw e;
            } else if (!this.notifiedPrepareError) {
                this.notifiedPrepareError = true;
                ((C9591OooOO0o) oooOO0O).OooOoo0(this.o0000OO0, e);
            }
        }
    }

    public final long readDiscontinuity() {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.readDiscontinuity();
    }

    public final void reevaluateBuffer(long j) {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        oooOOo0.reevaluateBuffer(j);
    }

    public final long seekToUs(long j) {
        C4513OooOOo0 oooOOo0 = this.mediaPeriod;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return oooOOo0.seekToUs(j);
    }
}
