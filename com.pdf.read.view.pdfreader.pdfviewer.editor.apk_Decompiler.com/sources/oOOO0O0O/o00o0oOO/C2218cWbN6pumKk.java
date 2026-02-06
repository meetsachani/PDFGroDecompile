package oOOO0O0O.o00O0OoO;

import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.eyd3OXAZgV;
import oOOO0O0O.oOO00O.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00O0OoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2218cWbN6pumKk {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final List HISPj7KHQ7;
    public final int OooO00o;
    public final float OooO0O0;
    public final String OooO0OO;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C2218cWbN6pumKk(ArrayList arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.HISPj7KHQ7 = arrayList;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
        this.cWbN6pumKk = i6;
        this.SJowARcXwM = i7;
        this.OyIbF7L6XB = i8;
        this.OooO00o = i9;
        this.OooO0O0 = f;
        this.OooO0OO = str;
    }

    public static C2218cWbN6pumKk HISPj7KHQ7(C1913OooOOOo oooOOOo) {
        String str;
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        try {
            oooOOOo.OooOooo(4);
            int OooOOo = (oooOOOo.OooOOo() & 3) + 1;
            if (OooOOo != 3) {
                ArrayList arrayList = new ArrayList();
                int OooOOo2 = oooOOOo.OooOOo() & 31;
                for (int i9 = 0; i9 < OooOOo2; i9++) {
                    int OooOo = oooOOOo.OooOo();
                    int BsUTWEAMAI2 = oooOOOo.BsUTWEAMAI();
                    oooOOOo.OooOooo(OooOo);
                    arrayList.add(eyd3OXAZgV.Wja3o2vx62(oooOOOo.DxDJysLV5r(), BsUTWEAMAI2, OooOo));
                }
                int OooOOo3 = oooOOOo.OooOOo();
                for (int i10 = 0; i10 < OooOOo3; i10++) {
                    int OooOo2 = oooOOOo.OooOo();
                    int BsUTWEAMAI3 = oooOOOo.BsUTWEAMAI();
                    oooOOOo.OooOooo(OooOo2);
                    arrayList.add(eyd3OXAZgV.Wja3o2vx62(oooOOOo.DxDJysLV5r(), BsUTWEAMAI3, OooOo2));
                }
                if (OooOOo2 > 0) {
                    oOOO0O0O.oOO00O.eyd3OXAZgV DxDJysLV5r2 = DxDJysLV5r.DxDJysLV5r(OooOOo, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                    int i11 = DxDJysLV5r2.BsUTWEAMAI;
                    int i12 = DxDJysLV5r2.R7N8DF4OVS;
                    int i13 = DxDJysLV5r2.OooO0oO;
                    int i14 = DxDJysLV5r2.OooO0oo;
                    int i15 = DxDJysLV5r2.OooO;
                    int i16 = DxDJysLV5r2.OooOO0;
                    float f2 = DxDJysLV5r2.cWbN6pumKk;
                    str = String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(DxDJysLV5r2.HISPj7KHQ7), Integer.valueOf(DxDJysLV5r2.Wja3o2vx62), Integer.valueOf(DxDJysLV5r2.eyd3OXAZgV)});
                    i2 = i15;
                    i = i16;
                    f = f2;
                    i5 = DxDJysLV5r2.OyIbF7L6XB + 8;
                    i4 = i13;
                    i3 = i14;
                    i8 = i11;
                    i7 = i12;
                    i6 = DxDJysLV5r2.SJowARcXwM + 8;
                } else {
                    i8 = -1;
                    i7 = -1;
                    i6 = -1;
                    i5 = -1;
                    i4 = -1;
                    i3 = -1;
                    i2 = -1;
                    f = 1.0f;
                    str = null;
                    i = 16;
                }
                return new C2218cWbN6pumKk(arrayList, OooOOo, i8, i7, i6, i5, i4, i3, i2, i, f, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
