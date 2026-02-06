package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import oOOO0O0O.OoooO0.C0663OooO;
import oOOO0O0O.OoooO0.C0684OooOo00;
import oOOO0O0O.OoooO0.o00000O;
import oOOO0O0O.OoooO0.o00000OO;

public class AppCompatImageView extends ImageView {
    private final C0663OooO mBackgroundTintHelper;
    private boolean mHasLevel;
    private final C0684OooOo00 mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
        }
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.Wja3o2vx62();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            return oooOo00.eyd3OXAZgV();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            return oooOo00.DxDJysLV5r();
        }
        return null;
    }

    public boolean hasOverlappingRendering() {
        return this.mImageHelper.BsUTWEAMAI() && super.hasOverlappingRendering();
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.R7N8DF4OVS(i);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.Wja3o2vx62();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (!(oooOo00 == null || drawable == null || this.mHasLevel)) {
            oooOo00.cWbN6pumKk(drawable);
        }
        super.setImageDrawable(drawable);
        C0684OooOo00 oooOo002 = this.mImageHelper;
        if (oooOo002 != null) {
            oooOo002.Wja3o2vx62();
            if (!this.mHasLevel) {
                this.mImageHelper.HISPj7KHQ7();
            }
        }
    }

    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.mHasLevel = true;
    }

    public void setImageResource(int i) {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.SJowARcXwM(i);
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.Wja3o2vx62();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.OyIbF7L6XB(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.OyIbF7L6XB(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0684OooOo00 oooOo00 = this.mImageHelper;
        if (oooOo00 != null) {
            oooOo00.OooO00o(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o00000OO.HISPj7KHQ7(context);
        this.mHasLevel = false;
        o00000O.HISPj7KHQ7(this, getContext());
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, i);
        C0684OooOo00 oooOo00 = new C0684OooOo00(this);
        this.mImageHelper = oooOo00;
        oooOo00.R7N8DF4OVS(attributeSet, i);
    }
}
