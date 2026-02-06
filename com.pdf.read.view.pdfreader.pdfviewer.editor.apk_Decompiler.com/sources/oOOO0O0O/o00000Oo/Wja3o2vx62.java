package oOOO0O0O.o00000OO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;

public final class Wja3o2vx62 {
    private float bottom = 0.0f;
    private float left = 0.0f;
    private float right = 0.0f;
    private float top = 0.0f;

    public final void BsUTWEAMAI(float f, float f2, float f3, float f4) {
        this.left = Math.max(f, this.left);
        this.top = Math.max(f2, this.top);
        this.right = Math.min(f3, this.right);
        this.bottom = Math.min(f4, this.bottom);
    }

    public final float DxDJysLV5r() {
        return this.top;
    }

    public final float HISPj7KHQ7() {
        return this.bottom;
    }

    public final void OooO00o(float f) {
        this.right = f;
    }

    public final void OooO0O0(float f) {
        this.top = f;
    }

    public final void OyIbF7L6XB(float f) {
        this.left = f;
    }

    public final boolean R7N8DF4OVS() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public final void SJowARcXwM(float f) {
        this.bottom = f;
    }

    public final float Wja3o2vx62() {
        return this.left;
    }

    public final void cWbN6pumKk() {
        this.left = 0.0f;
        this.top = 0.0f;
        this.right = 0.0f;
        this.bottom = 0.0f;
    }

    public final float eyd3OXAZgV() {
        return this.right;
    }

    public final String toString() {
        return "MutableRect(" + C6887OooO0oo.OoooOOo(this.left) + ", " + C6887OooO0oo.OoooOOo(this.top) + ", " + C6887OooO0oo.OoooOOo(this.right) + ", " + C6887OooO0oo.OoooOOo(this.bottom) + ')';
    }
}
