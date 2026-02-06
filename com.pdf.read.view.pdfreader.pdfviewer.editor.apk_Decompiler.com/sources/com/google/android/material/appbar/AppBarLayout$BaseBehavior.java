package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0oO0O00.C5581HISPj7KHQ7;
import oOOO0O0O.o0oO0O00.C5582Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class AppBarLayout$BaseBehavior<T> extends C5582Wja3o2vx62 {
    private static final int MAX_OFFSET_ANIMATION_DURATION = 600;
    @Nullable
    private WeakReference<View> lastNestedScrollingChildRef;
    private int lastStartedType;
    private ValueAnimator offsetAnimator;
    /* access modifiers changed from: private */
    public int offsetDelta;
    private C5581HISPj7KHQ7 onDragCallback;
    private SavedState savedState;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final boolean o0000OO;
        public final boolean o0000OOO;
        public final int o0000OOo;
        public final boolean o0000Oo;
        public final float o0000Oo0;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            boolean z = false;
            this.o0000OO = parcel.readByte() != 0;
            this.o0000OOO = parcel.readByte() != 0;
            this.o0000OOo = parcel.readInt();
            this.o0000Oo0 = parcel.readFloat();
            this.o0000Oo = parcel.readByte() != 0 ? true : z;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.o0000OO ? (byte) 1 : 0);
            parcel.writeByte(this.o0000OOO ? (byte) 1 : 0);
            parcel.writeInt(this.o0000OOo);
            parcel.writeFloat(this.o0000Oo0);
            parcel.writeByte(this.o0000Oo ? (byte) 1 : 0);
        }
    }

    public AppBarLayout$BaseBehavior() {
    }

    public final Parcelable OooO(View view) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final boolean OooO0OO(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final void OooO0o(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final void OooO0o0(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final void OooO0oo(View view, Parcelable parcelable) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final boolean OooOO0(int i, View view, int i2) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final void OooOO0O(View view, View view2, int i) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
        super(0);
    }
}
