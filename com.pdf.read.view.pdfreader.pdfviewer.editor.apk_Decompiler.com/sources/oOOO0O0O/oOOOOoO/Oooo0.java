package oOOO0O0O.OooOooo;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import oOOO0O0O.OooOoOO.C0478HISPj7KHQ7;

public final class Oooo0 extends C0478HISPj7KHQ7 {
    private boolean mEnabled = true;

    public Oooo0(Drawable drawable) {
        super(drawable);
    }

    public final void Wja3o2vx62(boolean z) {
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
