package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.view.View;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0559OyIbF7L6XB {
    private int mBackgroundResId = -1;
    private C0565o00o0O mBackgroundTint;
    private final C0512OooO0oO mDrawableManager;
    private C0565o00o0O mInternalBackgroundTint;
    private C0565o00o0O mTmpInfo;
    private final View mView;

    public C0559OyIbF7L6XB(View view) {
        this.mView = view;
        this.mDrawableManager = C0512OooO0oO.OyIbF7L6XB();
    }

    public final void BsUTWEAMAI() {
        this.mBackgroundResId = -1;
        cWbN6pumKk((ColorStateList) null);
        HISPj7KHQ7();
    }

    public final void DxDJysLV5r(AttributeSet attributeSet, int i) {
        oo000o OooO0oO = oo000o.OooO0oO(this.mView.getContext(), attributeSet, R.styleable.ViewBackgroundHelper, i, 0);
        try {
            if (OooO0oO.OooO0Oo(R.styleable.ViewBackgroundHelper_android_background)) {
                this.mBackgroundResId = OooO0oO.OooO00o(R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList OooO0Oo = this.mDrawableManager.OooO0Oo(this.mBackgroundResId, this.mView.getContext());
                if (OooO0Oo != null) {
                    cWbN6pumKk(OooO0Oo);
                }
            }
            if (OooO0oO.OooO0Oo(R.styleable.ViewBackgroundHelper_backgroundTint)) {
                C0456R7N8DF4OVS.DxDJysLV5r(this.mView, OooO0oO.eyd3OXAZgV(R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (OooO0oO.OooO0Oo(R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                C0456R7N8DF4OVS.BsUTWEAMAI(this.mView, C0533Oooo00o.Wja3o2vx62(OooO0oO.SJowARcXwM(R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), (PorterDuff.Mode) null));
            }
            OooO0oO.OooO0oo();
        } catch (Throwable th) {
            OooO0oO.OooO0oo();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void HISPj7KHQ7() {
        Drawable background = this.mView.getBackground();
        if (background != null) {
            if (this.mInternalBackgroundTint != null) {
                if (this.mTmpInfo == null) {
                    this.mTmpInfo = new Object();
                }
                C0565o00o0O o00o0o = this.mTmpInfo;
                o00o0o.eyd3OXAZgV = null;
                o00o0o.HISPj7KHQ7 = false;
                o00o0o.DxDJysLV5r = null;
                o00o0o.Wja3o2vx62 = false;
                View view = this.mView;
                int i = C0456R7N8DF4OVS.HISPj7KHQ7;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    o00o0o.HISPj7KHQ7 = true;
                    o00o0o.eyd3OXAZgV = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = this.mView.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    o00o0o.Wja3o2vx62 = true;
                    o00o0o.DxDJysLV5r = backgroundTintMode;
                }
                if (o00o0o.HISPj7KHQ7 || o00o0o.Wja3o2vx62) {
                    C0512OooO0oO.OooOO0(background, o00o0o, this.mView.getDrawableState());
                    return;
                }
            }
            C0565o00o0O o00o0o2 = this.mBackgroundTint;
            if (o00o0o2 != null) {
                C0512OooO0oO.OooOO0(background, o00o0o2, this.mView.getDrawableState());
                return;
            }
            C0565o00o0O o00o0o3 = this.mInternalBackgroundTint;
            if (o00o0o3 != null) {
                C0512OooO0oO.OooOO0(background, o00o0o3, this.mView.getDrawableState());
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void OyIbF7L6XB(PorterDuff.Mode mode) {
        if (this.mBackgroundTint == null) {
            this.mBackgroundTint = new Object();
        }
        C0565o00o0O o00o0o = this.mBackgroundTint;
        o00o0o.DxDJysLV5r = mode;
        o00o0o.Wja3o2vx62 = true;
        HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(int i) {
        this.mBackgroundResId = i;
        C0512OooO0oO oooO0oO = this.mDrawableManager;
        cWbN6pumKk(oooO0oO != null ? oooO0oO.OooO0Oo(i, this.mView.getContext()) : null);
        HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void SJowARcXwM(ColorStateList colorStateList) {
        if (this.mBackgroundTint == null) {
            this.mBackgroundTint = new Object();
        }
        C0565o00o0O o00o0o = this.mBackgroundTint;
        o00o0o.eyd3OXAZgV = colorStateList;
        o00o0o.HISPj7KHQ7 = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        C0565o00o0O o00o0o = this.mBackgroundTint;
        if (o00o0o != null) {
            return o00o0o.eyd3OXAZgV;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public final void cWbN6pumKk(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.mInternalBackgroundTint == null) {
                this.mInternalBackgroundTint = new Object();
            }
            C0565o00o0O o00o0o = this.mInternalBackgroundTint;
            o00o0o.eyd3OXAZgV = colorStateList;
            o00o0o.HISPj7KHQ7 = true;
        } else {
            this.mInternalBackgroundTint = null;
        }
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        C0565o00o0O o00o0o = this.mBackgroundTint;
        if (o00o0o != null) {
            return o00o0o.DxDJysLV5r;
        }
        return null;
    }
}
