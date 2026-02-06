package oOOO0O0O.Ooooo00;

/* renamed from: oOOO0O0O.Ooooo00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0884cWbN6pumKk extends C0880OyIbF7L6XB {
    private final int size = 2;
    private float v1;
    private float v2;

    public C0884cWbN6pumKk(float f, float f2) {
        this.v1 = f;
        this.v2 = f2;
    }

    public final void BsUTWEAMAI(float f, int i) {
        if (i == 0) {
            this.v1 = f;
        } else if (i == 1) {
            this.v2 = f;
        }
    }

    public final void DxDJysLV5r() {
        this.v1 = 0.0f;
        this.v2 = 0.0f;
    }

    public final float HISPj7KHQ7(int i) {
        if (i == 0) {
            return this.v1;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.v2;
    }

    public final float R7N8DF4OVS() {
        return this.v1;
    }

    public final int Wja3o2vx62() {
        return this.size;
    }

    public final float cWbN6pumKk() {
        return this.v2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0884cWbN6pumKk) {
            C0884cWbN6pumKk cwbn6pumkk = (C0884cWbN6pumKk) obj;
            return cwbn6pumkk.v1 == this.v1 && cwbn6pumkk.v2 == this.v2;
        }
    }

    public final C0880OyIbF7L6XB eyd3OXAZgV() {
        return new C0884cWbN6pumKk(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(this.v2) + (Float.hashCode(this.v1) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.v1 + ", v2 = " + this.v2;
    }
}
