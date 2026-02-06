package oOOO0O0O.Ooooo00;

/* renamed from: oOOO0O0O.Ooooo00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0881R7N8DF4OVS extends C0880OyIbF7L6XB {
    private final int size = 1;
    private float value;

    public C0881R7N8DF4OVS(float f) {
        this.value = f;
    }

    public final void BsUTWEAMAI(float f, int i) {
        if (i == 0) {
            this.value = f;
        }
    }

    public final void DxDJysLV5r() {
        this.value = 0.0f;
    }

    public final float HISPj7KHQ7(int i) {
        if (i == 0) {
            return this.value;
        }
        return 0.0f;
    }

    public final float R7N8DF4OVS() {
        return this.value;
    }

    public final int Wja3o2vx62() {
        return this.size;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0881R7N8DF4OVS) && ((C0881R7N8DF4OVS) obj).value == this.value;
    }

    public final C0880OyIbF7L6XB eyd3OXAZgV() {
        return new C0881R7N8DF4OVS(0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.value;
    }
}
