package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: oOOO0O0O.OooOooo.OooOO0O  reason: case insensitive filesystem */
public class C0515OooOO0O extends ImageView {
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private final C0514OooOO0 mImageHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0515OooOO0O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o00Ooo.HISPj7KHQ7(context);
        C0559OyIbF7L6XB oyIbF7L6XB = new C0559OyIbF7L6XB(this);
        this.mBackgroundTintHelper = oyIbF7L6XB;
        oyIbF7L6XB.DxDJysLV5r(attributeSet, i);
        C0514OooOO0 oooOO0 = new C0514OooOO0(this);
        this.mImageHelper = oooOO0;
        oooOO0.BsUTWEAMAI(attributeSet, i);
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
        C0514OooOO0 oooOO0 = this.mImageHelper;
        if (oooOO0 != null) {
            oooOO0.R7N8DF4OVS(i);
        }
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
