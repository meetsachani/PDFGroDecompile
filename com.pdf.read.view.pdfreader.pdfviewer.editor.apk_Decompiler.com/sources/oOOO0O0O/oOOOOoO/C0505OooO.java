package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageButton;

/* renamed from: oOOO0O0O.OooOooo.OooO  reason: case insensitive filesystem */
public final class C0505OooO extends ImageButton {
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private final C0514OooOO0 mImageHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0505OooO(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.imageButtonStyle
            oOOO0O0O.OooOooo.o00Ooo.HISPj7KHQ7(r2)
            r1.<init>(r2, r3, r0)
            oOOO0O0O.OooOooo.OyIbF7L6XB r2 = new oOOO0O0O.OooOooo.OyIbF7L6XB
            r2.<init>(r1)
            r1.mBackgroundTintHelper = r2
            r2.DxDJysLV5r(r3, r0)
            oOOO0O0O.OooOooo.OooOO0 r2 = new oOOO0O0O.OooOooo.OooOO0
            r2.<init>(r1)
            r1.mImageHelper = r2
            r2.BsUTWEAMAI(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0505OooO.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.HISPj7KHQ7();
        }
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.HISPj7KHQ7();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            return oooOO0.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            return oooOO0.eyd3OXAZgV();
        }
        return null;
    }

    public final boolean hasOverlappingRendering() {
        return this.mImageHelper.DxDJysLV5r() && super.hasOverlappingRendering();
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.R7N8DF4OVS(i);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.HISPj7KHQ7();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.HISPj7KHQ7();
        }
    }

    public void setImageResource(int i) {
        this.mImageHelper.R7N8DF4OVS(i);
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.HISPj7KHQ7();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.OyIbF7L6XB(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.cWbN6pumKk(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.SJowARcXwM(mode);
        }
    }
}
