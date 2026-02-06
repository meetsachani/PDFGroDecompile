package oOOO0O0O.o00oOO;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3072BsUTWEAMAI {
    private final Drawable drawable;
    private final boolean isSampled;

    public C3072BsUTWEAMAI(BitmapDrawable bitmapDrawable, boolean z) {
        this.drawable = bitmapDrawable;
        this.isSampled = z;
    }

    public final Drawable HISPj7KHQ7() {
        return this.drawable;
    }

    public final boolean Wja3o2vx62() {
        return this.isSampled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3072BsUTWEAMAI) {
            C3072BsUTWEAMAI bsUTWEAMAI = (C3072BsUTWEAMAI) obj;
            return C8255OooO0o0.OooO0o(this.drawable, bsUTWEAMAI.drawable) && this.isSampled == bsUTWEAMAI.isSampled;
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSampled) + (this.drawable.hashCode() * 31);
    }
}
