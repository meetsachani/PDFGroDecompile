package oOOO0O0O.o0000Oo0;

import android.os.Parcel;
import android.util.Base64;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1344OooO0oO;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.OooO0O0;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1486OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.Oooo0OO  reason: case insensitive filesystem */
public final class C1243Oooo0OO {
    private Parcel parcel;

    public C1243Oooo0OO() {
        Parcel obtain = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain, "obtain()");
        this.parcel = obtain;
    }

    public final String BsUTWEAMAI() {
        String encodeToString = Base64.encodeToString(this.parcel.marshall(), 0);
        C8255OooO0o0.OooOO0o(encodeToString, "encodeToString(bytes, Base64.DEFAULT)");
        return encodeToString;
    }

    public final void DxDJysLV5r(long j) {
        long eyd3OXAZgV = C1484OooO00o.eyd3OXAZgV(j);
        byte b2 = 0;
        if (!C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Unspecified)) {
            if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Sp)) {
                b2 = 1;
            } else if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Em)) {
                b2 = 2;
            }
        }
        HISPj7KHQ7(b2);
        if (!C1486OooO0OO.DxDJysLV5r(C1484OooO00o.eyd3OXAZgV(j), C1486OooO0OO.Unspecified)) {
            Wja3o2vx62(C1484OooO00o.DxDJysLV5r(j));
        }
    }

    public final void HISPj7KHQ7(byte b2) {
        this.parcel.writeByte(b2);
    }

    public final void R7N8DF4OVS() {
        this.parcel.recycle();
        Parcel obtain = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain, "obtain()");
        this.parcel = obtain;
    }

    public final void Wja3o2vx62(float f) {
        this.parcel.writeFloat(f);
    }

    public final void eyd3OXAZgV(C1302OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "spanStyle");
        byte b2 = 1;
        if (!OooOO0O.OooO00o(oooO0oo.BsUTWEAMAI(), OooOO0O.Unspecified)) {
            HISPj7KHQ7((byte) 1);
            this.parcel.writeLong(oooO0oo.BsUTWEAMAI());
        }
        if (!C1484OooO00o.Wja3o2vx62(oooO0oo.SJowARcXwM(), C1484OooO00o.Unspecified)) {
            HISPj7KHQ7((byte) 2);
            DxDJysLV5r(oooO0oo.SJowARcXwM());
        }
        C1345OooO0oo OooO0O0 = oooO0oo.OooO0O0();
        if (OooO0O0 != null) {
            HISPj7KHQ7((byte) 3);
            this.parcel.writeInt(OooO0O0.cWbN6pumKk());
        }
        C1342OooO0o OyIbF7L6XB = oooO0oo.OyIbF7L6XB();
        if (OyIbF7L6XB != null) {
            int BsUTWEAMAI = OyIbF7L6XB.BsUTWEAMAI();
            HISPj7KHQ7((byte) 4);
            HISPj7KHQ7((!C1342OooO0o.eyd3OXAZgV(BsUTWEAMAI, C1342OooO0o.Normal) && C1342OooO0o.eyd3OXAZgV(BsUTWEAMAI, C1342OooO0o.Italic)) ? (byte) 1 : 0);
        }
        C1344OooO0oO OooO00o = oooO0oo.OooO00o();
        if (OooO00o != null) {
            int cWbN6pumKk = OooO00o.cWbN6pumKk();
            HISPj7KHQ7((byte) 5);
            if (!C1344OooO0oO.BsUTWEAMAI(cWbN6pumKk, C1344OooO0oO.None)) {
                if (!C1344OooO0oO.BsUTWEAMAI(cWbN6pumKk, C1344OooO0oO.All)) {
                    if (C1344OooO0oO.BsUTWEAMAI(cWbN6pumKk, C1344OooO0oO.Weight)) {
                        b2 = 2;
                    } else if (C1344OooO0oO.BsUTWEAMAI(cWbN6pumKk, C1344OooO0oO.Style)) {
                        b2 = 3;
                    }
                }
                HISPj7KHQ7(b2);
            }
            b2 = 0;
            HISPj7KHQ7(b2);
        }
        String cWbN6pumKk2 = oooO0oo.cWbN6pumKk();
        if (cWbN6pumKk2 != null) {
            HISPj7KHQ7((byte) 6);
            this.parcel.writeString(cWbN6pumKk2);
        }
        if (!C1484OooO00o.Wja3o2vx62(oooO0oo.OooO0OO(), C1484OooO00o.Unspecified)) {
            HISPj7KHQ7((byte) 7);
            DxDJysLV5r(oooO0oo.OooO0OO());
        }
        Wja3o2vx62 eyd3OXAZgV = oooO0oo.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            float Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62();
            HISPj7KHQ7((byte) 8);
            Wja3o2vx62(Wja3o2vx62);
        }
        OooO0O0 OooO = oooO0oo.OooO();
        if (OooO != null) {
            HISPj7KHQ7((byte) 9);
            Wja3o2vx62(OooO.Wja3o2vx62());
            Wja3o2vx62(OooO.eyd3OXAZgV());
        }
        if (!OooOO0O.OooO00o(oooO0oo.Wja3o2vx62(), OooOO0O.Unspecified)) {
            HISPj7KHQ7((byte) 10);
            this.parcel.writeLong(oooO0oo.Wja3o2vx62());
        }
        SJowARcXwM OooO0oO = oooO0oo.OooO0oO();
        if (OooO0oO != null) {
            HISPj7KHQ7((byte) 11);
            this.parcel.writeInt(OooO0oO.BsUTWEAMAI());
        }
        C1114Oooo0o0 OooO0o = oooO0oo.OooO0o();
        if (OooO0o != null) {
            HISPj7KHQ7((byte) 12);
            this.parcel.writeLong(OooO0o.eyd3OXAZgV());
            Wja3o2vx62(eyd3OXAZgV.R7N8DF4OVS(OooO0o.DxDJysLV5r()));
            Wja3o2vx62(eyd3OXAZgV.cWbN6pumKk(OooO0o.DxDJysLV5r()));
            Wja3o2vx62(OooO0o.Wja3o2vx62());
        }
    }
}
