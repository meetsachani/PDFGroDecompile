package oOOO0O0O.OoooO0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* renamed from: oOOO0O0O.OoooO0.OooOOO0  reason: case insensitive filesystem */
public final class C0676OooOOO0 {
    private ColorStateList mButtonTintList = null;
    private PorterDuff.Mode mButtonTintMode = null;
    private boolean mHasButtonTint = false;
    private boolean mHasButtonTintMode = false;
    private boolean mSkipNextApply;
    private final CompoundButton mView;

    public C0676OooOOO0(CompoundButton compoundButton) {
        this.mView = compoundButton;
    }

    public final void BsUTWEAMAI() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        HISPj7KHQ7();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|(2:6|7)|9|10|(1:14)|15|(1:17)|18|(1:20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            android.widget.CompoundButton r0 = r8.mView
            android.content.Context r0 = r0.getContext()
            int[] r3 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooO0Oo
            r7 = 0
            oOOO0O0O.OoooO0.o0000Ooo r0 = oOOO0O0O.OoooO0.C0734o0000Ooo.OooOO0O(r0, r9, r3, r10, r7)
            android.widget.CompoundButton r1 = r8.mView
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.OooO()
            r4 = r9
            r6 = r10
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0Oo(r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r10 = r0.OooOO0(r9)     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0039
            int r9 = r0.OooO0o0(r9, r7)     // Catch:{ all -> 0x0037 }
            if (r9 == 0) goto L_0x0039
            android.widget.CompoundButton r10 = r8.mView     // Catch:{ NotFoundException -> 0x0039 }
            android.content.Context r1 = r10.getContext()     // Catch:{ NotFoundException -> 0x0039 }
            android.graphics.drawable.Drawable r9 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r1, r9)     // Catch:{ NotFoundException -> 0x0039 }
            r10.setButtonDrawable(r9)     // Catch:{ NotFoundException -> 0x0039 }
            goto L_0x0052
        L_0x0037:
            r9 = move-exception
            goto L_0x007c
        L_0x0039:
            boolean r9 = r0.OooOO0(r7)     // Catch:{ all -> 0x0037 }
            if (r9 == 0) goto L_0x0052
            int r9 = r0.OooO0o0(r7, r7)     // Catch:{ all -> 0x0037 }
            if (r9 == 0) goto L_0x0052
            android.widget.CompoundButton r10 = r8.mView     // Catch:{ all -> 0x0037 }
            android.content.Context r1 = r10.getContext()     // Catch:{ all -> 0x0037 }
            android.graphics.drawable.Drawable r9 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r1, r9)     // Catch:{ all -> 0x0037 }
            r10.setButtonDrawable(r9)     // Catch:{ all -> 0x0037 }
        L_0x0052:
            r9 = 2
            boolean r10 = r0.OooOO0(r9)     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0062
            android.widget.CompoundButton r10 = r8.mView     // Catch:{ all -> 0x0037 }
            android.content.res.ColorStateList r9 = r0.eyd3OXAZgV(r9)     // Catch:{ all -> 0x0037 }
            r10.setButtonTintList(r9)     // Catch:{ all -> 0x0037 }
        L_0x0062:
            r9 = 3
            boolean r10 = r0.OooOO0(r9)     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0078
            android.widget.CompoundButton r10 = r8.mView     // Catch:{ all -> 0x0037 }
            r1 = -1
            int r9 = r0.OooO0O0(r9, r1)     // Catch:{ all -> 0x0037 }
            r1 = 0
            android.graphics.PorterDuff$Mode r9 = oOOO0O0O.OoooO0.C0713Ooooo00.eyd3OXAZgV(r9, r1)     // Catch:{ all -> 0x0037 }
            r10.setButtonTintMode(r9)     // Catch:{ all -> 0x0037 }
        L_0x0078:
            r0.OooOOO0()
            return
        L_0x007c:
            r0.OooOOO0()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0676OooOOO0.DxDJysLV5r(android.util.AttributeSet, int):void");
    }

    public final void HISPj7KHQ7() {
        Drawable buttonDrawable = this.mView.getButtonDrawable();
        if (buttonDrawable == null) {
            return;
        }
        if (this.mHasButtonTint || this.mHasButtonTintMode) {
            Drawable mutate = buttonDrawable.mutate();
            if (this.mHasButtonTint) {
                mutate.setTintList(this.mButtonTintList);
            }
            if (this.mHasButtonTintMode) {
                mutate.setTintMode(this.mButtonTintMode);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.mView.getDrawableState());
            }
            this.mView.setButtonDrawable(mutate);
        }
    }

    public final void R7N8DF4OVS(ColorStateList colorStateList) {
        this.mButtonTintList = colorStateList;
        this.mHasButtonTint = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        return this.mButtonTintList;
    }

    public final void cWbN6pumKk(PorterDuff.Mode mode) {
        this.mButtonTintMode = mode;
        this.mHasButtonTintMode = true;
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        return this.mButtonTintMode;
    }
}
