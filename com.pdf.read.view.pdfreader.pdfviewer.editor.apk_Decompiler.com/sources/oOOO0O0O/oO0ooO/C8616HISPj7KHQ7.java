package oOOO0O0O.oO0ooO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooOO.C8757eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8616HISPj7KHQ7 {
    private final int alpha;
    private final int color;
    private final float height;
    private final float rotation;
    private final float scaleX;
    @NotNull
    private final C8757eyd3OXAZgV shape;
    private final float width;
    private final float x;
    private final float y;

    public C8616HISPj7KHQ7(float f, float f2, float f3, float f4, int i, float f5, float f6, C8757eyd3OXAZgV eyd3oxazgv, int i2) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "shape");
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.color = i;
        this.rotation = f5;
        this.scaleX = f6;
        this.shape = eyd3oxazgv;
        this.alpha = i2;
    }

    public final float BsUTWEAMAI() {
        return this.width;
    }

    public final C8757eyd3OXAZgV DxDJysLV5r() {
        return this.shape;
    }

    public final int HISPj7KHQ7() {
        return this.color;
    }

    public final float R7N8DF4OVS() {
        return this.x;
    }

    public final float Wja3o2vx62() {
        return this.rotation;
    }

    public final float cWbN6pumKk() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8616HISPj7KHQ7)) {
            return false;
        }
        C8616HISPj7KHQ7 hISPj7KHQ7 = (C8616HISPj7KHQ7) obj;
        return Float.compare(this.x, hISPj7KHQ7.x) == 0 && Float.compare(this.y, hISPj7KHQ7.y) == 0 && Float.compare(this.width, hISPj7KHQ7.width) == 0 && Float.compare(this.height, hISPj7KHQ7.height) == 0 && this.color == hISPj7KHQ7.color && Float.compare(this.rotation, hISPj7KHQ7.rotation) == 0 && Float.compare(this.scaleX, hISPj7KHQ7.scaleX) == 0 && C8255OooO0o0.OooO0o(this.shape, hISPj7KHQ7.shape) && this.alpha == hISPj7KHQ7.alpha;
    }

    public final float eyd3OXAZgV() {
        return this.scaleX;
    }

    public final int hashCode() {
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.scaleX, C0810OooO0o.HISPj7KHQ7(this.rotation, C0810OooO0o.Wja3o2vx62(this.color, C0810OooO0o.HISPj7KHQ7(this.height, C0810OooO0o.HISPj7KHQ7(this.width, C0810OooO0o.HISPj7KHQ7(this.y, Float.hashCode(this.x) * 31, 31), 31), 31), 31), 31), 31);
        return Integer.hashCode(this.alpha) + ((this.shape.hashCode() + HISPj7KHQ7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Particle(x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", shape=");
        sb.append(this.shape);
        sb.append(", alpha=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.alpha, ')');
    }
}
