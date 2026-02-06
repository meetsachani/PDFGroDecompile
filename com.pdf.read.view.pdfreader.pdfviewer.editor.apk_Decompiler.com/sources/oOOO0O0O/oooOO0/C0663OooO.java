package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.OoooO0.OooO  reason: case insensitive filesystem */
public final class C0663OooO {
    private int mBackgroundResId = -1;
    private C0729o00000Oo mBackgroundTint;
    private final C0677OooOOOO mDrawableManager;
    private C0729o00000Oo mInternalBackgroundTint;
    private C0729o00000Oo mTmpInfo;
    private final View mView;

    public C0663OooO(View view) {
        this.mView = view;
        this.mDrawableManager = C0677OooOOOO.Wja3o2vx62();
    }

    public final void BsUTWEAMAI() {
        this.mBackgroundResId = -1;
        cWbN6pumKk((ColorStateList) null);
        HISPj7KHQ7();
    }

    public final void DxDJysLV5r(AttributeSet attributeSet, int i) {
        Context context = this.mView.getContext();
        int[] iArr = C0615HISPj7KHQ7.OooOOo0;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, iArr, i, 0);
        View view = this.mView;
        C1550OoooOo0.OooO0Oo(view, view.getContext(), iArr, attributeSet, OooOO0O.OooO(), i);
        try {
            if (OooOO0O.OooOO0(0)) {
                this.mBackgroundResId = OooOO0O.OooO0o0(0, -1);
                ColorStateList R7N8DF4OVS = this.mDrawableManager.R7N8DF4OVS(this.mBackgroundResId, this.mView.getContext());
                if (R7N8DF4OVS != null) {
                    cWbN6pumKk(R7N8DF4OVS);
                }
            }
            if (OooOO0O.OooOO0(1)) {
                C1545OoooO00.OooO00o(this.mView, OooOO0O.eyd3OXAZgV(1));
            }
            if (OooOO0O.OooOO0(2)) {
                C1545OoooO00.OooO0O0(this.mView, C0713Ooooo00.eyd3OXAZgV(OooOO0O.OooO0O0(2, -1), (PorterDuff.Mode) null));
            }
            OooOO0O.OooOOO0();
        } catch (Throwable th) {
            OooOO0O.OooOOO0();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void HISPj7KHQ7() {
        Drawable background = this.mView.getBackground();
        if (background != null) {
            if (this.mInternalBackgroundTint != null) {
                if (this.mTmpInfo == null) {
                    this.mTmpInfo = new Object();
                }
                C0729o00000Oo o00000oo = this.mTmpInfo;
                o00000oo.HISPj7KHQ7 = null;
                o00000oo.DxDJysLV5r = false;
                o00000oo.Wja3o2vx62 = null;
                o00000oo.eyd3OXAZgV = false;
                View view = this.mView;
                int i = C1550OoooOo0.HISPj7KHQ7;
                ColorStateList eyd3OXAZgV = C1545OoooO00.eyd3OXAZgV(view);
                if (eyd3OXAZgV != null) {
                    o00000oo.DxDJysLV5r = true;
                    o00000oo.HISPj7KHQ7 = eyd3OXAZgV;
                }
                PorterDuff.Mode DxDJysLV5r = C1545OoooO00.DxDJysLV5r(this.mView);
                if (DxDJysLV5r != null) {
                    o00000oo.eyd3OXAZgV = true;
                    o00000oo.Wja3o2vx62 = DxDJysLV5r;
                }
                if (o00000oo.DxDJysLV5r || o00000oo.eyd3OXAZgV) {
                    int[] drawableState = this.mView.getDrawableState();
                    int i2 = C0677OooOOOO.HISPj7KHQ7;
                    o0O0O00.OooO0Oo(background, o00000oo, drawableState);
                    return;
                }
            }
            C0729o00000Oo o00000oo2 = this.mBackgroundTint;
            if (o00000oo2 != null) {
                int[] drawableState2 = this.mView.getDrawableState();
                int i3 = C0677OooOOOO.HISPj7KHQ7;
                o0O0O00.OooO0Oo(background, o00000oo2, drawableState2);
                return;
            }
            C0729o00000Oo o00000oo3 = this.mInternalBackgroundTint;
            if (o00000oo3 != null) {
                int[] drawableState3 = this.mView.getDrawableState();
                int i4 = C0677OooOOOO.HISPj7KHQ7;
                o0O0O00.OooO0Oo(background, o00000oo3, drawableState3);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void OyIbF7L6XB(PorterDuff.Mode mode) {
        if (this.mBackgroundTint == null) {
            this.mBackgroundTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mBackgroundTint;
        o00000oo.Wja3o2vx62 = mode;
        o00000oo.eyd3OXAZgV = true;
        HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(int i) {
        this.mBackgroundResId = i;
        C0677OooOOOO oooOOOO = this.mDrawableManager;
        cWbN6pumKk(oooOOOO != null ? oooOOOO.R7N8DF4OVS(i, this.mView.getContext()) : null);
        HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void SJowARcXwM(ColorStateList colorStateList) {
        if (this.mBackgroundTint == null) {
            this.mBackgroundTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mBackgroundTint;
        o00000oo.HISPj7KHQ7 = colorStateList;
        o00000oo.DxDJysLV5r = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        C0729o00000Oo o00000oo = this.mBackgroundTint;
        if (o00000oo != null) {
            return o00000oo.HISPj7KHQ7;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void cWbN6pumKk(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.mInternalBackgroundTint == null) {
                this.mInternalBackgroundTint = new Object();
            }
            C0729o00000Oo o00000oo = this.mInternalBackgroundTint;
            o00000oo.HISPj7KHQ7 = colorStateList;
            o00000oo.DxDJysLV5r = true;
        } else {
            this.mInternalBackgroundTint = null;
        }
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        C0729o00000Oo o00000oo = this.mBackgroundTint;
        if (o00000oo != null) {
            return o00000oo.Wja3o2vx62;
        }
        return null;
    }
}
