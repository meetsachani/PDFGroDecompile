package oOOO0O0O.o00O0OoO;

import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.eyd3OXAZgV;
import oOOO0O0O.oOO00O.DxDJysLV5r;
import oOOO0O0O.oOO00O.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0OoO.OooOoo0  reason: case insensitive filesystem */
public final class C2196OooOoo0 {
    private static final int SPS_NAL_UNIT_TYPE = 33;
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final List HISPj7KHQ7;
    public final String OooO00o;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final float SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C2196OooOoo0(List list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, String str) {
        this.HISPj7KHQ7 = list;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
        this.cWbN6pumKk = i6;
        this.SJowARcXwM = f;
        this.OyIbF7L6XB = i7;
        this.OooO00o = str;
    }

    public static C2196OooOoo0 HISPj7KHQ7(C1913OooOOOo oooOOOo) {
        int i;
        int i2;
        C1913OooOOOo oooOOOo2 = oooOOOo;
        try {
            oooOOOo2.OooOooo(21);
            int OooOOo = oooOOOo.OooOOo() & 3;
            int OooOOo2 = oooOOOo.OooOOo();
            int BsUTWEAMAI2 = oooOOOo.BsUTWEAMAI();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < OooOOo2; i5++) {
                oooOOOo2.OooOooo(1);
                int OooOo = oooOOOo.OooOo();
                for (int i6 = 0; i6 < OooOo; i6++) {
                    int OooOo2 = oooOOOo.OooOo();
                    i4 += OooOo2 + 4;
                    oooOOOo2.OooOooo(OooOo2);
                }
            }
            oooOOOo2.OooOooO(BsUTWEAMAI2);
            byte[] bArr = new byte[i4];
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            float f = 1.0f;
            String str = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 < OooOOo2) {
                int OooOOo3 = oooOOOo.OooOOo() & 63;
                int OooOo3 = oooOOOo.OooOo();
                int i15 = i3;
                while (i15 < OooOo3) {
                    int OooOo4 = oooOOOo.OooOo();
                    int i16 = OooOOo2;
                    System.arraycopy(DxDJysLV5r.HISPj7KHQ7, i3, bArr, i14, 4);
                    int i17 = i14 + 4;
                    System.arraycopy(oooOOOo.DxDJysLV5r(), oooOOOo.BsUTWEAMAI(), bArr, i17, OooOo4);
                    if (OooOOo3 == 33 && i15 == 0) {
                        HISPj7KHQ7 eyd3OXAZgV2 = DxDJysLV5r.eyd3OXAZgV(i17, i17 + OooOo4, bArr);
                        int i18 = eyd3OXAZgV2.BsUTWEAMAI + 8;
                        i8 = eyd3OXAZgV2.R7N8DF4OVS + 8;
                        i9 = eyd3OXAZgV2.OooO0Oo;
                        int i19 = eyd3OXAZgV2.OooO0o0;
                        int i20 = eyd3OXAZgV2.OooO0o;
                        float f2 = eyd3OXAZgV2.OooO0O0;
                        int i21 = eyd3OXAZgV2.OooO0OO;
                        i2 = OooOOo3;
                        i = OooOo3;
                        i7 = i18;
                        str = eyd3OXAZgV.HISPj7KHQ7(eyd3OXAZgV2.HISPj7KHQ7, eyd3OXAZgV2.Wja3o2vx62, eyd3OXAZgV2.eyd3OXAZgV, eyd3OXAZgV2.DxDJysLV5r, eyd3OXAZgV2.cWbN6pumKk, eyd3OXAZgV2.SJowARcXwM);
                        float f3 = f2;
                        i11 = i20;
                        i10 = i19;
                        i12 = i21;
                        f = f3;
                    } else {
                        i2 = OooOOo3;
                        i = OooOo3;
                    }
                    i14 = i17 + OooOo4;
                    oooOOOo2.OooOooo(OooOo4);
                    i15++;
                    OooOOo2 = i16;
                    OooOOo3 = i2;
                    OooOo3 = i;
                    i3 = 0;
                }
                int i22 = OooOOo2;
                i13++;
                i3 = 0;
            }
            return new C2196OooOoo0(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), OooOOo + 1, i7, i8, i9, i10, i11, f, i12, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e);
        }
    }
}
