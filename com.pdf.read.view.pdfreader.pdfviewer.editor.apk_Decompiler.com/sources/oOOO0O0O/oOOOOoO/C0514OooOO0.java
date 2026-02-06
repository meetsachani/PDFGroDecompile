package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.widget.ImageView;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.OooOooo.OooOO0  reason: case insensitive filesystem */
public final class C0514OooOO0 {
    private C0565o00o0O mImageTint;
    private C0565o00o0O mInternalImageTint;
    private C0565o00o0O mTmpInfo;
    private final ImageView mView;

    public C0514OooOO0(ImageView imageView) {
        this.mView = imageView;
    }

    public final void BsUTWEAMAI(AttributeSet attributeSet, int i) {
        int OooO00o;
        oo000o OooO0oO = oo000o.OooO0oO(this.mView.getContext(), attributeSet, R.styleable.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.mView.getDrawable();
            if (!(drawable != null || (OooO00o = OooO0oO.OooO00o(R.styleable.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = C0460HISPj7KHQ7.Wja3o2vx62(this.mView.getContext(), OooO00o)) == null)) {
                this.mView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                int i2 = C0533Oooo00o.HISPj7KHQ7;
            }
            if (OooO0oO.OooO0Oo(R.styleable.AppCompatImageView_tint)) {
                C8253OooO0Oo.Oooo00o(this.mView, OooO0oO.eyd3OXAZgV(R.styleable.AppCompatImageView_tint));
            }
            if (OooO0oO.OooO0Oo(R.styleable.AppCompatImageView_tintMode)) {
                C8253OooO0Oo.Oooo0(this.mView, C0533Oooo00o.Wja3o2vx62(OooO0oO.SJowARcXwM(R.styleable.AppCompatImageView_tintMode, -1), (PorterDuff.Mode) null));
            }
            OooO0oO.OooO0oo();
        } catch (Throwable th) {
            OooO0oO.OooO0oo();
            throw th;
        }
    }

    public final boolean DxDJysLV5r() {
        return !(this.mView.getBackground() instanceof RippleDrawable);
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void HISPj7KHQ7() {
        Drawable drawable = this.mView.getDrawable();
        if (drawable != null) {
            int i = C0533Oooo00o.HISPj7KHQ7;
        }
        if (drawable != null) {
            if (this.mInternalImageTint != null) {
                if (this.mTmpInfo == null) {
                    this.mTmpInfo = new Object();
                }
                C0565o00o0O o00o0o = this.mTmpInfo;
                o00o0o.eyd3OXAZgV = null;
                o00o0o.HISPj7KHQ7 = false;
                o00o0o.DxDJysLV5r = null;
                o00o0o.Wja3o2vx62 = false;
                ColorStateList imageTintList = this.mView.getImageTintList();
                if (imageTintList != null) {
                    o00o0o.HISPj7KHQ7 = true;
                    o00o0o.eyd3OXAZgV = imageTintList;
                }
                PorterDuff.Mode imageTintMode = this.mView.getImageTintMode();
                if (imageTintMode != null) {
                    o00o0o.Wja3o2vx62 = true;
                    o00o0o.DxDJysLV5r = imageTintMode;
                }
                if (o00o0o.HISPj7KHQ7 || o00o0o.Wja3o2vx62) {
                    C0512OooO0oO.OooOO0(drawable, o00o0o, this.mView.getDrawableState());
                    return;
                }
            }
            C0565o00o0O o00o0o2 = this.mImageTint;
            if (o00o0o2 != null) {
                C0512OooO0oO.OooOO0(drawable, o00o0o2, this.mView.getDrawableState());
                return;
            }
            C0565o00o0O o00o0o3 = this.mInternalImageTint;
            if (o00o0o3 != null) {
                C0512OooO0oO.OooOO0(drawable, o00o0o3, this.mView.getDrawableState());
            }
        }
    }

    public final void R7N8DF4OVS(int i) {
        if (i != 0) {
            Drawable Wja3o2vx62 = C0460HISPj7KHQ7.Wja3o2vx62(this.mView.getContext(), i);
            if (Wja3o2vx62 != null) {
                int i2 = C0533Oooo00o.HISPj7KHQ7;
            }
            this.mView.setImageDrawable(Wja3o2vx62);
        } else {
            this.mView.setImageDrawable((Drawable) null);
        }
        HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void SJowARcXwM(PorterDuff.Mode mode) {
        if (this.mImageTint == null) {
            this.mImageTint = new Object();
        }
        C0565o00o0O o00o0o = this.mImageTint;
        o00o0o.DxDJysLV5r = mode;
        o00o0o.Wja3o2vx62 = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        C0565o00o0O o00o0o = this.mImageTint;
        if (o00o0o != null) {
            return o00o0o.eyd3OXAZgV;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void cWbN6pumKk(ColorStateList colorStateList) {
        if (this.mImageTint == null) {
            this.mImageTint = new Object();
        }
        C0565o00o0O o00o0o = this.mImageTint;
        o00o0o.eyd3OXAZgV = colorStateList;
        o00o0o.HISPj7KHQ7 = true;
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        C0565o00o0O o00o0o = this.mImageTint;
        if (o00o0o != null) {
            return o00o0o.DxDJysLV5r;
        }
        return null;
    }
}
