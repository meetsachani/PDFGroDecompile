package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.OoooO0.OooOo00  reason: case insensitive filesystem */
public final class C0684OooOo00 {
    private C0729o00000Oo mImageTint;
    private C0729o00000Oo mInternalImageTint;
    private int mLevel = 0;
    private C0729o00000Oo mTmpInfo;
    private final ImageView mView;

    public C0684OooOo00(ImageView imageView) {
        this.mView = imageView;
    }

    public final boolean BsUTWEAMAI() {
        return !(this.mView.getBackground() instanceof RippleDrawable);
    }

    public final PorterDuff.Mode DxDJysLV5r() {
        C0729o00000Oo o00000oo = this.mImageTint;
        if (o00000oo != null) {
            return o00000oo.Wja3o2vx62;
        }
        return null;
    }

    public final void HISPj7KHQ7() {
        if (this.mView.getDrawable() != null) {
            this.mView.getDrawable().setLevel(this.mLevel);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void OooO00o(PorterDuff.Mode mode) {
        if (this.mImageTint == null) {
            this.mImageTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mImageTint;
        o00000oo.Wja3o2vx62 = mode;
        o00000oo.eyd3OXAZgV = true;
        Wja3o2vx62();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void OyIbF7L6XB(ColorStateList colorStateList) {
        if (this.mImageTint == null) {
            this.mImageTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mImageTint;
        o00000oo.HISPj7KHQ7 = colorStateList;
        o00000oo.DxDJysLV5r = true;
        Wja3o2vx62();
    }

    public final void R7N8DF4OVS(AttributeSet attributeSet, int i) {
        int OooO0o0;
        Context context = this.mView.getContext();
        int[] iArr = C0615HISPj7KHQ7.R7N8DF4OVS;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.mView;
        C1550OoooOo0.OooO0Oo(imageView, imageView.getContext(), iArr, attributeSet, OooOO0O.OooO(), i);
        try {
            Drawable drawable = this.mView.getDrawable();
            if (!(drawable != null || (OooO0o0 = OooOO0O.OooO0o0(1, -1)) == -1 || (drawable = Wja3o2vx62.OooOoo0(this.mView.getContext(), OooO0o0)) == null)) {
                this.mView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0713Ooooo00.HISPj7KHQ7(drawable);
            }
            if (OooOO0O.OooOO0(2)) {
                this.mView.setImageTintList(OooOO0O.eyd3OXAZgV(2));
            }
            if (OooOO0O.OooOO0(3)) {
                this.mView.setImageTintMode(C0713Ooooo00.eyd3OXAZgV(OooOO0O.OooO0O0(3, -1), (PorterDuff.Mode) null));
            }
            OooOO0O.OooOOO0();
        } catch (Throwable th) {
            OooOO0O.OooOOO0();
            throw th;
        }
    }

    public final void SJowARcXwM(int i) {
        if (i != 0) {
            Drawable OooOoo0 = Wja3o2vx62.OooOoo0(this.mView.getContext(), i);
            if (OooOoo0 != null) {
                C0713Ooooo00.HISPj7KHQ7(OooOoo0);
            }
            this.mView.setImageDrawable(OooOoo0);
        } else {
            this.mView.setImageDrawable((Drawable) null);
        }
        Wja3o2vx62();
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void Wja3o2vx62() {
        Drawable drawable = this.mView.getDrawable();
        if (drawable != null) {
            C0713Ooooo00.HISPj7KHQ7(drawable);
        }
        if (drawable != null) {
            if (this.mInternalImageTint != null) {
                if (this.mTmpInfo == null) {
                    this.mTmpInfo = new Object();
                }
                C0729o00000Oo o00000oo = this.mTmpInfo;
                o00000oo.HISPj7KHQ7 = null;
                o00000oo.DxDJysLV5r = false;
                o00000oo.Wja3o2vx62 = null;
                o00000oo.eyd3OXAZgV = false;
                ColorStateList imageTintList = this.mView.getImageTintList();
                if (imageTintList != null) {
                    o00000oo.DxDJysLV5r = true;
                    o00000oo.HISPj7KHQ7 = imageTintList;
                }
                PorterDuff.Mode imageTintMode = this.mView.getImageTintMode();
                if (imageTintMode != null) {
                    o00000oo.eyd3OXAZgV = true;
                    o00000oo.Wja3o2vx62 = imageTintMode;
                }
                if (o00000oo.DxDJysLV5r || o00000oo.eyd3OXAZgV) {
                    int[] drawableState = this.mView.getDrawableState();
                    int i = C0677OooOOOO.HISPj7KHQ7;
                    o0O0O00.OooO0Oo(drawable, o00000oo, drawableState);
                    return;
                }
            }
            C0729o00000Oo o00000oo2 = this.mImageTint;
            if (o00000oo2 != null) {
                int[] drawableState2 = this.mView.getDrawableState();
                int i2 = C0677OooOOOO.HISPj7KHQ7;
                o0O0O00.OooO0Oo(drawable, o00000oo2, drawableState2);
                return;
            }
            C0729o00000Oo o00000oo3 = this.mInternalImageTint;
            if (o00000oo3 != null) {
                int[] drawableState3 = this.mView.getDrawableState();
                int i3 = C0677OooOOOO.HISPj7KHQ7;
                o0O0O00.OooO0Oo(drawable, o00000oo3, drawableState3);
            }
        }
    }

    public final void cWbN6pumKk(Drawable drawable) {
        this.mLevel = drawable.getLevel();
    }

    public final ColorStateList eyd3OXAZgV() {
        C0729o00000Oo o00000oo = this.mImageTint;
        if (o00000oo != null) {
            return o00000oo.HISPj7KHQ7;
        }
        return null;
    }
}
