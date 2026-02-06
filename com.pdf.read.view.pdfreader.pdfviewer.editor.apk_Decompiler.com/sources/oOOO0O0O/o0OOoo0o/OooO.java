package oOOO0O0O.o0OOoo0O;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oo0.C4507OooO0o0;
import oOOO0O0O.o0Oo0O0.C4561OooO0Oo;
import oOOO0O0O.o0Oo0O0.OooO0OO;

public final /* synthetic */ class OooO implements OooOOO, C4311OooO {
    public final /* synthetic */ Oooo000 o0000OO0;

    public /* synthetic */ OooO(Oooo000 oooo000) {
        this.o0000OO0 = oooo000;
    }

    public int BsUTWEAMAI(Object obj) {
        try {
            return ((C4477OooO0o0) obj).eyd3OXAZgV(this.o0000OO0) ? 1 : 0;
        } catch (MediaCodecUtil$DecoderQueryException unused) {
            return -1;
        }
    }

    public C4316OooO0o[] createExtractors() {
        C4456OooO0O0 oooO0O0 = OooO0OO.OooOOo0;
        Oooo000 oooo000 = this.o0000OO0;
        return new C4316OooO0o[]{oooO0O0.OooOoo(oooo000) ? new C4561OooO0Oo(oooO0O0.OooO0Oo(oooo000), oooo000) : new C4507OooO0o0(oooo000)};
    }
}
