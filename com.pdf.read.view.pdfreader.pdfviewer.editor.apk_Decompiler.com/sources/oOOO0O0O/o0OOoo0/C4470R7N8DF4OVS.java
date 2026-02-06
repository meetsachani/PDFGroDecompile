package oOOO0O0O.o0OOoo0;

import com.google.android.exoplayer2.ParserException;
import oOOO0O0O.o00OOOO0.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoo0.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C4470R7N8DF4OVS {
    private static final String TAG = "WavHeaderReader";

    public static boolean HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(8);
        int i = R7N8DF4OVS.Wja3o2vx62(oooO0oO, oooOoo0).HISPj7KHQ7;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        oooO0oO.peekFully(oooOoo0.DxDJysLV5r(), 0, 4);
        oooOoo0.OooOoOO(0);
        int OooO00o = oooOoo0.OooO00o();
        if (OooO00o == 1463899717) {
            return true;
        }
        C4632OooOOOo.eyd3OXAZgV(TAG, "Unsupported form type: " + OooO00o);
        return false;
    }

    public static R7N8DF4OVS Wja3o2vx62(int i, C4318OooO0oO oooO0oO, C4643OooOoo0 oooOoo0) {
        R7N8DF4OVS Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62(oooO0oO, oooOoo0);
        while (true) {
            int i2 = Wja3o2vx62.HISPj7KHQ7;
            if (i2 == i) {
                return Wja3o2vx62;
            }
            C3038OoooO.OooOO0(i2, "Ignoring unknown WAV chunk: ", TAG);
            long j = Wja3o2vx62.Wja3o2vx62 + 8;
            if (j <= 2147483647L) {
                oooO0oO.skipFully((int) j);
                Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62(oooO0oO, oooOoo0);
            } else {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
        }
    }
}
