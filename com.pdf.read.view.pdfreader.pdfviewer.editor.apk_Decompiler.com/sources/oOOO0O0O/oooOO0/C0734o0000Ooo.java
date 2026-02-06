package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import oOOO0O0O.o000OOoO.C1447OooO0oO;

/* renamed from: oOOO0O0O.OoooO0.o0000Ooo  reason: case insensitive filesystem */
public final class C0734o0000Ooo {
    private final Context mContext;
    private TypedValue mTypedValue;
    private final TypedArray mWrapped;

    public C0734o0000Ooo(Context context, TypedArray typedArray) {
        this.mContext = context;
        this.mWrapped = typedArray;
    }

    public static C0734o0000Ooo OooOO0O(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0734o0000Ooo(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public final int BsUTWEAMAI(int i, int i2) {
        return this.mWrapped.getDimensionPixelOffset(i, i2);
    }

    public final float DxDJysLV5r(int i) {
        return this.mWrapped.getDimension(i, -1.0f);
    }

    public final boolean HISPj7KHQ7(int i, boolean z) {
        return this.mWrapped.getBoolean(i, z);
    }

    public final TypedArray OooO() {
        return this.mWrapped;
    }

    public final Typeface OooO00o(int i, int i2, C0697Oooo0O0 oooo0O0) {
        int resourceId = this.mWrapped.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        Context context = this.mContext;
        TypedValue typedValue = this.mTypedValue;
        int i3 = C1447OooO0oO.HISPj7KHQ7;
        if (context.isRestricted()) {
            return null;
        }
        return C1447OooO0oO.eyd3OXAZgV(context, resourceId, typedValue, i2, oooo0O0, true, false);
    }

    public final int OooO0O0(int i, int i2) {
        return this.mWrapped.getInt(i, i2);
    }

    public final int OooO0OO(int i, int i2) {
        return this.mWrapped.getInteger(i, i2);
    }

    public final int OooO0Oo(int i, int i2) {
        return this.mWrapped.getLayoutDimension(i, i2);
    }

    public final String OooO0o(int i) {
        return this.mWrapped.getString(i);
    }

    public final int OooO0o0(int i, int i2) {
        return this.mWrapped.getResourceId(i, i2);
    }

    public final CharSequence OooO0oO(int i) {
        return this.mWrapped.getText(i);
    }

    public final CharSequence[] OooO0oo() {
        return this.mWrapped.getTextArray(0);
    }

    public final boolean OooOO0(int i) {
        return this.mWrapped.hasValue(i);
    }

    public final TypedValue OooOO0o() {
        return this.mWrapped.peekValue(19);
    }

    public final void OooOOO0() {
        this.mWrapped.recycle();
    }

    public final float OyIbF7L6XB() {
        return this.mWrapped.getFloat(4, -1.0f);
    }

    public final int R7N8DF4OVS(int i, int i2) {
        return this.mWrapped.getDimensionPixelSize(i, i2);
    }

    public final Drawable SJowARcXwM(int i) {
        int resourceId;
        if (!this.mWrapped.hasValue(i) || (resourceId = this.mWrapped.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0677OooOOOO.Wja3o2vx62().DxDJysLV5r(resourceId, this.mContext);
    }

    public final int Wja3o2vx62(int i) {
        return this.mWrapped.getColor(i, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r2.mWrapped.getResourceId(r3, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable cWbN6pumKk(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.mWrapped
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x0018
            android.content.res.TypedArray r0 = r2.mWrapped
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x0018
            android.content.Context r3 = r2.mContext
            android.graphics.drawable.Drawable r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r3, r0)
            return r3
        L_0x0018:
            android.content.res.TypedArray r0 = r2.mWrapped
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0734o0000Ooo.cWbN6pumKk(int):android.graphics.drawable.Drawable");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r2.mContext, (r0 = r2.mWrapped.getResourceId(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.res.ColorStateList eyd3OXAZgV(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.mWrapped
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x001a
            android.content.res.TypedArray r0 = r2.mWrapped
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x001a
            android.content.Context r1 = r2.mContext
            android.content.res.ColorStateList r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r1, r0)
            if (r0 == 0) goto L_0x001a
            return r0
        L_0x001a:
            android.content.res.TypedArray r0 = r2.mWrapped
            android.content.res.ColorStateList r3 = r0.getColorStateList(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0734o0000Ooo.eyd3OXAZgV(int):android.content.res.ColorStateList");
    }
}
