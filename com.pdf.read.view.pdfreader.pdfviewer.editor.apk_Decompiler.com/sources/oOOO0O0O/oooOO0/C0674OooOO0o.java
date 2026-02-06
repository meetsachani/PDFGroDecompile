package oOOO0O0O.OoooO0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* renamed from: oOOO0O0O.OoooO0.OooOO0o  reason: case insensitive filesystem */
public final class C0674OooOO0o {
    private ColorStateList mCheckMarkTintList = null;
    private PorterDuff.Mode mCheckMarkTintMode = null;
    private boolean mHasCheckMarkTint = false;
    private boolean mHasCheckMarkTintMode = false;
    private boolean mSkipNextApply;
    private final CheckedTextView mView;

    public C0674OooOO0o(CheckedTextView checkedTextView) {
        this.mView = checkedTextView;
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
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x003b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(android.util.AttributeSet r9) {
        /*
            r8 = this;
            android.widget.CheckedTextView r0 = r8.mView
            android.content.Context r0 = r0.getContext()
            int[] r3 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooO0OO
            r6 = 2130968824(0x7f0400f8, float:1.7546313E38)
            r7 = 0
            oOOO0O0O.OoooO0.o0000Ooo r0 = oOOO0O0O.OoooO0.C0734o0000Ooo.OooOO0O(r0, r9, r3, r6, r7)
            android.widget.CheckedTextView r1 = r8.mView
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.OooO()
            r4 = r9
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0Oo(r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r1 = r0.OooOO0(r9)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x003b
            int r9 = r0.OooO0o0(r9, r7)     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x003b
            android.widget.CheckedTextView r1 = r8.mView     // Catch:{ NotFoundException -> 0x003b }
            android.content.Context r2 = r1.getContext()     // Catch:{ NotFoundException -> 0x003b }
            android.graphics.drawable.Drawable r9 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r2, r9)     // Catch:{ NotFoundException -> 0x003b }
            r1.setCheckMarkDrawable(r9)     // Catch:{ NotFoundException -> 0x003b }
            goto L_0x0054
        L_0x0039:
            r9 = move-exception
            goto L_0x007e
        L_0x003b:
            boolean r9 = r0.OooOO0(r7)     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x0054
            int r9 = r0.OooO0o0(r7, r7)     // Catch:{ all -> 0x0039 }
            if (r9 == 0) goto L_0x0054
            android.widget.CheckedTextView r1 = r8.mView     // Catch:{ all -> 0x0039 }
            android.content.Context r2 = r1.getContext()     // Catch:{ all -> 0x0039 }
            android.graphics.drawable.Drawable r9 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r2, r9)     // Catch:{ all -> 0x0039 }
            r1.setCheckMarkDrawable(r9)     // Catch:{ all -> 0x0039 }
        L_0x0054:
            r9 = 2
            boolean r1 = r0.OooOO0(r9)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0064
            android.widget.CheckedTextView r1 = r8.mView     // Catch:{ all -> 0x0039 }
            android.content.res.ColorStateList r9 = r0.eyd3OXAZgV(r9)     // Catch:{ all -> 0x0039 }
            r1.setCheckMarkTintList(r9)     // Catch:{ all -> 0x0039 }
        L_0x0064:
            r9 = 3
            boolean r1 = r0.OooOO0(r9)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x007a
            android.widget.CheckedTextView r1 = r8.mView     // Catch:{ all -> 0x0039 }
            r2 = -1
            int r9 = r0.OooO0O0(r9, r2)     // Catch:{ all -> 0x0039 }
            r2 = 0
            android.graphics.PorterDuff$Mode r9 = oOOO0O0O.OoooO0.C0713Ooooo00.eyd3OXAZgV(r9, r2)     // Catch:{ all -> 0x0039 }
            r1.setCheckMarkTintMode(r9)     // Catch:{ all -> 0x0039 }
        L_0x007a:
            r0.OooOOO0()
            return
        L_0x007e:
            r0.OooOOO0()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0674OooOO0o.DxDJysLV5r(android.util.AttributeSet):void");
    }

    public final void HISPj7KHQ7() {
        Drawable checkMarkDrawable = this.mView.getCheckMarkDrawable();
        if (checkMarkDrawable == null) {
            return;
        }
        if (this.mHasCheckMarkTint || this.mHasCheckMarkTintMode) {
            Drawable mutate = checkMarkDrawable.mutate();
            if (this.mHasCheckMarkTint) {
                mutate.setTintList(this.mCheckMarkTintList);
            }
            if (this.mHasCheckMarkTintMode) {
                mutate.setTintMode(this.mCheckMarkTintMode);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.mView.getDrawableState());
            }
            this.mView.setCheckMarkDrawable(mutate);
        }
    }

    public final void R7N8DF4OVS(ColorStateList colorStateList) {
        this.mCheckMarkTintList = colorStateList;
        this.mHasCheckMarkTint = true;
        HISPj7KHQ7();
    }

    public final ColorStateList Wja3o2vx62() {
        return this.mCheckMarkTintList;
    }

    public final void cWbN6pumKk(PorterDuff.Mode mode) {
        this.mCheckMarkTintMode = mode;
        this.mHasCheckMarkTintMode = true;
        HISPj7KHQ7();
    }

    public final PorterDuff.Mode eyd3OXAZgV() {
        return this.mCheckMarkTintMode;
    }
}
