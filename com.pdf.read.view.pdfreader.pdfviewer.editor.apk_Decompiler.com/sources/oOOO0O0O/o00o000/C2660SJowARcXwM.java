package oOOO0O0O.o00o000;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: oOOO0O0O.o00o000.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C2660SJowARcXwM extends Drawable {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public C2660SJowARcXwM(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                Paint paint = new Paint();
                this.o0000OO = paint;
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                paint.setColor(-5592406);
                return;
            default:
                return;
        }
    }

    public void applyTheme(Resources.Theme theme) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.applyTheme(theme);
                    return;
                }
                return;
            default:
                super.applyTheme(theme);
                return;
        }
    }

    public void clearColorFilter() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.clearColorFilter();
                    return;
                } else {
                    super.clearColorFilter();
                    return;
                }
            default:
                super.clearColorFilter();
                return;
        }
    }

    public Drawable getCurrent() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getCurrent() : super.getCurrent();
            default:
                return super.getCurrent();
        }
    }

    public int getMinimumHeight() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getMinimumHeight() : super.getMinimumHeight();
            default:
                return super.getMinimumHeight();
        }
    }

    public int getMinimumWidth() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getMinimumWidth() : super.getMinimumWidth();
            default:
                return super.getMinimumWidth();
        }
    }

    public int getOpacity() {
        return -3;
    }

    public boolean getPadding(Rect rect) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
            default:
                return super.getPadding(rect);
        }
    }

    public int[] getState() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getState() : super.getState();
            default:
                return super.getState();
        }
    }

    public Region getTransparentRegion() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.getTransparentRegion() : super.getTransparentRegion();
            default:
                return super.getTransparentRegion();
        }
    }

    public void jumpToCurrentState() {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.jumpToCurrentState();
                    return;
                }
                return;
            default:
                super.jumpToCurrentState();
                return;
        }
    }

    public boolean onLevelChange(int i) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.setLevel(i) : super.onLevelChange(i);
            default:
                return super.onLevelChange(i);
        }
    }

    public void setAlpha(int i) {
        ((Paint) this.o0000OO).setAlpha(i);
    }

    public void setChangingConfigurations(int i) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.setChangingConfigurations(i);
                    return;
                } else {
                    super.setChangingConfigurations(i);
                    return;
                }
            default:
                super.setChangingConfigurations(i);
                return;
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        ((Paint) this.o0000OO).setColorFilter(colorFilter);
    }

    public void setFilterBitmap(boolean z) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.setFilterBitmap(z);
                    return;
                }
                return;
            default:
                super.setFilterBitmap(z);
                return;
        }
    }

    public void setHotspot(float f, float f2) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.setHotspot(f, f2);
                    return;
                }
                return;
            default:
                super.setHotspot(f, f2);
                return;
        }
    }

    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.setHotspotBounds(i, i2, i3, i4);
                    return;
                }
                return;
            default:
                super.setHotspotBounds(i, i2, i3, i4);
                return;
        }
    }

    public boolean setState(int[] iArr) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                return drawable != null ? drawable.setState(iArr) : super.setState(iArr);
            default:
                return super.setState(iArr);
        }
    }

    public void setColorFilter(int i, PorterDuff.Mode mode) {
        switch (this.o0000OO0) {
            case 0:
                Drawable drawable = (Drawable) this.o0000OO;
                if (drawable != null) {
                    drawable.setColorFilter(i, mode);
                    return;
                } else {
                    super.setColorFilter(i, mode);
                    return;
                }
            default:
                super.setColorFilter(i, mode);
                return;
        }
    }
}
