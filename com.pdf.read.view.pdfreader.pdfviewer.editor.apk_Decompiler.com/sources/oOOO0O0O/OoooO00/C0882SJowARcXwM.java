package oOOO0O0O.Ooooo00;

import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.Ooooo00.SJowARcXwM  reason: case insensitive filesystem */
public final class C0882SJowARcXwM extends C0880OyIbF7L6XB {
    private final int size = 4;
    private float v1;
    private float v2;
    private float v3;
    private float v4;

    public C0882SJowARcXwM(float f, float f2, float f3, float f4) {
        this.v1 = f;
        this.v2 = f2;
        this.v3 = f3;
        this.v4 = f4;
    }

    public final void BsUTWEAMAI(float f, int i) {
        if (i == 0) {
            this.v1 = f;
        } else if (i == 1) {
            this.v2 = f;
        } else if (i == 2) {
            this.v3 = f;
        } else if (i == 3) {
            this.v4 = f;
        }
    }

    public final void DxDJysLV5r() {
        this.v1 = 0.0f;
        this.v2 = 0.0f;
        this.v3 = 0.0f;
        this.v4 = 0.0f;
    }

    public final float HISPj7KHQ7(int i) {
        if (i == 0) {
            return this.v1;
        }
        if (i == 1) {
            return this.v2;
        }
        if (i == 2) {
            return this.v3;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.v4;
    }

    public final float OyIbF7L6XB() {
        return this.v4;
    }

    public final float R7N8DF4OVS() {
        return this.v1;
    }

    public final float SJowARcXwM() {
        return this.v3;
    }

    public final int Wja3o2vx62() {
        return this.size;
    }

    public final float cWbN6pumKk() {
        return this.v2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0882SJowARcXwM) {
            C0882SJowARcXwM sJowARcXwM = (C0882SJowARcXwM) obj;
            return sJowARcXwM.v1 == this.v1 && sJowARcXwM.v2 == this.v2 && sJowARcXwM.v3 == this.v3 && sJowARcXwM.v4 == this.v4;
        }
    }

    public final C0880OyIbF7L6XB eyd3OXAZgV() {
        return new C0882SJowARcXwM(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(this.v4) + C0810OooO0o.HISPj7KHQ7(this.v3, C0810OooO0o.HISPj7KHQ7(this.v2, Float.hashCode(this.v1) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.v1 + ", v2 = " + this.v2 + ", v3 = " + this.v3 + ", v4 = " + this.v4;
    }
}
