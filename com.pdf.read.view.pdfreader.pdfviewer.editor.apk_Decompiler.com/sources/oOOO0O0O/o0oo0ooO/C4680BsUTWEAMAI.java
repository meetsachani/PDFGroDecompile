package oOOO0O0O.o0Oo0OoO;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4625DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4636OooOo0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0Oo0OoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4680BsUTWEAMAI {
    private static final int SPS_NAL_UNIT_TYPE = 33;
    public final String DxDJysLV5r;
    public final List HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final float eyd3OXAZgV;

    public C4680BsUTWEAMAI(List list, int i, float f, String str) {
        this.HISPj7KHQ7 = list;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = f;
        this.DxDJysLV5r = str;
    }

    public static C4680BsUTWEAMAI HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        int i;
        C4643OooOoo0 oooOoo02 = oooOoo0;
        try {
            oooOoo02.OooOoo0(21);
            int OooOOOo = oooOoo0.OooOOOo() & 3;
            int OooOOOo2 = oooOoo0.OooOOOo();
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < OooOOOo2; i4++) {
                oooOoo02.OooOoo0(1);
                int OooOo0O = oooOoo0.OooOo0O();
                for (int i5 = 0; i5 < OooOo0O; i5++) {
                    int OooOo0O2 = oooOoo0.OooOo0O();
                    i3 += OooOo0O2 + 4;
                    oooOoo02.OooOoo0(OooOo0O2);
                }
            }
            oooOoo02.OooOoOO(BsUTWEAMAI);
            byte[] bArr = new byte[i3];
            float f = 1.0f;
            String str = null;
            int i6 = 0;
            int i7 = 0;
            while (i6 < OooOOOo2) {
                int OooOOOo3 = oooOoo0.OooOOOo() & 63;
                int OooOo0O3 = oooOoo0.OooOo0O();
                int i8 = i2;
                while (i8 < OooOo0O3) {
                    int OooOo0O4 = oooOoo0.OooOo0O();
                    System.arraycopy(OooOo.HISPj7KHQ7, i2, bArr, i7, 4);
                    int i9 = i7 + 4;
                    System.arraycopy(oooOoo0.DxDJysLV5r(), oooOoo0.BsUTWEAMAI(), bArr, i9, OooOo0O4);
                    if (OooOOOo3 == 33 && i8 == 0) {
                        C4636OooOo0 eyd3OXAZgV2 = OooOo.eyd3OXAZgV(i9, i9 + OooOo0O4, bArr);
                        i = OooOOOo2;
                        str = C4625DxDJysLV5r.HISPj7KHQ7(eyd3OXAZgV2.HISPj7KHQ7, eyd3OXAZgV2.Wja3o2vx62, eyd3OXAZgV2.eyd3OXAZgV, eyd3OXAZgV2.DxDJysLV5r, eyd3OXAZgV2.BsUTWEAMAI, eyd3OXAZgV2.R7N8DF4OVS);
                        f = eyd3OXAZgV2.cWbN6pumKk;
                    } else {
                        i = OooOOOo2;
                    }
                    i7 = i9 + OooOo0O4;
                    oooOoo02.OooOoo0(OooOo0O4);
                    i8++;
                    OooOOOo2 = i;
                    i2 = 0;
                }
                int i10 = OooOOOo2;
                i6++;
                i2 = 0;
            }
            return new C4680BsUTWEAMAI(i3 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), OooOOOo + 1, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e);
        }
    }
}
