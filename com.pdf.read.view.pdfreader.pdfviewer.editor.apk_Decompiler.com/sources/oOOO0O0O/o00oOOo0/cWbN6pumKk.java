package oOOO0O0O.o00OOOO0;

import androidx.media3.common.ParserException;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public abstract class cWbN6pumKk {
    private static final String TAG = "WavHeaderReader";

    public static boolean HISPj7KHQ7(C2187OooOOo0 oooOOo0) {
        C1913OooOOOo oooOOOo = new C1913OooOOOo(8);
        int i = R7N8DF4OVS.HISPj7KHQ7(oooOOo0, oooOOOo).HISPj7KHQ7;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        oooOOo0.peekFully(oooOOOo.DxDJysLV5r(), 0, 4);
        oooOOOo.OooOooO(0);
        int OooO0OO = oooOOOo.OooO0OO();
        if (OooO0OO == 1463899717) {
            return true;
        }
        OooO.eyd3OXAZgV(TAG, "Unsupported form type: " + OooO0OO);
        return false;
    }

    public static R7N8DF4OVS Wja3o2vx62(int i, C2187OooOOo0 oooOOo0, C1913OooOOOo oooOOOo) {
        R7N8DF4OVS HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7(oooOOo0, oooOOOo);
        while (true) {
            int i2 = HISPj7KHQ7.HISPj7KHQ7;
            if (i2 == i) {
                return HISPj7KHQ7;
            }
            C8900eyd3OXAZgV.OooO00o(i2, "Ignoring unknown WAV chunk: ", TAG);
            long j = HISPj7KHQ7.Wja3o2vx62;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 <= 2147483647L) {
                oooOOo0.skipFully((int) j2);
                HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7(oooOOo0, oooOOOo);
            } else {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
        }
    }
}
