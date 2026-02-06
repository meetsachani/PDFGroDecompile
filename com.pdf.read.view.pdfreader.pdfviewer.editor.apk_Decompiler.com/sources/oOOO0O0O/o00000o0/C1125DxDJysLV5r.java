package oOOO0O0O.o00000o0;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00000o0.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C1125DxDJysLV5r {
    private final int id;
    private final long model;
    private final String name;

    public C1125DxDJysLV5r(String str, long j, int i) {
        this.name = str;
        this.model = j;
        this.id = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        } else if (i < -1 || i > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float BsUTWEAMAI(int i);

    public abstract float DxDJysLV5r(int i);

    public abstract float[] HISPj7KHQ7(float[] fArr);

    public abstract float[] OyIbF7L6XB(float[] fArr);

    public final long R7N8DF4OVS() {
        return this.model;
    }

    public boolean SJowARcXwM() {
        return false;
    }

    public final int Wja3o2vx62() {
        long j = this.model;
        int i = C1134eyd3OXAZgV.HISPj7KHQ7;
        return (int) (j >> 32);
    }

    public final String cWbN6pumKk() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(getClass()).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C1125DxDJysLV5r dxDJysLV5r = (C1125DxDJysLV5r) obj;
        if (this.id == dxDJysLV5r.id && C8255OooO0o0.OooO0o(this.name, dxDJysLV5r.name)) {
            return C1134eyd3OXAZgV.DxDJysLV5r(this.model, dxDJysLV5r.model);
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        return this.id;
    }

    public int hashCode() {
        long j = this.model;
        int i = C1134eyd3OXAZgV.HISPj7KHQ7;
        return C0810OooO0o.DxDJysLV5r(this.name.hashCode() * 31, 31, j) + this.id;
    }

    public final String toString() {
        return this.name + " (id=" + this.id + ", model=" + C1134eyd3OXAZgV.BsUTWEAMAI(this.model) + ')';
    }
}
