package oOOO0O0O.OoooO0;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import oOOO0O0O.Oooo0oO.C0652HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooO0.OooooOo  reason: case insensitive filesystem */
public final class C0717OooooOo extends C0652HISPj7KHQ7 {
    private boolean mEnabled = true;

    public C0717OooooOo(Drawable drawable) {
        super(drawable);
    }

    public final void HISPj7KHQ7(boolean z) {
        this.mEnabled = z;
    }

    public final void draw(Canvas canvas) {
        if (this.mEnabled) {
            super.draw(canvas);
        }
    }

    public final void setHotspot(float f, float f2) {
        if (this.mEnabled) {
            super.setHotspot(f, f2);
        }
    }

    public final void setHotspotBounds(int i, int i2, int i3, int i4) {
        if (this.mEnabled) {
            super.setHotspotBounds(i, i2, i3, i4);
        }
    }

    public final boolean setState(int[] iArr) {
        if (this.mEnabled) {
            return super.setState(iArr);
        }
        return false;
    }

    public final boolean setVisible(boolean z, boolean z2) {
        if (this.mEnabled) {
            return super.setVisible(z, z2);
        }
        return false;
    }
}
