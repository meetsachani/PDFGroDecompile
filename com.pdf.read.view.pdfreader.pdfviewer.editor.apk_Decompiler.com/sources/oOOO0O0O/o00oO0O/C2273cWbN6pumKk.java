package oOOO0O0O.o00OO0o;

import androidx.media3.decoder.DecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00Oo.C1928OooO00o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00Oo.C1931SJowARcXwM;

/* renamed from: oOOO0O0O.o00OO0o.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C2273cWbN6pumKk extends C1928OooO00o implements C2269OyIbF7L6XB {
    private final String name;

    public C2273cWbN6pumKk(String str) {
        super(new C2261OooO0OO[2], new C2262OooO0Oo[2]);
        this.name = str;
        OooO0O0();
    }

    public final DecoderException BsUTWEAMAI(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    public final C1931SJowARcXwM DxDJysLV5r() {
        return new C2270R7N8DF4OVS(this);
    }

    public abstract C2271SJowARcXwM OooO0OO(byte[] bArr, int i, boolean z);

    public final DecoderException R7N8DF4OVS(C1930R7N8DF4OVS r7n8df4ovs, C1931SJowARcXwM sJowARcXwM, boolean z) {
        C2261OooO0OO oooO0OO = (C2261OooO0OO) r7n8df4ovs;
        C2262OooO0Oo oooO0Oo = (C2262OooO0Oo) sJowARcXwM;
        try {
            ByteBuffer byteBuffer = oooO0OO.o0000OOO;
            byteBuffer.getClass();
            C2271SJowARcXwM OooO0OO = OooO0OO(byteBuffer.array(), byteBuffer.limit(), z);
            oooO0Oo.R7N8DF4OVS(oooO0OO.o0000Oo0, OooO0OO, oooO0OO.o0000OoO);
            oooO0Oo.o0000OO = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    public final C1930R7N8DF4OVS eyd3OXAZgV() {
        return new C1930R7N8DF4OVS(1);
    }

    public final void setPositionUs(long j) {
    }
}
