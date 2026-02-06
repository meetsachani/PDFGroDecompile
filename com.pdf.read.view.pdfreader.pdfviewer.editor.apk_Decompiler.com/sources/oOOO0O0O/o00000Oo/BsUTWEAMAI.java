package oOOO0O0O.o00000OO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class BsUTWEAMAI {
    private static final BsUTWEAMAI Zero;
    private BsUTWEAMAI _scaledRadiiRect;
    private final float bottom;
    private final long bottomLeftCornerRadius;
    private final long bottomRightCornerRadius;
    private final float left;
    private final float right;
    private final float top;
    private final long topLeftCornerRadius;
    private final long topRightCornerRadius;

    static {
        long HISPj7KHQ7 = HISPj7KHQ7.Zero;
        long HISPj7KHQ72 = C9591OooOO0o.HISPj7KHQ7(HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7), HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7));
        Zero = new BsUTWEAMAI(0.0f, 0.0f, 0.0f, 0.0f, HISPj7KHQ72, HISPj7KHQ72, HISPj7KHQ72, HISPj7KHQ72);
    }

    public BsUTWEAMAI(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.topLeftCornerRadius = j;
        this.topRightCornerRadius = j2;
        this.bottomRightCornerRadius = j3;
        this.bottomLeftCornerRadius = j4;
    }

    public final float BsUTWEAMAI() {
        return this.left;
    }

    public final float DxDJysLV5r() {
        return this.bottom - this.top;
    }

    public final float HISPj7KHQ7() {
        return this.bottom;
    }

    public final float OooO00o() {
        return this.right - this.left;
    }

    public final long OyIbF7L6XB() {
        return this.topRightCornerRadius;
    }

    public final float R7N8DF4OVS() {
        return this.right;
    }

    public final long SJowARcXwM() {
        return this.topLeftCornerRadius;
    }

    public final long Wja3o2vx62() {
        return this.bottomLeftCornerRadius;
    }

    public final float cWbN6pumKk() {
        return this.top;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return Float.valueOf(this.left).equals(Float.valueOf(bsUTWEAMAI.left)) && Float.valueOf(this.top).equals(Float.valueOf(bsUTWEAMAI.top)) && Float.valueOf(this.right).equals(Float.valueOf(bsUTWEAMAI.right)) && Float.valueOf(this.bottom).equals(Float.valueOf(bsUTWEAMAI.bottom)) && HISPj7KHQ7.Wja3o2vx62(this.topLeftCornerRadius, bsUTWEAMAI.topLeftCornerRadius) && HISPj7KHQ7.Wja3o2vx62(this.topRightCornerRadius, bsUTWEAMAI.topRightCornerRadius) && HISPj7KHQ7.Wja3o2vx62(this.bottomRightCornerRadius, bsUTWEAMAI.bottomRightCornerRadius) && HISPj7KHQ7.Wja3o2vx62(this.bottomLeftCornerRadius, bsUTWEAMAI.bottomLeftCornerRadius);
    }

    public final long eyd3OXAZgV() {
        return this.bottomRightCornerRadius;
    }

    public final int hashCode() {
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.bottom, C0810OooO0o.HISPj7KHQ7(this.right, C0810OooO0o.HISPj7KHQ7(this.top, Float.hashCode(this.left) * 31, 31), 31), 31);
        long j = this.topLeftCornerRadius;
        int i = HISPj7KHQ7.HISPj7KHQ7;
        return Long.hashCode(this.bottomLeftCornerRadius) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(HISPj7KHQ7, 31, j), 31, this.topRightCornerRadius), 31, this.bottomRightCornerRadius);
    }

    public final String toString() {
        long j = this.topLeftCornerRadius;
        long j2 = this.topRightCornerRadius;
        long j3 = this.bottomRightCornerRadius;
        long j4 = this.bottomLeftCornerRadius;
        String str = C6887OooO0oo.OoooOOo(this.left) + ", " + C6887OooO0oo.OoooOOo(this.top) + ", " + C6887OooO0oo.OoooOOo(this.right) + ", " + C6887OooO0oo.OoooOOo(this.bottom);
        if (!HISPj7KHQ7.Wja3o2vx62(j, j2) || !HISPj7KHQ7.Wja3o2vx62(j2, j3) || !HISPj7KHQ7.Wja3o2vx62(j3, j4)) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("RoundRect(rect=", str, ", topLeft=");
            OooOOO0.append(HISPj7KHQ7.BsUTWEAMAI(j));
            OooOOO0.append(", topRight=");
            OooOOO0.append(HISPj7KHQ7.BsUTWEAMAI(j2));
            OooOOO0.append(", bottomRight=");
            OooOOO0.append(HISPj7KHQ7.BsUTWEAMAI(j3));
            OooOOO0.append(", bottomLeft=");
            OooOOO0.append(HISPj7KHQ7.BsUTWEAMAI(j4));
            OooOOO0.append(')');
            return OooOOO0.toString();
        } else if (HISPj7KHQ7.eyd3OXAZgV(j) == HISPj7KHQ7.DxDJysLV5r(j)) {
            StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0("RoundRect(rect=", str, ", radius=");
            OooOOO02.append(C6887OooO0oo.OoooOOo(HISPj7KHQ7.eyd3OXAZgV(j)));
            OooOOO02.append(')');
            return OooOOO02.toString();
        } else {
            StringBuilder OooOOO03 = C2371HISPj7KHQ7.OooOOO0("RoundRect(rect=", str, ", x=");
            OooOOO03.append(C6887OooO0oo.OoooOOo(HISPj7KHQ7.eyd3OXAZgV(j)));
            OooOOO03.append(", y=");
            OooOOO03.append(C6887OooO0oo.OoooOOo(HISPj7KHQ7.DxDJysLV5r(j)));
            OooOOO03.append(')');
            return OooOOO03.toString();
        }
    }
}
