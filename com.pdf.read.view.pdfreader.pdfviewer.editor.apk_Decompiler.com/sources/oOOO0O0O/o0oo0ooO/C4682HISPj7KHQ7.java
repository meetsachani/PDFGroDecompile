package oOOO0O0O.o0Oo0OoO;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4625DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4638OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0Oo0OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4682HISPj7KHQ7 {
    public final float BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final List HISPj7KHQ7;
    public final String R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C4682HISPj7KHQ7(ArrayList arrayList, int i, int i2, int i3, float f, String str) {
        this.HISPj7KHQ7 = arrayList;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = f;
        this.R7N8DF4OVS = str;
    }

    public static C4682HISPj7KHQ7 HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        String str;
        float f;
        int i;
        int i2;
        try {
            oooOoo0.OooOoo0(4);
            int OooOOOo = (oooOoo0.OooOOOo() & 3) + 1;
            if (OooOOOo != 3) {
                ArrayList arrayList = new ArrayList();
                int OooOOOo2 = oooOoo0.OooOOOo() & 31;
                for (int i3 = 0; i3 < OooOOOo2; i3++) {
                    int OooOo0O = oooOoo0.OooOo0O();
                    int BsUTWEAMAI2 = oooOoo0.BsUTWEAMAI();
                    oooOoo0.OooOoo0(OooOo0O);
                    arrayList.add(C4625DxDJysLV5r.Wja3o2vx62(oooOoo0.DxDJysLV5r(), BsUTWEAMAI2, OooOo0O));
                }
                int OooOOOo3 = oooOoo0.OooOOOo();
                for (int i4 = 0; i4 < OooOOOo3; i4++) {
                    int OooOo0O2 = oooOoo0.OooOo0O();
                    int BsUTWEAMAI3 = oooOoo0.BsUTWEAMAI();
                    oooOoo0.OooOoo0(OooOo0O2);
                    arrayList.add(C4625DxDJysLV5r.Wja3o2vx62(oooOoo0.DxDJysLV5r(), BsUTWEAMAI3, OooOo0O2));
                }
                if (OooOOOo2 > 0) {
                    C4638OooOo0o DxDJysLV5r2 = OooOo.DxDJysLV5r(OooOOOo, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                    int i5 = DxDJysLV5r2.BsUTWEAMAI;
                    int i6 = DxDJysLV5r2.R7N8DF4OVS;
                    float f2 = DxDJysLV5r2.cWbN6pumKk;
                    str = String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(DxDJysLV5r2.HISPj7KHQ7), Integer.valueOf(DxDJysLV5r2.Wja3o2vx62), Integer.valueOf(DxDJysLV5r2.eyd3OXAZgV)});
                    i2 = i5;
                    i = i6;
                    f = f2;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                    str = null;
                }
                return new C4682HISPj7KHQ7(arrayList, OooOOOo, i2, i, f, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
