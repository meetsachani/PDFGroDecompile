package oOOO0O0O.o00oOo0O;

import android.graphics.drawable.Drawable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3132DxDJysLV5r extends C3134OooO00o {
    private final Drawable drawable;
    private final C3139OyIbF7L6XB request;
    private final Throwable throwable;

    public C3132DxDJysLV5r(Drawable drawable2, C3139OyIbF7L6XB oyIbF7L6XB, Throwable th) {
        this.drawable = drawable2;
        this.request = oyIbF7L6XB;
        this.throwable = th;
    }

    public final Drawable HISPj7KHQ7() {
        return this.drawable;
    }

    public final C3139OyIbF7L6XB Wja3o2vx62() {
        return this.request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3132DxDJysLV5r) {
            C3132DxDJysLV5r dxDJysLV5r = (C3132DxDJysLV5r) obj;
            return C8255OooO0o0.OooO0o(this.drawable, dxDJysLV5r.drawable) && C8255OooO0o0.OooO0o(this.request, dxDJysLV5r.request) && C8255OooO0o0.OooO0o(this.throwable, dxDJysLV5r.throwable);
        }
    }

    public final Throwable eyd3OXAZgV() {
        return this.throwable;
    }

    public final int hashCode() {
        Drawable drawable2 = this.drawable;
        int hashCode = drawable2 != null ? drawable2.hashCode() : 0;
        return this.throwable.hashCode() + ((this.request.hashCode() + (hashCode * 31)) * 31);
    }
}
