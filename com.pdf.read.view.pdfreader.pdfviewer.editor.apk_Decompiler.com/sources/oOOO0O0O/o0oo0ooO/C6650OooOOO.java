package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.DocumentException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOOO  reason: case insensitive filesystem */
public class C6650OooOOO implements C6660R7N8DF4OVS {
    public C6637HISPj7KHQ7 o000;
    public float o0000OO;
    public float o0000OO0;
    public float o0000OOO;
    public float o0000OOo;
    public C6637HISPj7KHQ7 o0000Oo;
    public int o0000Oo0;
    public int o0000OoO;
    public float o0000o;
    public boolean o0000o0;
    public float o0000o0O;
    public float o0000o0o;
    public float o0000oO0;
    public float o0000oOO;
    public C6637HISPj7KHQ7 o0000oOo;
    public C6637HISPj7KHQ7 o0000oo0;
    public C6637HISPj7KHQ7 o0000ooO;
    public C6637HISPj7KHQ7 o000O000;

    public C6650OooOOO(float f, float f2, float f3, float f4) {
        this.o0000Oo0 = 0;
        this.o0000Oo = null;
        this.o0000OoO = -1;
        this.o0000o0 = false;
        this.o0000o0O = -1.0f;
        this.o0000o0o = -1.0f;
        this.o0000o = -1.0f;
        this.o0000oO0 = -1.0f;
        this.o0000oOO = -1.0f;
        this.o0000oOo = null;
        this.o0000oo0 = null;
        this.o0000ooO = null;
        this.o000 = null;
        this.o000O000 = null;
        this.o0000OO0 = f;
        this.o0000OO = f2;
        this.o0000OOO = f3;
        this.o0000OOo = f4;
    }

    public final float BsUTWEAMAI() {
        return this.o0000OOO - this.o0000OO0;
    }

    public final float DxDJysLV5r(float f, int i) {
        if ((i & this.o0000OoO) != 0) {
            return f != -1.0f ? f : this.o0000o0O;
        }
        return 0.0f;
    }

    public void HISPj7KHQ7(C6650OooOOO oooOOO) {
        this.o0000Oo0 = oooOOO.o0000Oo0;
        this.o0000Oo = oooOOO.o0000Oo;
        this.o0000OoO = oooOOO.o0000OoO;
        this.o0000o0 = oooOOO.o0000o0;
        this.o0000o0O = oooOOO.o0000o0O;
        this.o0000o0o = oooOOO.o0000o0o;
        this.o0000o = oooOOO.o0000o;
        this.o0000oO0 = oooOOO.o0000oO0;
        this.o0000oOO = oooOOO.o0000oOO;
        this.o0000oOo = oooOOO.o0000oOo;
        this.o0000oo0 = oooOOO.o0000oo0;
        this.o0000ooO = oooOOO.o0000ooO;
        this.o000 = oooOOO.o000;
        this.o000O000 = oooOOO.o000O000;
    }

    public void OooO00o() {
        this.o0000OO = 0.0f;
    }

    public void OooO0O0() {
        this.o0000OO0 = 0.0f;
    }

    public void OooO0OO(float f) {
        this.o0000OOO = f;
    }

    public void OooO0Oo(float f) {
        this.o0000OOo = f;
    }

    public final C6650OooOOO OyIbF7L6XB() {
        C6650OooOOO oooOOO = new C6650OooOOO(this.o0000OO, this.o0000OO0, this.o0000OOo, this.o0000OOO);
        int i = (this.o0000Oo0 + 90) % 360;
        oooOOO.o0000Oo0 = i;
        if (!(i == 90 || i == 180 || i == 270)) {
            oooOOO.o0000Oo0 = 0;
        }
        return oooOOO;
    }

    public final boolean R7N8DF4OVS(int i) {
        int i2 = this.o0000OoO;
        return i2 != -1 && (i2 & i) == i;
    }

    public void SJowARcXwM() {
        float f = this.o0000OO0;
        float f2 = this.o0000OOO;
        if (f > f2) {
            this.o0000OO0 = f2;
            this.o0000OOO = f;
        }
        float f3 = this.o0000OO;
        float f4 = this.o0000OOo;
        if (f3 > f4) {
            this.o0000OO = f4;
            this.o0000OOo = f3;
        }
    }

    public final float Wja3o2vx62() {
        return this.o0000OOo - this.o0000OO;
    }

    public final boolean cWbN6pumKk() {
        int i = this.o0000OoO;
        if (i == -1 || i == 0) {
            return false;
        }
        return this.o0000o0O > 0.0f || this.o0000o0o > 0.0f || this.o0000o > 0.0f || this.o0000oO0 > 0.0f || this.o0000oOO > 0.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6650OooOOO)) {
            return false;
        }
        C6650OooOOO oooOOO = (C6650OooOOO) obj;
        return oooOOO.o0000OO0 == this.o0000OO0 && oooOOO.o0000OO == this.o0000OO && oooOOO.o0000OOO == this.o0000OOO && oooOOO.o0000OOo == this.o0000OOo && oooOOO.o0000Oo0 == this.o0000Oo0;
    }

    public int eyd3OXAZgV() {
        return this.o0000Oo0;
    }

    public final List getChunks() {
        return new ArrayList();
    }

    public final boolean isContent() {
        return true;
    }

    public boolean isNestable() {
        return false;
    }

    public final boolean process(C6663cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Rectangle: ");
        stringBuffer.append(BsUTWEAMAI());
        stringBuffer.append('x');
        stringBuffer.append(Wja3o2vx62());
        stringBuffer.append(" (rot: ");
        stringBuffer.append(this.o0000Oo0);
        stringBuffer.append(" degrees)");
        return stringBuffer.toString();
    }

    public int type() {
        return 30;
    }

    public C6650OooOOO(float f, float f2) {
        this(0.0f, 0.0f, f, f2);
    }

    public C6650OooOOO(C6650OooOOO oooOOO) {
        this(oooOOO.o0000OO0, oooOOO.o0000OO, oooOOO.o0000OOO, oooOOO.o0000OOo);
        HISPj7KHQ7(oooOOO);
    }
}
